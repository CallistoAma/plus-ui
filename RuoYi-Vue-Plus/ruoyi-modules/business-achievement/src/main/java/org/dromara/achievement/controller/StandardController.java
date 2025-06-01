package org.dromara.achievement.controller;


import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.core.metadata.IPage;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.dromara.achievement.domain.dto.ListStandardDto;
import org.dromara.achievement.domain.dto.StandardDto;
import org.dromara.achievement.domain.importdto.StandardImportDto;
import org.dromara.achievement.domain.po.StandardPo;
import org.dromara.achievement.domain.vo.PatentVo;
import org.dromara.achievement.domain.vo.StandardVo;
import org.dromara.achievement.listener.StandardImportListener;
import org.dromara.achievement.service.IStandardService;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.core.ExcelResult;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.springframework.beans.BeanUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 标准数据
 *
 * @author Xing
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ach/standard")
public class StandardController {

    private final IStandardService standardService;

    /**
     * 新增标准数据
     *
     * @param standardDTO
     * @return
     */
    @SaCheckPermission("achievement:standard:save")
    @PostMapping("/save")
    public R<Map<String,Long>> save(@Validated(AddGroup.class) @RequestBody StandardDto standardDTO) {
        return R.ok(standardService.save(standardDTO));
    }

    /**
     * 更新标准数据
     *
     * @param standardDTO
     * @return
     */
    @SaCheckPermission("achievement:standard:update")
    @PutMapping("/update")
    public R<Void> update(@Validated(EditGroup.class) @RequestBody StandardDto standardDTO) {
        if(standardService.update(standardDTO)){
            return R.ok("更新成功");
        }
        return R.fail("更新失败");
    }

    /**
     * 获取标准数据
     *
     * @param id
     * @return
     */
    @SaCheckPermission("achievement:standard:query")
    @GetMapping("/{id}")
    public R<StandardVo> getById(@PathVariable Long id) {
        StandardPo po = standardService.getById(id);
        if (null == po) {
            return R.fail("未找到数据");
        }
        StandardVo vo = new StandardVo();
        BeanUtils.copyProperties(po, vo);
        return R.ok(vo);
    }

    /**
     * 获取标准列表
     *
     * @param listStandardDto
     * @return
     */
    @SaCheckPermission("achievement:standard:list")
    @GetMapping("/list")
    public R<IPage<StandardVo>> listData(@Validated  ListStandardDto listStandardDto, PageQuery pageQuery) {
        return R.ok(standardService.listData(listStandardDto, pageQuery));
    }

    @SaCheckPermission("achievement:standard:listByIds")
    @PostMapping("/listByIds")
    public R<List<StandardVo>> listByIds(@RequestBody List<Long> ids) {
        return R.ok(standardService.listDataByids(ids));
    }

    /**
     * 批量删除
     *
     * @param ids
     * @return
     */
    @SaCheckPermission("achievement:standard:delete")
    @DeleteMapping("/delete")
    public R deletePatents(@RequestBody List<Long> ids) {
        this.standardService.removeAllData(ids);
        return R.ok();
    }

    /**
     * 获取导入模板
     */
    @SaCheckPermission("achievement:standard:downloadTemplate")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil.exportExcel(new ArrayList<>(), "标准数据", StandardImportDto.class, response);
    }

    /**
     * 管理员上传标准数据解析 默认不需要审核
     */
    @SaCheckPermission("achievement:standard:import")
    @PostMapping("/import")
    public R<Void> importStandard(@RequestPart("standardImportFile") MultipartFile file,boolean isReview) throws IOException {
        // 使用监听器解析 Excel 数据
        ExcelResult<StandardImportDto> result = ExcelUtil.importExcel(file.getInputStream(), StandardImportDto.class, new StandardImportListener(isReview));
        // 返回解析结果
        return R.ok(result.getAnalysis());
    }

    @SaCheckPermission("achievement:standard:export")
    @PostMapping("/export")
    public void export(StandardDto dto, HttpServletResponse response) {
        List<StandardDto> list = standardService.exportList(dto);
        ExcelUtil.exportExcel(list, "标准数据", StandardDto.class, response);
    }

    @GetMapping("/checkCodeUnique")
    public R<Boolean> checkCodeUnique(@RequestParam String code,@RequestParam(required = false) Long id) {
        boolean exists = standardService.existsByCode(code,id);
        return R.ok(exists);
    }

}
