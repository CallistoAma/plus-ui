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
import org.dromara.todolist.domain.vo.ToDoListRecruitTypeVo;
import org.dromara.todolist.domain.bo.ToDoListRecruitTypeBo;
import org.dromara.todolist.service.IToDoListRecruitTypeService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 聘任类型
 *
 * @author YangRong Lan
 * @date 2025-02-24
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/todolist/recruitType")
public class ToDoListRecruitTypeController extends BaseController {

    private final IToDoListRecruitTypeService toDoListRecruitTypeService;

    /**
     * 查询聘任类型列表
     */
    @SaCheckPermission("todolist:recruitType:list")
    @GetMapping("/list")
    public TableDataInfo<ToDoListRecruitTypeVo> list(ToDoListRecruitTypeBo bo, PageQuery pageQuery) {
        return toDoListRecruitTypeService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出聘任类型列表
     */
    @SaCheckPermission("todolist:recruitType:export")
    @Log(title = "聘任类型", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ToDoListRecruitTypeBo bo, HttpServletResponse response) {
        List<ToDoListRecruitTypeVo> list = toDoListRecruitTypeService.queryList(bo);
        ExcelUtil.exportExcel(list, "聘任类型", ToDoListRecruitTypeVo.class, response);
    }

    /**
     * 获取聘任类型详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("todolist:recruitType:query")
    @GetMapping("/{id}")
    public R<ToDoListRecruitTypeVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(toDoListRecruitTypeService.queryById(id));
    }

    /**
     * 新增聘任类型
     */
    @SaCheckPermission("todolist:recruitType:add")
    @Log(title = "聘任类型", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ToDoListRecruitTypeBo bo) {
        return toAjax(toDoListRecruitTypeService.insertByBo(bo));
    }

    /**
     * 修改聘任类型
     */
    @SaCheckPermission("todolist:recruitType:edit")
    @Log(title = "聘任类型", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ToDoListRecruitTypeBo bo) {
        return toAjax(toDoListRecruitTypeService.updateByBo(bo));
    }

    /**
     * 删除聘任类型
     *
     * @param ids 主键串
     */
    @SaCheckPermission("todolist:recruitType:remove")
    @Log(title = "聘任类型", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(toDoListRecruitTypeService.deleteWithValidByIds(List.of(ids), true));
    }
}
