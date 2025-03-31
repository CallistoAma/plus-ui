package org.dromara.appointment.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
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
import org.dromara.appointment.domain.Promise;
import org.dromara.appointment.domain.bo.PromiseBo;
import org.dromara.appointment.domain.vo.PromiseVo;
import org.dromara.appointment.service.IPromiseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.*;
import java.util.concurrent.TimeUnit;

/**
 * 申请承诺Controller
 *
 * @author
 * @date 2025-03-08
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/appointment/promise")
public class PromiseController extends BaseController {

    private final IPromiseService promiseService;

    /**
     * 查询申请承诺列表
     */
    @GetMapping("/list")
    public TableDataInfo<PromiseVo> list(@Validated(QueryGroup.class) PromiseBo bo, PageQuery pageQuery) {
        return promiseService.queryPageList(bo, pageQuery);
    }

    /**
     * 自定义分页查询
     */
    @SaCheckPermission("appointment:promise:list")
    @GetMapping("/page")
    public TableDataInfo<PromiseVo> page(@Validated(QueryGroup.class) PromiseBo bo, PageQuery pageQuery) {
        return promiseService.customPageList(bo, pageQuery);
    }

    /**
     * 导出申请承诺列表
     */
    @SaCheckPermission("appointment:promise:export")
    @Log(title = "申请承诺", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated PromiseBo bo, HttpServletResponse response) {
        List<PromiseVo> list = promiseService.queryList(bo);
        ExcelUtil.exportExcel(list, "申请承诺", PromiseVo.class, response);
    }

    /**
     * 获取申请承诺详细信息
     *
     * @param id 申请承诺ID
     */
    @SaCheckPermission("appointment:promise:query")
    @GetMapping("/{id}")
    public R<PromiseVo> getInfo(@NotNull(message = "主键不能为空")
                                @PathVariable("id") Integer id) {
        return R.ok(promiseService.queryById(id));
    }

    /**
     * 新增申请承诺
     */
    @SaCheckPermission("appointment:promise:add")
    @Log(title = "申请承诺", businessType = BusinessType.INSERT)
    @RepeatSubmit(interval = 2, timeUnit = TimeUnit.SECONDS, message = "{repeat.submit.message}")
    @PostMapping("/save")
    public R<Integer> add(@RequestBody PromiseBo bo) {
        ValidatorUtils.validate(bo, AddGroup.class);
        return R.ok(promiseService.insertByBo(bo));
    }

    /**
     * 修改申请承诺
     */
    @SaCheckPermission("appointment:promise:edit")
    @Log(title = "申请承诺", businessType = BusinessType.UPDATE)
    @RepeatSubmit
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PromiseBo bo) {
        return toAjax(promiseService.updateByBo(bo));
    }

    /**
     * 删除申请承诺
     *
     * @param ids 申请承诺ID串
     */
    @SaCheckPermission("appointment:promise:remove")
    @Log(title = "申请承诺", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Integer[] ids) {
        return toAjax(promiseService.deleteWithValidByIds(Arrays.asList(ids), true));
    }
}
