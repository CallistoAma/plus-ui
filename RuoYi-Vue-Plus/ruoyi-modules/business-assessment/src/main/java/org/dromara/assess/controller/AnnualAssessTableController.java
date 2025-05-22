package org.dromara.assess.controller;

import java.util.List;

import cn.hutool.core.lang.tree.Tree;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.assess.domain.bo.AnnualAssessTableBo;
import org.dromara.assess.domain.vo.AnnualAssessTableVo;
import org.dromara.assess.domain.vo.AssessUserInfoVo;
import org.dromara.assess.service.IAnnualAssessTableService;
import org.dromara.system.domain.bo.SysDeptBo;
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
 * 年度考核
 *
 * @author Lion Li
 * @date 2025-03-03
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/annualAssess/manage")
public class AnnualAssessTableController extends BaseController {

    private final IAnnualAssessTableService annualAssessTableService;

    /**
     * 查询考核列表
     */
    @SaCheckPermission("annualAssess:manage:list")
    @GetMapping("/list")
    public TableDataInfo<AnnualAssessTableVo> list(AnnualAssessTableBo bo, PageQuery pageQuery) {
        return annualAssessTableService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出考核列表
     */
    @SaCheckPermission("annualAssess:manage:export")
    @Log(title = "考核", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(AnnualAssessTableBo bo, HttpServletResponse response) {
        List<AnnualAssessTableVo> list = annualAssessTableService.queryList(bo);
        ExcelUtil.exportExcel(list, "考核", AnnualAssessTableVo.class, response);
    }

    /**
     * 获取考核详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("annualAssess:manage:query")
    @GetMapping("/{id}")
    public R<AnnualAssessTableVo> getInfo(@NotNull(message = "主键不能为空")
                                    @PathVariable Long id) {
        return R.ok(annualAssessTableService.queryById(id));
    }

    /**
     * 新增考核
     */
    @SaCheckPermission("annualAssess:manage:add")
    @Log(title = "考核", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody AnnualAssessTableBo bo) {
        return toAjax(annualAssessTableService.insertByBo(bo));
    }

    /**
     * 修改考核
     */
    @SaCheckPermission("annualAssess:manage:edit")
    @Log(title = "考核", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody AnnualAssessTableBo bo) {
        return toAjax(annualAssessTableService.updateByBo(bo));
    }

    /**
     * 删除考核
     *
     * @param ids 主键串
     */
    @SaCheckPermission("annualAssess:manage:remove")
    @Log(title = "考核", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(annualAssessTableService.deleteWithValidByIds(List.of(ids), true));
    }

    /**
     * 发布考核
     */
    @SaCheckPermission("annualAssess:manage:issue")
    @Log(title = "发布考核", businessType = BusinessType.INSERT)
    @PutMapping("/issue/{assessId}/{userIds}")
    public R<Void> auditPass(@NotEmpty(message = "主键不能为空")
                             @PathVariable Long[] userIds,@PathVariable Long assessId) {
        return toAjax(annualAssessTableService.issueAssessByIds(List.of(userIds), assessId,true));
    }

    /**
     * 获取部门树列表
     */
    @SaCheckPermission("annualAssess:user:list")
    @GetMapping("/assessTree")
    public R<List<Tree<Long>>> assessTree(AnnualAssessTableBo assess) {
        return R.ok(annualAssessTableService.selectAssessTreeList(assess));
    }


}
