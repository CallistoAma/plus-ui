package org.dromara.assess.controller;

import java.util.List;

import cn.hutool.core.lang.tree.Tree;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.assess.domain.vo.AssessUserInfoVo;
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
 * 考核
 *
 * @author Lion Li
 * @date 2025-03-03
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/assess/manage")
public class AssessTableController extends BaseController {

    private final IAssessTableService assessTableService;

    /**
     * 查询考核列表
     */
    @SaCheckPermission("assess:manage:list")
    @GetMapping("/list")
    public TableDataInfo<AssessTableVo> list(AssessTableBo bo, PageQuery pageQuery) {
        return assessTableService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出考核列表
     */
    @SaCheckPermission("assess:manage:export")
    @Log(title = "考核", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(AssessTableBo bo, HttpServletResponse response) {
        List<AssessTableVo> list = assessTableService.queryList(bo);
        ExcelUtil.exportExcel(list, "考核", AssessTableVo.class, response);
    }

    /**
     * 获取考核详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("assess:manage:query")
    @GetMapping("/{id}")
    public R<AssessTableVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(assessTableService.queryById(id));
    }

    /**
     * 新增考核
     */
    @SaCheckPermission("assess:manage:add")
    @Log(title = "考核", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody AssessTableBo bo) {
        return toAjax(assessTableService.insertByBo(bo));
    }

    /**
     * 修改考核
     */
    @SaCheckPermission("assess:manage:edit")
    @Log(title = "考核", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody AssessTableBo bo) {
        return toAjax(assessTableService.updateByBo(bo));
    }

    /**
     * 删除考核
     *
     * @param ids 主键串
     */
    @SaCheckPermission("assess:manage:remove")
    @Log(title = "考核", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(assessTableService.deleteWithValidByIds(List.of(ids), true));
    }

    /**
     * 发布考核
     */
    @SaCheckPermission("assess:manage:issue")
    @Log(title = "发布考核", businessType = BusinessType.INSERT)
    @PutMapping("/issue/{assessId}/{userIds}")
    public R<Void> auditPass(@NotEmpty(message = "主键不能为空")
                             @PathVariable Long[] userIds,@PathVariable Long assessId) {
        return toAjax(assessTableService.issueAssessByIds(List.of(userIds), assessId,true));
    }

    /**
     * 获取部门树列表
     */
    @SaCheckPermission("assess:user:list")
    @GetMapping("/assessTree")
    public R<List<Tree<Long>>> assessTree(AssessTableBo assess) {
        return R.ok(assessTableService.selectAssessTreeList(assess));
    }


}
