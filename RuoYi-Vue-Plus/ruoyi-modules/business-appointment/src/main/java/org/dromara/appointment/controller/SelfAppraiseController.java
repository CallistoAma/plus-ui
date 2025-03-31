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
import org.dromara.appointment.domain.SelfAppraise;
import org.dromara.appointment.domain.bo.SelfAppraiseBo;
import org.dromara.appointment.domain.vo.SelfAppraiseVo;
import org.dromara.appointment.service.ISelfAppraiseService;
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
 * 自我评估Controller
 *
 * @author
 * @date 2025-03-08
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/appointment/selfappraise")
public class SelfAppraiseController extends BaseController {

    private final ISelfAppraiseService selfAppraiseService;

    /**
     * 查询自我评估列表
     */
    @GetMapping("/list")
    public TableDataInfo<SelfAppraiseVo> list(@Validated(QueryGroup.class) SelfAppraiseBo bo, PageQuery pageQuery) {
        return selfAppraiseService.queryPageList(bo, pageQuery);
    }

    /**
     * 自定义分页查询
     */
    @SaCheckPermission("appointment:selfappraise:list")
    @GetMapping("/page")
    public TableDataInfo<SelfAppraiseVo> page(@Validated(QueryGroup.class) SelfAppraiseBo bo, PageQuery pageQuery) {
        return selfAppraiseService.customPageList(bo, pageQuery);
    }



    /**
     * 导出自我评估列表
     */
    @SaCheckPermission("appointment:selfappraise:export")
    @Log(title = "自我评估", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated SelfAppraiseBo bo, HttpServletResponse response) {
        List<SelfAppraiseVo> list = selfAppraiseService.queryList(bo);
        ExcelUtil.exportExcel(list, "自我评估", SelfAppraiseVo.class, response);
    }

    /**
     * 获取自我评估详细信息
     *
     * @param id 自我评估ID
     */
    @SaCheckPermission("appointment:selfappraise:query")
    @GetMapping("/{id}")
    public R<SelfAppraiseVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Integer id) {
        return R.ok(selfAppraiseService.queryById(id));
    }

    /**
     * 新增自我评估
     */
    @SaCheckPermission("appointment:selfappraise:add")
    @Log(title = "自我评估", businessType = BusinessType.INSERT)
    @RepeatSubmit(interval = 2, timeUnit = TimeUnit.SECONDS, message = "{repeat.submit.message}")
    @PostMapping("/save")
    public R<Integer> add(@RequestBody SelfAppraiseBo bo) {
        ValidatorUtils.validate(bo, AddGroup.class);
        return R.ok(selfAppraiseService.insertByBo(bo));
    }

    /**
     * 修改自我评估
     */
    @SaCheckPermission("appointment:selfappraise:edit")
    @Log(title = "自我评估", businessType = BusinessType.UPDATE)
    @RepeatSubmit
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SelfAppraiseBo bo) {
        return toAjax(selfAppraiseService.updateByBo(bo));
    }

    /**
     * 删除自我评估
     *
     * @param ids 自我评估ID串
     */
    @SaCheckPermission("appointment:selfappraise:remove")
    @Log(title = "自我评估", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Integer[] ids) {
        return toAjax(selfAppraiseService.deleteWithValidByIds(Arrays.asList(ids), true));
    }
}
