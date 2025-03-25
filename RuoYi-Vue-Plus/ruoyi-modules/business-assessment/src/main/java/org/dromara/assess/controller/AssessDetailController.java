package org.dromara.assess.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.assess.domain.AssessDetail;
import org.dromara.assess.domain.bo.AssessDetailBo;
import org.dromara.assess.domain.vo.AssessDetailVo;
import org.dromara.assess.domain.vo.AssessUserInfoVo;
import org.dromara.assess.service.IAssessDetailService;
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
import org.dromara.assess.domain.vo.AssessTableVo;
import org.dromara.assess.domain.bo.AssessTableBo;
import org.dromara.assess.service.IAssessTableService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 考核填写
 *
 * @author
 * @date 2025-03-03
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/assess/detail")
public class AssessDetailController extends BaseController {

    private final IAssessDetailService assessDetailService;

    /**
     * 新增考核
     */
    @SaCheckPermission("assess:detail:add")
    @Log(title = "考核", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody AssessDetailBo bo) {
        return toAjax(assessDetailService.insertDetailByBo(bo));
    }

    /**
     * 获取考核详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("assess:detail:query")
    @GetMapping("/{id}")
    public R<AssessDetailVo> getInfo(@NotNull(message = "主键不能为空")
                                    @PathVariable Long id) {
        return R.ok(assessDetailService.queryDetailById(id));
    }

    /**
     * 查看该用户下的考核
     */
    @SaCheckPermission("assess:detail:user:list")

    @GetMapping("/list/assessments/{userId}")
    public TableDataInfo<AssessTableVo> listMyAssessmentById(@NotEmpty(message = "主键不能为空")
                                                             @PathVariable Long userId,PageQuery pageQuery) {
        return assessDetailService.queryListByUserId(userId,pageQuery);
    }

    /**
     * 查看该考核下的所有用户
     */
    @SaCheckPermission("assess:detail:assess:list")

    @GetMapping("/list/users/{assessId}")
    public TableDataInfo<AssessUserInfoVo> listUsersByAssessId(@NotNull(message = "主键不能为空")
                                                               @PathVariable Long assessId, PageQuery pageQuery) {
        return assessDetailService.queryListByAssessId(assessId,pageQuery);
    }

}
