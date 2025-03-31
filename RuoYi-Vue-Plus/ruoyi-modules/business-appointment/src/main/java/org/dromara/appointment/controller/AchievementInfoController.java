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
import org.dromara.appointment.domain.AchievementInfo;
import org.dromara.appointment.domain.bo.AchievementInfoBo;
import org.dromara.appointment.domain.vo.AchievementInfoVo;
import org.dromara.appointment.service.IAchievementInfoService;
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
 * 业绩成果Controller
 *
 * @author
 * @date 2025-03-08
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/appointment/achievementInfo")
public class AchievementInfoController extends BaseController {

    private final IAchievementInfoService achievementInfoService;

    /**
     * 查询业绩成果列表
     */
    @GetMapping("/list")
    public TableDataInfo<AchievementInfoVo> list(@Validated(QueryGroup.class) AchievementInfoBo bo, PageQuery pageQuery) {
        return achievementInfoService.queryPageList(bo, pageQuery);
    }

    /**
     * 自定义分页查询
     */
    @SaCheckPermission("appointment:achievementInfo:list")
    @GetMapping("/page")
    public TableDataInfo<AchievementInfoVo> page(@Validated(QueryGroup.class) AchievementInfoBo bo, PageQuery pageQuery) {
        return achievementInfoService.customPageList(bo, pageQuery);
    }

    /**
     * 导出业绩成果列表
     */
    @SaCheckPermission("appointment:achievementInfo:export")
    @Log(title = "业绩成果", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated AchievementInfoBo bo, HttpServletResponse response) {
        List<AchievementInfoVo> list = achievementInfoService.queryList(bo);
        ExcelUtil.exportExcel(list, "业绩成果", AchievementInfoVo.class, response);
    }

    /**
     * 获取业绩成果详细信息
     *
     * @param id 业绩成果ID
     */
    @SaCheckPermission("appointment:achievementInfo:query")
    @GetMapping("/{id}")
    public R<AchievementInfoVo> getInfo(@NotNull(message = "主键不能为空")
                                        @PathVariable("id") Integer id) {
        return R.ok(achievementInfoService.queryById(id));
    }

    /**
     * 新增业绩成果
     */
    @SaCheckPermission("appointment:achievementInfo:add")
    @Log(title = "业绩成果", businessType = BusinessType.INSERT)
    @RepeatSubmit(interval = 2, timeUnit = TimeUnit.SECONDS, message = "{repeat.submit.message}")
    @PostMapping("/save")
    public R<Integer> add(@RequestBody AchievementInfoBo bo) {
        ValidatorUtils.validate(bo, AddGroup.class);
        Integer id = achievementInfoService.insertByBo(bo);
        if (id == 0){
            throw new RuntimeException("id is 000000");
        }
        return R.ok(id);
    }

    /**
     * 修改业绩成果
     */
    @SaCheckPermission("appointment:achievementInfo:edit")
    @Log(title = "业绩成果", businessType = BusinessType.UPDATE)
    @RepeatSubmit
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody AchievementInfoBo bo) {
        return toAjax(achievementInfoService.updateByBo(bo));
    }

    /**
     * 删除业绩成果
     *
     * @param ids 业绩成果ID串
     */
    @SaCheckPermission("appointment:achievementInfo:remove")
    @Log(title = "业绩成果", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Integer[] ids) {
        return toAjax(achievementInfoService.deleteWithValidByIds(Arrays.asList(ids), true));
    }
}
