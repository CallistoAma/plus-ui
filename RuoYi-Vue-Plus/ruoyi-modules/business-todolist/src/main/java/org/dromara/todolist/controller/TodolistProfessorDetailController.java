package org.dromara.todolist.controller;

import java.util.List;

import jakarta.validation.Valid;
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
import org.dromara.todolist.domain.vo.TodolistProfessorDetailVo;
import org.dromara.todolist.domain.bo.TodolistProfessorDetailBo;
import org.dromara.todolist.service.ITodolistProfessorDetailService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 教授聘任详细信息
 *
 * @author YangRong Lan
 * @date 2025-02-26
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/todolist/professorDetail")
public class TodolistProfessorDetailController extends BaseController {

    private final ITodolistProfessorDetailService todolistProfessorDetailService;

    /**
     * 查询教授聘任详细信息列表
     */
    @SaCheckPermission("todolist:professorDetail:list")
    @GetMapping("/list")
    public TableDataInfo<TodolistProfessorDetailVo> list(TodolistProfessorDetailBo bo, PageQuery pageQuery) {
        return todolistProfessorDetailService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出教授聘任详细信息列表
     */
    @SaCheckPermission("todolist:professorDetail:export")
    @Log(title = "教授聘任详细信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TodolistProfessorDetailBo bo, HttpServletResponse response) {
        List<TodolistProfessorDetailVo> list = todolistProfessorDetailService.queryList(bo);
        ExcelUtil.exportExcel(list, "教授聘任详细信息", TodolistProfessorDetailVo.class, response);
    }

    /**
     * 获取教授聘任详细信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("todolist:professorDetail:query")
    @GetMapping("/{id}")
    public R<TodolistProfessorDetailVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(todolistProfessorDetailService.queryById(id));
    }

    /**
     * 新增教授聘任详细信息
     */
    @SaCheckPermission("todolist:professorDetail:add")
    @Log(title = "教授聘任详细信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody @Valid TodolistProfessorDetailBo bo) {
        return toAjax(todolistProfessorDetailService.insertByBo(bo));
    }

    /**
     * 修改教授聘任详细信息
     */
    @SaCheckPermission("todolist:professorDetail:edit")
    @Log(title = "教授聘任详细信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody @Valid TodolistProfessorDetailBo bo) {
        return toAjax(todolistProfessorDetailService.updateByBo(bo));
    }

    /**
     * 删除教授聘任详细信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("todolist:professorDetail:remove")
    @Log(title = "教授聘任详细信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(todolistProfessorDetailService.deleteWithValidByIds(List.of(ids), true));
    }
}
