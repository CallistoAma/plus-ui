package org.dromara.workflow.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.web.core.BaseController;
import org.dromara.workflow.common.ConditionalOnEnable;
import org.dromara.workflow.domain.bo.AnnualAssessFlowBo;
import org.dromara.workflow.domain.bo.TenureAssessFlowBo;
import org.dromara.workflow.domain.vo.AnnualAssessFlowVo;
import org.dromara.workflow.domain.vo.TenureAssessFlowVo;
import org.dromara.workflow.service.IAnnualAssessFlowService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@ConditionalOnEnable
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/workflow/annualAssessFlow")
public class AnnualAssessFlowController extends BaseController {
    private final IAnnualAssessFlowService annualAssessFlowService;
    /**
     * 根据detailId找到流程
     *
     * @param detailId
     */
    @SaCheckPermission("system:tenant:list")
    @GetMapping("/detail/{detailId}")
    public R<AnnualAssessFlowVo> checkFlowExit(@NotNull(message = "userId不能为空")
                                               @PathVariable Long detailId) {
        return R.ok(annualAssessFlowService.queryByDetailId(detailId));
    }

    @SaCheckPermission("system:tenant:list")
    @GetMapping("/{id}")
    public R<AnnualAssessFlowVo> getInfo(@NotNull(message = "主键不能为空")
                                         @PathVariable Long id) {
        return R.ok(annualAssessFlowService.queryById(id));
    }

    @SaCheckPermission("system:tenant:list")
    @Log(title = "聘期考核", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<AnnualAssessFlowVo> add(@Validated(AddGroup.class) @RequestBody AnnualAssessFlowBo bo) {
        return R.ok(annualAssessFlowService.insertByBo(bo));
    }

    @SaCheckPermission("system:tenant:list")
    @Log(title = "聘期考核", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<AnnualAssessFlowVo> edit(@Validated(EditGroup.class) @RequestBody AnnualAssessFlowBo bo) {
        return R.ok(annualAssessFlowService.updateByBo(bo));
    }

    @SaCheckPermission("system:tenant:list")
    @Log(title = "聘期考核", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(annualAssessFlowService.deleteWithValidByIds(List.of(ids)));
    }

    /**
     * 根据BusinessId获得TaskId
     */
    @SaCheckPermission("system:tenant:list")
    @Log(title = "请假", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @GetMapping("/getTaskId/{businessId}")
    public R<String> getTaskIdByBusinessId(@PathVariable String businessId) {
        return R.ok(annualAssessFlowService.getTaskIdByBusinessId(businessId));
    }
}
