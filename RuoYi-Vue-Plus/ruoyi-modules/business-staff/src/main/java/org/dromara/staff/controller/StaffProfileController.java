package org.dromara.staff.controller;

import java.util.List;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.staff.domain.dto.changeStatusDto;
import org.springframework.beans.BeanUtils;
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
import org.dromara.staff.domain.vo.StaffProfileVo;
import org.dromara.staff.domain.bo.StaffProfileBo;
import org.dromara.staff.service.IStaffProfileService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 教工卡信息
 *
 * @author YangRong Lan
 * @date 2025-03-17
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/staff/staffProfile")
public class StaffProfileController extends BaseController {

    private final IStaffProfileService staffProfileService;

    /**
     * 查询教工卡信息列表
     */
    @SaCheckPermission("staff:staffProfile:list")
    @GetMapping("/list")
    public TableDataInfo<StaffProfileVo> list(StaffProfileBo bo, PageQuery pageQuery) {
        return staffProfileService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出教工卡信息列表
     */
    @SaCheckPermission("staff:staffProfile:export")
    @Log(title = "教工卡信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(StaffProfileBo bo, HttpServletResponse response) {
        List<StaffProfileVo> list = staffProfileService.queryList(bo);
        ExcelUtil.exportExcel(list, "教工卡信息", StaffProfileVo.class, response);
    }

    /**
     * 获取教工卡信息详细信息
     *
     * @param userId 主键
     */
    @SaCheckPermission("staff:staffProfile:query")
    @GetMapping("/{userId}")
    public R<StaffProfileVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long userId) {
        return R.ok(staffProfileService.queryById(userId));
    }

    /**
     * 新增教工卡信息
     */
    @SaCheckPermission("staff:staffProfile:add")
    @Log(title = "教工卡信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody @Valid  StaffProfileBo bo) {
        return toAjax(staffProfileService.insertByBo(bo));
    }

    /**
     * 修改教工卡信息
     */
    @SaCheckPermission("staff:staffProfile:edit")
    @Log(title = "教工卡信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody @Valid StaffProfileBo bo) {
        System.out.println(bo);
        System.out.println("申请人userId："+bo.getUserId());
        System.out.println("申请人名称："+bo.getName());
        return toAjax(staffProfileService.updateByBo(bo));
    }

    /**
     * 修改教工卡状态
     */
    @SaCheckPermission("staff:staffProfile:edit")
    @Log(title = "教工卡状态", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping("/{userId}")
    public R<Void> changeStatus(@Validated(EditGroup.class) @PathVariable Long userId, @RequestBody changeStatusDto changeStatusDto) {
        StaffProfileVo staffProfileVo = staffProfileService.queryById(userId);
        StaffProfileBo bo=new StaffProfileBo();
        BeanUtils.copyProperties(staffProfileVo,bo);
        bo.setStatus(changeStatusDto.getStatus());
        return toAjax(staffProfileService.updateByBo(bo));
    }

    /**
     * 删除教工卡信息
     *
     * @param userIds 主键串
     */
    @SaCheckPermission("staff:staffProfile:remove")
    @Log(title = "教工卡信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{userIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] userIds) {
        return toAjax(staffProfileService.deleteWithValidByIds(List.of(userIds), true));
    }
}
