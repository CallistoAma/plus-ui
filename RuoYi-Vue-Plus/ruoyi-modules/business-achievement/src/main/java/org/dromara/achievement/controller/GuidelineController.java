package org.dromara.achievement.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.core.metadata.IPage;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.dromara.achievement.domain.importdto.GuidelineImportDto;
import org.dromara.achievement.domain.vo.BookInfoVo;
import org.dromara.achievement.listener.GuidelineImportListener;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.core.ExcelResult;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.achievement.domain.dto.GuidelineDto;
import org.dromara.achievement.domain.dto.ListGuidelineDto;
import org.dromara.achievement.domain.po.GuidelinePo;
import org.dromara.achievement.domain.vo.GuidelineVo;
import org.dromara.achievement.service.IGuidelineService;
import org.springframework.beans.BeanUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 指南数据
 * @author Xing
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ach/guideline")
public class GuidelineController {

    private final IGuidelineService guidelineService;

    /**
     * 新增指南数据
     * @param guidelineDto
     * @return
     */
    @SaCheckPermission("achievement:guideline:save")
    @PostMapping("/save")
    public R<Map<String,Long>> save(@Validated(AddGroup.class) @RequestBody GuidelineDto guidelineDto) {
        return R.ok(guidelineService.save(guidelineDto));
    }

    /**
     * 更新指南数据
     * @param guidelineDto
     * @return
     */
    @SaCheckPermission("achievement:guideline:update")
    @PutMapping("/update")
    public R<Void> update(@Validated(EditGroup.class) @RequestBody GuidelineDto guidelineDto) {
        if(guidelineService.update(guidelineDto))
            return R.ok();
        return R.fail();
    }

    /**
     * 获取指南数据
     * @param id
     * @return
     */
    @SaCheckPermission("achievement:guideline:query")
    @GetMapping("/{id}")
    public R<GuidelineVo> getById(@PathVariable Long id) {
        GuidelinePo po = guidelineService.getById(id);
        if (null == po) {
            return R.fail("未找到数据");
        }
        GuidelineVo vo = new GuidelineVo();
        BeanUtils.copyProperties(po, vo);
        return R.ok(vo);
    }

    /**
     * 获取指南列表
     * @param listGuidelineDto
     * @return
     */
    @SaCheckPermission("achievement:guideline:list")
    @GetMapping("/list")
    public R<IPage<GuidelineVo>> listData(@Validated ListGuidelineDto listGuidelineDto, PageQuery pageQuery) {
        return R.ok(guidelineService.listData(listGuidelineDto, pageQuery));
    }
    @SaCheckPermission("achievement:guideline:listByIds")
    @PostMapping("/listByIds")
    public R<List<GuidelineVo>> listByIds(@RequestBody List<Long> ids) {
        return R.ok(guidelineService.listDataByids(ids));
    }
    /**
     * 批量删除
     * @param ids
     * @return
     */
    @SaCheckPermission("achievement:guideline:delete")
    @DeleteMapping("/delete")
    public R delete(@RequestBody List<Long> ids) {
        this.guidelineService.removeAllData(ids);
        return R.ok();
    }

       /**
     * 获取导入模板
     */
    @SaCheckPermission("achievement:guideline:downloadTemplate")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil.exportExcel(new ArrayList<>(), "指南数据", GuidelineImportDto.class, response);
    }

    /**
     * 管理员上传标准数据解析
     */
    @SaCheckPermission("achievement:guideline:import")
    @PostMapping("/import")
    public R<Void> importAward(@RequestPart("guidelineImportFile") MultipartFile file,boolean isReview) throws IOException {
        // 使用监听器解析 Excel 数据
        ExcelResult<GuidelineImportDto> result = ExcelUtil.importExcel(file.getInputStream(), GuidelineImportDto.class,new GuidelineImportListener(isReview));
        // 返回解析结果
        return R.ok(result.getAnalysis());
    }

    @SaCheckPermission("achievement:guideline:export")
    @PostMapping("/export")
    public void export(GuidelineDto dto, HttpServletResponse response) {
        List<GuidelineDto> list = guidelineService.exportList(dto);
        ExcelUtil.exportExcel(list, "专著数据", GuidelineDto.class, response);
    }

}
