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
import org.dromara.todolist.domain.vo.TodolistProfessorRecruitVo;
import org.dromara.todolist.domain.bo.TodolistProfessorRecruitBo;
import org.dromara.todolist.service.ITodolistProfessorRecruitService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 教授聘任申请
 *
 * @author YangRong Lan
 * @date 2025-02-24
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/todolist/professorRecruit")
public class TodolistProfessorRecruitController extends BaseController {

    private final ITodolistProfessorRecruitService todolistProfessorRecruitService;

    /**
     * 查询教授聘任申请列表
     */
    @SaCheckPermission("todolist:professorRecruit:list")
    @GetMapping("/list")
    public TableDataInfo<TodolistProfessorRecruitVo> list(TodolistProfessorRecruitBo bo, PageQuery pageQuery) {
        return todolistProfessorRecruitService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出教授聘任申请列表
     */
    @SaCheckPermission("todolist:professorRecruit:export")
    @Log(title = "教授聘任申请", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TodolistProfessorRecruitBo bo, HttpServletResponse response) {
        List<TodolistProfessorRecruitVo> list = todolistProfessorRecruitService.queryList(bo);
        ExcelUtil.exportExcel(list, "教授聘任申请", TodolistProfessorRecruitVo.class, response);
    }

    /**
     * 获取教授聘任申请详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("todolist:professorRecruit:query")
    @GetMapping("/{id}")
    public R<TodolistProfessorRecruitVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(todolistProfessorRecruitService.queryById(id));
    }

    /**
     * 新增教授聘任申请
     */
    @SaCheckPermission("todolist:professorRecruit:add")
    @Log(title = "教授聘任申请", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TodolistProfessorRecruitBo bo) {
        return toAjax(todolistProfessorRecruitService.insertByBo(bo));
    }

    /**
     * 修改教授聘任申请
     */
    @SaCheckPermission("todolist:professorRecruit:edit")
    @Log(title = "教授聘任申请", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TodolistProfessorRecruitBo bo) {
        return toAjax(todolistProfessorRecruitService.updateByBo(bo));
    }

    /**
     * 删除教授聘任申请
     *
     * @param ids 主键串
     */
    @SaCheckPermission("todolist:professorRecruit:remove")
    @Log(title = "教授聘任申请", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(todolistProfessorRecruitService.deleteWithValidByIds(List.of(ids), true));
    }
}
