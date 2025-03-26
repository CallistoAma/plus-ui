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
import org.dromara.todolist.domain.vo.ToDoListAnnoVo;
import org.dromara.todolist.domain.bo.ToDoListAnnoBo;
import org.dromara.todolist.service.IToDoListAnnoService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 公告
 *
 * @author YangRong Lan
 * @date 2025-02-23
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/todolist/announcement")
public class ToDoListAnnoController extends BaseController {

    private final IToDoListAnnoService toDoListAnnoService;

    /**
     * 查询公告列表
     */
    @SaCheckPermission("todolist:announcement:list")
    @GetMapping("/list")
    public TableDataInfo<ToDoListAnnoVo> list(ToDoListAnnoBo bo, PageQuery pageQuery) {
        return toDoListAnnoService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出公告列表
     */
    @SaCheckPermission("todolist:announcement:export")
    @Log(title = "公告", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ToDoListAnnoBo bo, HttpServletResponse response) {
        List<ToDoListAnnoVo> list = toDoListAnnoService.queryList(bo);
        ExcelUtil.exportExcel(list, "公告", ToDoListAnnoVo.class, response);
    }

    /**
     * 获取公告详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("todolist:announcement:query")
    @GetMapping("/{id}")
    public R<ToDoListAnnoVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(toDoListAnnoService.queryById(id));
    }

    /**
     * 新增公告
     */
    @SaCheckPermission("todolist:announcement:add")
    @Log(title = "公告", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ToDoListAnnoBo bo) {
        return toAjax(toDoListAnnoService.insertByBo(bo));
    }

    /**
     * 修改公告
     */
    @SaCheckPermission("todolist:announcement:edit")
    @Log(title = "公告", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ToDoListAnnoBo bo) {
        return toAjax(toDoListAnnoService.updateByBo(bo));
    }

    /**
     * 删除公告
     *
     * @param ids 主键串
     */
    @SaCheckPermission("todolist:announcement:remove")
    @Log(title = "公告", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(toDoListAnnoService.deleteWithValidByIds(List.of(ids), true));
    }
}
