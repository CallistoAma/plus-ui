package org.dromara.appointment.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.appointment.domain.PersonInfoDto;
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
import org.dromara.appointment.domain.PersonInfo;
import org.dromara.appointment.domain.bo.PersonInfoBo;
import org.dromara.appointment.domain.vo.PersonInfoVo;
import org.dromara.appointment.service.IPersonInfoService;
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
 * 人员信息Controller
 *
 * @author
 * @date 2025-03-06
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/appointment/personinfo")
public class PersonInfoController extends BaseController {

    private final IPersonInfoService personInfoService;

    /**
     * 查询人员信息列表
     */
    @GetMapping("/list")
    public TableDataInfo<PersonInfoVo> list(@Validated(QueryGroup.class) PersonInfoBo bo, PageQuery pageQuery) {
        return personInfoService.queryPageList(bo, pageQuery);
    }

    /**
     * 自定义分页查询
     */
    @SaCheckPermission("appointment:personinfo:list")
    @GetMapping("/page")
    public TableDataInfo<PersonInfoVo> page(@Validated(QueryGroup.class) PersonInfoBo bo, PageQuery pageQuery) {
        return personInfoService.customPageList(bo, pageQuery);
    }



    /**
     * 导出人员信息列表
     */
    @SaCheckPermission("appointment:personinfo:export")
    @Log(title = "人员信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated PersonInfoBo bo, HttpServletResponse response) {
        List<PersonInfoVo> list = personInfoService.queryList(bo);
        ExcelUtil.exportExcel(list, "人员信息", PersonInfoVo.class, response);
    }

    /**
     * 获取人员信息详细信息
     *
     * @param id 人员信息ID
     */
    @SaCheckPermission("appointment:personinfo:query")
    @GetMapping("/{id}")
    public R<PersonInfoVo> getInfo(@NotNull(message = "主键不能为空")
                                   @PathVariable("id") Integer id) {
        return R.ok(personInfoService.queryById(id));
    }

    /**
     * 新增人员信息
     */
    @SaCheckPermission("appointment:personinfo:add")
    @Log(title = "人员信息", businessType = BusinessType.INSERT)
    @RepeatSubmit(interval = 2, timeUnit = TimeUnit.SECONDS, message = "{repeat.submit.message}")
    @PostMapping("/save")
    public R<Integer> add(@RequestBody PersonInfoBo bo) {
        System.out.println(bo);
        ValidatorUtils.validate(bo, AddGroup.class);
        return R.ok(personInfoService.insertByBo(bo));
    }

    /**
     * 修改人员信息
     */
    @SaCheckPermission("appointment:personinfo:edit")
    @Log(title = "人员信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PersonInfoBo bo) {
        return toAjax(personInfoService.updateByBo(bo));
    }

    /**
     * 删除人员信息
     *
     * @param ids 人员信息ID串
     */
    @SaCheckPermission("appointment:personinfo:remove")
    @Log(title = "人员信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Integer[] ids) {
        return toAjax(personInfoService.deleteWithValidByIds(Arrays.asList(ids), true));
    }
}
