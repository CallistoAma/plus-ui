package org.dromara.achievement.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.achievement.domain.vo.ExtraVo;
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
import org.dromara.achievement.domain.vo.OtherVo;
import org.dromara.achievement.domain.bo.OtherBo;
import org.dromara.achievement.service.OtherService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 其他教学工作
 *
 * @author Lion Li
 * @date 2025-02-24
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/achievement/other")
public class OtherController extends BaseController {

    private final OtherService worktime3Service;

    /**
     * 查询其他教学工作列表
     */
    @SaCheckPermission("achievement:other:list")
    @GetMapping("/list")
    public TableDataInfo<OtherVo> list(OtherBo bo, PageQuery pageQuery) {
        return worktime3Service.queryPageList(bo, pageQuery);
    }

    /**
     * 批量
     * @param ids
     * @return
     */
    @SaCheckPermission("achievement:other:listByIds")
    @GetMapping("/listByIds")
    public R<List<OtherVo>> listByIds(@RequestBody List<Long> ids) {
        return R.ok(worktime3Service.listDataByids(ids));
    }

    /**
     * 导出其他教学工作列表
     */
    @SaCheckPermission("achievement:other:export")
    @Log(title = "其他教学工作", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(OtherBo bo, HttpServletResponse response) {
        List<OtherVo> list = worktime3Service.queryList(bo);
        ExcelUtil.exportExcel(list, "其他教学工作", OtherVo.class, response);
    }

    /**
     * 获取其他教学工作详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("achievement:other:query")
    @GetMapping("/{id}")
    public R<OtherVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(worktime3Service.queryById(id));
    }

    /**
     * 新增其他教学工作
     */
    @SaCheckPermission("achievement:other:add")
    @Log(title = "其他教学工作", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody OtherBo bo) {
        return toAjax(worktime3Service.insertByBo(bo));
    }

    /**
     * 修改其他教学工作
     */
    @SaCheckPermission("achievement:other:edit")
    @Log(title = "其他教学工作", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody OtherBo bo) {
        return toAjax(worktime3Service.updateByBo(bo));
    }

    /**
     * 删除其他教学工作
     *
     * @param ids 主键串
     */
    @SaCheckPermission("achievement:other:remove")
    @Log(title = "其他教学工作", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(worktime3Service.deleteWithValidByIds(List.of(ids), true));
    }

    /**
     * 提交课堂教学
     */
    @SaCheckPermission("achievement:other:submit")
    @PutMapping("/{ids}/submit")
    public R<Void> submit(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(worktime3Service.submitByIds(List.of(ids), true));
    }

    /**
     * 审核不通过课堂教学
     */
    @SaCheckPermission("achievement:other:audit")
    @PutMapping("/{ids}/auditFail")
    public R<Void> auditFail(@NotEmpty(message = "主键不能为空")
                             @PathVariable Long[] ids) {
        return toAjax(worktime3Service.auditFailByIds(List.of(ids), true));
    }

    /**
     * 审核通过课堂教学
     */
    @SaCheckPermission("achievement:other:audit")
    @PutMapping("/{ids}/auditPass")
    public R<Void> auditPass(@NotEmpty(message = "主键不能为空")
                             @PathVariable Long[] ids) {
        return toAjax(worktime3Service.auditPassByIds(List.of(ids), true));
    }
}
