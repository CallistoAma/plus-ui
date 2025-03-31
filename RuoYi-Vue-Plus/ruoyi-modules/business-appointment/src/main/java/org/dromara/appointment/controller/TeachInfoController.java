package org.dromara.appointment.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.stp.StpUtil;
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
import org.dromara.appointment.domain.TeachInfo;
import org.dromara.appointment.domain.bo.TeachInfoBo;
import org.dromara.appointment.domain.vo.TeachInfoVo;
import org.dromara.appointment.service.ITeachInfoService;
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
 * 教学信息Controller
 *
 * @author
 * @date 2025-03-08
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/appointment/teachInfo")
public class TeachInfoController extends BaseController {

    private final ITeachInfoService teachInfoService;

    /**
     * 查询教学信息列表
     */
    @GetMapping("/list")
    public TableDataInfo<TeachInfoVo> list(@Validated(QueryGroup.class) TeachInfoBo bo, PageQuery pageQuery) {
        return teachInfoService.queryPageList(bo, pageQuery);
    }

    /**
     * 自定义分页查询
     */
    @SaCheckPermission("appointment:teachInfo:list")
    @GetMapping("/page")
    public TableDataInfo<TeachInfoVo> page(@Validated(QueryGroup.class) TeachInfoBo bo, PageQuery pageQuery) {
        return teachInfoService.customPageList(bo, pageQuery);
    }

    /**
     * 导出教学信息列表
     */
    @SaCheckPermission("appointment:teachInfo:export")
    @Log(title = "教学信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated TeachInfoBo bo, HttpServletResponse response) {
        List<TeachInfoVo> list = teachInfoService.queryList(bo);
        ExcelUtil.exportExcel(list, "教学信息", TeachInfoVo.class, response);
    }

    /**
     * 获取教学信息详细信息
     *
     * @param id 教学信息ID
     */
    @SaCheckPermission("appointment:teachInfo:query")
    @GetMapping("/{id}")
    public R<TeachInfoVo> getInfo(@NotNull(message = "主键不能为空")
                                  @PathVariable("id") Integer id) {
        return R.ok(teachInfoService.queryById(id));
    }

    /**
     * 新增教学信息
     */
    @SaCheckPermission("appointment:teachInfo:add")
    @Log(title = "教学信息", businessType = BusinessType.INSERT)
    @RepeatSubmit(interval = 2, timeUnit = TimeUnit.SECONDS, message = "{repeat.submit.message}")
    @PostMapping("/save")
    public R<Integer> add(@RequestBody TeachInfoBo bo) {
        // 获取当前登录用户信息
        LoginUser loginUser = LoginHelper.getLoginUser();
        assert loginUser != null;
        Long userId = loginUser.getUserId();
        // 设置到业务对象
        bo.setUserid(userId);
        ValidatorUtils.validate(bo, AddGroup.class);
        return R.ok(teachInfoService.insertByBo(bo));
    }

    /**
     * 修改教学信息
     */
    @SaCheckPermission("appointment:teachInfo:edit")
    @Log(title = "教学信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TeachInfoBo bo) {
        return toAjax(teachInfoService.updateByBo(bo));
    }

    /**
     * 删除教学信息
     *
     * @param ids 教学信息ID串
     */
    @SaCheckPermission("appointment:teachInfo:remove")
    @Log(title = "教学信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Integer[] ids) {
        return toAjax(teachInfoService.deleteWithValidByIds(Arrays.asList(ids), true));
    }
}
