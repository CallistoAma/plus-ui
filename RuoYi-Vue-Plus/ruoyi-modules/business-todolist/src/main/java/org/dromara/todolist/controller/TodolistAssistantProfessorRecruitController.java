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
import org.dromara.todolist.domain.vo.TodolistAssistantProfessorRecruitVo;
import org.dromara.todolist.domain.bo.TodolistAssistantProfessorRecruitBo;
import org.dromara.todolist.service.ITodolistAssistantProfessorRecruitService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 助理教授聘任申请
 *
 * @author YangRong Lan
 * @date 2025-02-26
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/todolist/assistantProfessorRecruit")
public class TodolistAssistantProfessorRecruitController extends BaseController {

    private final ITodolistAssistantProfessorRecruitService todolistAssistantProfessorRecruitService;

    /**
     * 查询助理教授聘任申请列表
     */
    @SaCheckPermission("todolist:assistantProfessorRecruit:list")
    @GetMapping("/list")
    public TableDataInfo<TodolistAssistantProfessorRecruitVo> list(TodolistAssistantProfessorRecruitBo bo, PageQuery pageQuery) {
        return todolistAssistantProfessorRecruitService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出助理教授聘任申请列表
     */
    @SaCheckPermission("todolist:assistantProfessorRecruit:export")
    @Log(title = "助理教授聘任申请", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TodolistAssistantProfessorRecruitBo bo, HttpServletResponse response) {
        List<TodolistAssistantProfessorRecruitVo> list = todolistAssistantProfessorRecruitService.queryList(bo);
        ExcelUtil.exportExcel(list, "助理教授聘任申请", TodolistAssistantProfessorRecruitVo.class, response);
    }

    /**
     * 获取助理教授聘任申请详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("todolist:assistantProfessorRecruit:query")
    @GetMapping("/{id}")
    public R<TodolistAssistantProfessorRecruitVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(todolistAssistantProfessorRecruitService.queryById(id));
    }

    /**
     * 新增助理教授聘任申请
     */
    @SaCheckPermission("todolist:assistantProfessorRecruit:add")
    @Log(title = "助理教授聘任申请", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TodolistAssistantProfessorRecruitBo bo) {
        return toAjax(todolistAssistantProfessorRecruitService.insertByBo(bo));
    }

    /**
     * 修改助理教授聘任申请
     */
    @SaCheckPermission("todolist:assistantProfessorRecruit:edit")
    @Log(title = "助理教授聘任申请", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TodolistAssistantProfessorRecruitBo bo) {
        return toAjax(todolistAssistantProfessorRecruitService.updateByBo(bo));
    }

    /**
     * 删除助理教授聘任申请
     *
     * @param ids 主键串
     */
    @SaCheckPermission("todolist:assistantProfessorRecruit:remove")
    @Log(title = "助理教授聘任申请", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(todolistAssistantProfessorRecruitService.deleteWithValidByIds(List.of(ids), true));
    }
}
