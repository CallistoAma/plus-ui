package org.dromara.workflow.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.apache.ibatis.annotations.Param;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.workflow.common.ConditionalOnEnable;
import org.dromara.workflow.domain.bo.StaffProfileFlowBo;
import org.dromara.workflow.domain.vo.StaffProfileFlowVo;
import org.dromara.workflow.service.IStaffProfileFlowService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 请假
 *
 * @author may
 * @date 2023-07-21
 */
@ConditionalOnEnable
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/workflow/staffProfile")
public class StaffProfileFlowController extends BaseController {

    private final IStaffProfileFlowService StaffProfileFlowService;

    /**
     * 查询请假列表
     */
    @SaCheckPermission("system:tenant:list")
    @GetMapping("/list")
    public TableDataInfo<StaffProfileFlowVo> list(StaffProfileFlowBo bo, PageQuery pageQuery) {
        return StaffProfileFlowService.queryPageList(bo, pageQuery);
    }

    /**
     * 批量查询流程列表
     */
    @SaCheckPermission("system:tenant:list")
    @PostMapping("/listByIds")
    public TableDataInfo<StaffProfileFlowVo> listByIds(@RequestBody List<Long> ids) {
        return StaffProfileFlowService.queryByIds(ids);
    }

    /**
     * 导出请假列表
     */
    @SaCheckPermission("system:tenant:list")
    @Log(title = "请假", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(StaffProfileFlowBo bo, HttpServletResponse response) {
        List<StaffProfileFlowVo> list = StaffProfileFlowService.queryList(bo);
        ExcelUtil.exportExcel(list, "请假", StaffProfileFlowVo.class, response);
    }

    /**
     * 获取流程详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("system:tenant:list")
    @GetMapping("/{id}")
    public R<StaffProfileFlowVo> getInfo(@NotNull(message = "主键不能为空")
                                        @PathVariable Long id) {
        return R.ok(StaffProfileFlowService.queryById(id));
    }

    /**
     * 根据userId判断当前是否有正在进行的流程
     *
     * @param userId
     */
    @SaCheckPermission("system:tenant:list")
    @GetMapping("/check/{userId}")
    public R<StaffProfileFlowVo> checkFlowExit(@NotNull(message = "userId不能为空")
                                        @PathVariable Long userId) {
        StaffProfileFlowVo staffProfileFlowVo = StaffProfileFlowService.queryByUserId(userId);
        return R.ok(StaffProfileFlowService.queryByUserId(userId));
    }

    /**
     * 新增请假
     */
    @SaCheckPermission("system:tenant:list")
    @Log(title = "请假", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<StaffProfileFlowVo> add(@Validated(AddGroup.class) @RequestBody StaffProfileFlowBo bo) {
        return R.ok(StaffProfileFlowService.insertByBo(bo));
    }

    /**
     * 修改请假
     */
    @SaCheckPermission("system:tenant:list")
    @Log(title = "请假", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<StaffProfileFlowVo> edit(@Validated(EditGroup.class) @RequestBody StaffProfileFlowBo bo) {
        System.out.println(bo);
        return R.ok(StaffProfileFlowService.updateByBo(bo));
    }

    /**
     * 根据BusinessId获得TaskId
     */
    @SaCheckPermission("system:tenant:list")
    @Log(title = "请假", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @GetMapping("/getTaskId/{businessId}")
    public R<String> getTaskIdByBusinessId(@PathVariable String businessId) {
        return R.ok(StaffProfileFlowService.getTaskIdByBusinessId(businessId));
    }


//    @SaCheckPermission("system:tenant:list")
//    @Log(title = "请假", businessType = BusinessType.UPDATE)
//    @RepeatSubmit()
//    @GetMapping("/getTaskId")
//    public R<String> getTaskIdByBusinessId(@RequestParam String businessId) {
//        return R.ok(StaffProfileFlowService.getTaskIdByBusinessId(businessId));
//    }

    /**
     * 删除请假
     *
     * @param ids 主键串
     */
    @SaCheckPermission("system:tenant:list")
    @Log(title = "请假", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(StaffProfileFlowService.deleteWithValidByIds(List.of(ids)));
    }

//    @SaCheckPermission("system:tenant:list")
//    @Log(title = "请假", businessType = BusinessType.DELETE)
//    @DeleteMapping()
//    public R<Void> remove(@NotEmpty(message = "主键不能为空")
//                          @RequestParam Long[] ids) {
//        return toAjax(StaffProfileFlowService.deleteWithValidByIds(List.of(ids)));
//    }
}
