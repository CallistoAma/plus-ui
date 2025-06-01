package org.dromara.appointment.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.appointment.utils.WordUtil;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.domain.model.LoginUser;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.ValidatorUtils;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.core.validate.QueryGroup;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.web.core.BaseController;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.excel.core.ExcelResult;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.appointment.domain.AppointmentTable;
import org.dromara.appointment.domain.bo.AppointmentTableBo;
import org.dromara.appointment.domain.vo.AppointmentTableVo;
import org.dromara.appointment.service.IAppointmentTableService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * 聘任表Controller
 *
 * @author
 * @date 2025-03-24
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/appointment/appointmentTable")
public class AppointmentTableController extends BaseController {

    private final IAppointmentTableService appointmentTableService;
    @Autowired
    private WordUtil excelService;

    /**
     * 查询聘任表列表
     */
    @GetMapping("/list")
    public TableDataInfo<AppointmentTableVo> list(@Validated(QueryGroup.class) AppointmentTableBo bo, PageQuery pageQuery) {
        return appointmentTableService.queryPageList(bo, pageQuery);
    }

    @GetMapping("/listByPostionId")
    public TableDataInfo<AppointmentTableVo> listByPostionId(
            @RequestParam(required = false) Integer positionId,
            @Validated(QueryGroup.class) AppointmentTableBo bo,
            PageQuery pageQuery) {

        bo.setPositionId(positionId); // 绑定参数到 Bo
        return appointmentTableService.queryPageListByPositionId(bo, pageQuery);
    }

    /**
     * 自定义分页查询
     */
    @SaCheckPermission("appointment:appointmentTable:list")
    @GetMapping("/page")
    public TableDataInfo<AppointmentTableVo> page(@Validated(QueryGroup.class) AppointmentTableBo bo, PageQuery pageQuery) {
        return appointmentTableService.customPageList(bo, pageQuery);
    }

    /**
     * 导出聘任表列表
     */
    @SaCheckPermission("appointment:appointmentTable:export")
    @Log(title = "聘任表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated AppointmentTableBo bo, HttpServletResponse response) {
        List<AppointmentTableVo> list = appointmentTableService.queryList(bo);
        ExcelUtil.exportExcel(list, "聘任表", AppointmentTableVo.class, response);
    }

    /**
     * 获取聘任表详细信息
     *
     * @param appointmentId 聘任表ID
     */
    @SaCheckPermission("appointment:appointmentTable:query")
    @GetMapping("/{appointmentId}")
    public R<AppointmentTableVo> getInfo(@NotNull(message = "主键不能为空")
                                         @PathVariable("appointmentId") Integer appointmentId) {
        return R.ok(appointmentTableService.queryById(appointmentId));
    }

    /**
     * 新增聘任表
     */
    @SaCheckPermission("appointment:appointmentTable:add")
    @Log(title = "聘任表", businessType = BusinessType.INSERT)
    @RepeatSubmit(interval = 2, timeUnit = TimeUnit.SECONDS, message = "{repeat.submit.message}")
    @PostMapping("/save")
    public R<Integer> add(@RequestBody AppointmentTableBo bo) {
        // 获取当前登录用户信息
        LoginUser loginUser = LoginHelper.getLoginUser();
        assert loginUser != null;
        Long userId = loginUser.getUserId();
        bo.setUserName(loginUser.getNickname());
        // 设置到业务对象
        bo.setUserId(userId);
        ValidatorUtils.validate(bo, AddGroup.class);

        return R.ok(appointmentTableService.insertByBo(bo));
    }

    @SaCheckPermission("appointment:appointmentTable:add")
    @RepeatSubmit(interval = 2, timeUnit = TimeUnit.SECONDS, message = "{repeat.submit.message}")
    @GetMapping("/saveCheck")
    public R<Boolean> addCheck(@RequestParam(required = false) Integer positionId) {
        // 获取当前登录用户信息
        LoginUser loginUser = LoginHelper.getLoginUser();
        assert loginUser != null;
        Long userId = loginUser.getUserId();

        return R.ok(appointmentTableService.checkInsertByBo(positionId, userId));
    }

    /**
     * 修改聘任表
     */
    @SaCheckPermission("appointment:appointmentTable:edit")
    @Log(title = "聘任表", businessType = BusinessType.UPDATE)
    @RepeatSubmit
    @PutMapping("/update")
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody AppointmentTableBo bo) {
        return toAjax(appointmentTableService.updateByBo(bo));
    }

    /**
     * 删除聘任表
     *
     * @param appointmentIds 聘任表ID串
     */
    @SaCheckPermission("appointment:appointmentTable:remove")
    @Log(title = "聘任表", businessType = BusinessType.DELETE)
    @DeleteMapping("/{appointmentIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Integer[] appointmentIds) {
        return toAjax(appointmentTableService.deleteWithValidByIds(Arrays.asList(appointmentIds), true));
    }

    @SaCheckPermission("appointment:appointmentTable:remove")
    @DeleteMapping("/delete")
    public R<Void> deleteById(@RequestParam(required = true) Integer appointmentId) {
        return toAjax(appointmentTableService.deleteById(appointmentId));
    }

    /**
     * 批量保存聘任表信息
     */
    @SaCheckPermission("appointment:appointmentTable:batchSave")
    @Log(title = "聘任表", businessType = BusinessType.INSERT)
    @RepeatSubmit
    @PostMapping("/batch")
    public R<Void> saveBatch(@RequestBody List<AppointmentTableBo> boList) {
        List<AppointmentTable> entityList = MapstructUtils.convert(boList, AppointmentTable.class);
        return toAjax(appointmentTableService.saveBatch(entityList));
    }

    /**
     * 查询申请信息
     */
    @GetMapping("/apply-info")
    public R applyInfo(String appointmentId) {
        return appointmentTableService.applyInfo(appointmentId);
    }




    @PostMapping("/export2")
    public void export(Integer id, HttpServletResponse response) {
        excelService.export(1, response);
    }


}
