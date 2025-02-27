package org.dromara.todolist.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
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
import org.dromara.todolist.domain.vo.TodolistViceProfessorRecruitVo;
import org.dromara.todolist.domain.bo.TodolistViceProfessorRecruitBo;
import org.dromara.todolist.service.ITodolistViceProfessorRecruitService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 副教授聘任申请
 *
 * @author YangRong Lan
 * @date 2025-02-26
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/todolist/viceProfessorRecruit")
public class TodolistViceProfessorRecruitController extends BaseController {

    private final ITodolistViceProfessorRecruitService todolistViceProfessorRecruitService;

    /**
     * 查询副教授聘任申请列表
     */
    @SaCheckPermission("todolist:viceProfessorRecruit:list")
    @GetMapping("/list")
    public TableDataInfo<TodolistViceProfessorRecruitVo> list(TodolistViceProfessorRecruitBo bo, PageQuery pageQuery) {
        return todolistViceProfessorRecruitService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出副教授聘任申请列表
     */
    @SaCheckPermission("todolist:viceProfessorRecruit:export")
    @Log(title = "副教授聘任申请", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TodolistViceProfessorRecruitBo bo, HttpServletResponse response) {
        List<TodolistViceProfessorRecruitVo> list = todolistViceProfessorRecruitService.queryList(bo);
        ExcelUtil.exportExcel(list, "副教授聘任申请", TodolistViceProfessorRecruitVo.class, response);
    }

    /**
     * 获取副教授聘任申请详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("todolist:viceProfessorRecruit:query")
    @GetMapping("/{id}")
    public R<TodolistViceProfessorRecruitVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(todolistViceProfessorRecruitService.queryById(id));
    }

    /**
     * 新增副教授聘任申请
     */
    @SaCheckPermission("todolist:viceProfessorRecruit:add")
    @Log(title = "副教授聘任申请", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TodolistViceProfessorRecruitBo bo) {
        return toAjax(todolistViceProfessorRecruitService.insertByBo(bo));
    }

    /**
     * 修改副教授聘任申请
     */
    @SaCheckPermission("todolist:viceProfessorRecruit:edit")
    @Log(title = "副教授聘任申请", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TodolistViceProfessorRecruitBo bo) {
        return toAjax(todolistViceProfessorRecruitService.updateByBo(bo));
    }

    /**
     * 删除副教授聘任申请
     *
     * @param ids 主键串
     */
    @SaCheckPermission("todolist:viceProfessorRecruit:remove")
    @Log(title = "副教授聘任申请", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(todolistViceProfessorRecruitService.deleteWithValidByIds(List.of(ids), true));
    }
}
