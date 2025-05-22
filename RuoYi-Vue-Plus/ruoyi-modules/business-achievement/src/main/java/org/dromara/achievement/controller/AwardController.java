package org.dromara.achievement.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.core.metadata.IPage;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.dromara.achievement.domain.dto.PatentDto;
import org.dromara.achievement.domain.dto.StandardDto;
import org.dromara.achievement.domain.importdto.AwardImportDto;
import org.dromara.achievement.listener.AwardImportListener;
import org.dromara.achievement.listener.StandardImportListener;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.core.DefaultExcelListener;
import org.dromara.common.excel.core.ExcelResult;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.achievement.domain.dto.AwardDto;
import org.dromara.achievement.domain.dto.ListAwardDto;
import org.dromara.achievement.domain.po.AwardPo;
import org.dromara.achievement.domain.vo.AwardVo;
import org.dromara.achievement.service.IAwardService;
import org.springframework.beans.BeanUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 获奖数据
 * @author Xing
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ach/award")
public class AwardController {

    private final IAwardService awardService;

    /**
     * 新增获奖数据
     * @param awardDto
     * @return
     */
    @SaCheckPermission("achievement:award:save")
    @PostMapping("/save")
    public R<Map<String,Long>> save(@Validated(AddGroup.class) @RequestBody AwardDto awardDto) {
        return R.ok(awardService.save(awardDto));
    }

    /**
     * 更新获奖数据
     * @param awardDto
     * @return
     */
    @SaCheckPermission("achievement:award:update")
    @PutMapping("/update")
    public R<Void> update(@Validated(EditGroup.class) @RequestBody AwardDto awardDto) {
        if(awardService.update(awardDto)){
            return R.ok("更新成功");
        }
        return R.fail("更新失败");
    }

    /**
     * 获取获奖数据
     * @param id
     * @return
     */
    @SaCheckPermission("achievement:award:query")
    @GetMapping("/{id}")
    public R<AwardVo> getById(@PathVariable Long id) {
        AwardPo po = awardService.getById(id);
        if (null == po) {
            return R.fail("未找到数据");
        }
        AwardVo vo = new AwardVo();
        BeanUtils.copyProperties(po, vo);
        return R.ok(vo);
    }

    /**
     * 获取获奖列表
     * @param ListAwardDto
     * @return
     */
    @SaCheckPermission("achievement:award:list")
    @GetMapping("/list")
    public R<IPage<AwardVo>> listData(@Validated ListAwardDto ListAwardDto, PageQuery pageQuery) {
        return R.ok(awardService.listData(ListAwardDto, pageQuery));
    }

    @SaCheckPermission("achievement:award:listByIds")
    @PostMapping("/listByIds")
    public R<List<AwardVo>> listByIds(@RequestBody List<Long> ids) {
        return R.ok(awardService.listDataByids(ids));
    }
    /**
     * 批量删除
     * @param ids
     * @return
     */
    @SaCheckPermission("achievement:award:delete")
    @DeleteMapping("/delete")
    public R delete(@RequestBody List<Long> ids) {
        awardService.removeAllData(ids);
        return R.ok();
    }

     /**
     * 获取导入模板
     */
    @SaCheckPermission("achievement:award:downloadTemplate")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil.exportExcel(new ArrayList<>(), "获奖数据", AwardImportDto.class, response);
    }

    /**
     * 管理员上传标准数据解析
     */
    @SaCheckPermission("achievement:award:import")
    @PostMapping("/import")
    public R<Void> importAward(@RequestPart("awardImportFile") MultipartFile file,boolean isReview) throws IOException {
        // 使用监听器解析 Excel 数据
        ExcelResult<AwardImportDto> result = ExcelUtil.importExcel(file.getInputStream(), AwardImportDto.class,new AwardImportListener(isReview));
        // 返回解析结果
        return R.ok(result.getAnalysis());
    }

    @SaCheckPermission("achievement:award:export")
    @PostMapping("/export")
    public void export(AwardDto dto, HttpServletResponse response) {
        List<AwardDto> list = awardService.exportList(dto);
        ExcelUtil.exportExcel(list, "获奖数据", AwardDto.class, response);
    }
}
