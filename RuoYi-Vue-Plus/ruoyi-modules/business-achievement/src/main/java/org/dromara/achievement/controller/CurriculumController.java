package org.dromara.achievement.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.achievement.domain.bo.CurriculumBo;
import org.dromara.achievement.domain.vo.AwardVo;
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
import org.dromara.achievement.domain.vo.CurriculumVo;
import org.dromara.achievement.service.CurriculumService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 课堂教学
 *
 * @author Lion Li
 * @date 2025-02-23
 */

@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/achievement/curriculum")
public class CurriculumController extends BaseController {

    private final CurriculumService worktime1Service;

    /**
     * 查询课堂教学列表
     */
    @SaCheckPermission("achievement:curriculum:list")
    @GetMapping("/list")
    public TableDataInfo<CurriculumVo> list(CurriculumBo bo, PageQuery pageQuery) {
        return worktime1Service.queryPageList(bo, pageQuery);
    }

    /**
     * 导出课堂教学列表
     */
    @SaCheckPermission("achievement:curriculum:export")
    @Log(title = "课堂教学", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(CurriculumBo bo, HttpServletResponse response) {
        List<CurriculumVo> list = worktime1Service.queryList(bo);
        ExcelUtil.exportExcel(list, "课堂教学", CurriculumVo.class, response);
    }


    /**
     * 获取课堂教学详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("achievement:curriculum:query")
    @GetMapping("/{id}")
    public R<CurriculumVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(worktime1Service.queryById(id));
    }

    /**
     * 新增课堂教学
     */
    @SaCheckPermission("achievement:curriculum:add")
    @Log(title = "课堂教学", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody CurriculumBo bo) {
        return toAjax(worktime1Service.insertByBo(bo));
    }

    /**
     * 修改课堂教学
     */
    @SaCheckPermission("achievement:curriculum:edit")
    @Log(title = "课堂教学", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody CurriculumBo bo) {
        return toAjax(worktime1Service.updateByBo(bo));
    }

    /**
     * 删除课堂教学
     *
     * @param ids 主键串
     */
    @SaCheckPermission("achievement:curriculum:remove")
    @Log(title = "课堂教学", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(worktime1Service.deleteWithValidByIds(List.of(ids), true));
    }

    /**
     * 批量
     * @param ids
     * @return
     */
    @SaCheckPermission("achievement:curriculum:listByIds")
    @GetMapping("/listByIds")
    public R<List<CurriculumVo>> listByIds(@RequestBody List<Long> ids) {
        return R.ok(worktime1Service.listDataByids(ids));
    }


    /**
     * 提交课堂教学
     */
    @SaCheckPermission("achievement:curriculum:submit")
    @PutMapping("/{ids}/submit")
    public R<Void> submit(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(worktime1Service.submitByIds(List.of(ids), true));
    }

    /**
     * 审核不通过课堂教学
     */
    @SaCheckPermission("achievement:curriculum:audit")
    @PutMapping("/{ids}/auditFail")
    public R<Void> auditFail(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(worktime1Service.auditFailByIds(List.of(ids), true));
    }

    /**
     * 审核通过课堂教学
     */
    @SaCheckPermission("achievement:curriculum:audit")
    @PutMapping("/{ids}/auditPass")
    public R<Void> auditPass(@NotEmpty(message = "主键不能为空")
                         @PathVariable Long[] ids) {
        return toAjax(worktime1Service.auditPassByIds(List.of(ids), true));
    }
}
