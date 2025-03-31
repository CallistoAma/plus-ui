package org.dromara.achievement.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.achievement.domain.vo.CurriculumVo;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.web.core.BaseController;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.achievement.domain.vo.ExtraVo;
import org.dromara.achievement.domain.bo.ExtraBo;
import org.dromara.achievement.service.ExtraService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 课外教学
 *
 * @author Lion Li
 * @date 2025-02-24
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/achievement/extracurricular")
public class ExtraController extends BaseController {

    private final ExtraService worktime2Service;

    /**
     * 查询课外教学列表
     */
    @SaCheckPermission("achievement:extracurricular:list")
    @GetMapping("/list")
    public TableDataInfo<ExtraVo> list(ExtraBo bo, PageQuery pageQuery) {
        return worktime2Service.queryPageList(bo, pageQuery);
    }


    /**
     * 批量
     * @param ids
     * @return
     */
    @SaCheckPermission("achievement:extracurricular:listByIds")
    @GetMapping("/listByIds")
    public R<List<ExtraVo>> listByIds(@RequestBody List<Long> ids) {
        return R.ok(worktime2Service.listDataByids(ids));
    }

    /**
     * 导出课外教学列表
     */
    @SaCheckPermission("achievement:extracurricular:export")
    @Log(title = "课外教学", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ExtraBo bo, HttpServletResponse response) {
        List<ExtraVo> list = worktime2Service.queryList(bo);
        ExcelUtil.exportExcel(list, "课外教学", ExtraVo.class, response);
    }

    /**
     * 获取课外教学详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("achievement:extracurricular:query")
    @GetMapping("/{id}")
    public R<ExtraVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(worktime2Service.queryById(id));
    }

    /**
     * 新增课外教学
     */
    @SaCheckPermission("achievement:extracurricular:add")
    @Log(title = "课外教学", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ExtraBo bo) {
        return toAjax(worktime2Service.insertByBo(bo));
    }

    /**
     * 修改课外教学
     */
    @SaCheckPermission("achievement:extracurricular:edit")
    @Log(title = "课外教学", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ExtraBo bo) {
        return toAjax(worktime2Service.updateByBo(bo));
    }

    /**
     * 删除课外教学
     *
     * @param ids 主键串
     */
    @SaCheckPermission("achievement:extracurricular:remove")
    @Log(title = "课外教学", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(worktime2Service.deleteWithValidByIds(List.of(ids), true));
    }

    /**
     * 提交课堂教学
     */
    @SaCheckPermission("achievement:extracurricular:submit")
    @PutMapping("/{ids}/submit")
    public R<Void> submit(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(worktime2Service.submitByIds(List.of(ids), true));
    }

    /**
     * 审核不通过课堂教学
     */
    @SaCheckPermission("achievement:extracurricular:audit")
    @PutMapping("/{ids}/auditFail")
    public R<Void> auditFail(@NotEmpty(message = "主键不能为空")
                             @PathVariable Long[] ids) {
        return toAjax(worktime2Service.auditFailByIds(List.of(ids), true));
    }

    /**
     * 审核通过课堂教学
     */
    @SaCheckPermission("achievement:extracurricular:audit")
    @PutMapping("/{ids}/auditPass")
    public R<Void> auditPass(@NotEmpty(message = "主键不能为空")
                             @PathVariable Long[] ids) {
        return toAjax(worktime2Service.auditPassByIds(List.of(ids), true));
    }
}
