package org.dromara.assess.controller;


import cn.dev33.satoken.annotation.SaCheckPermission;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.assess.domain.bo.AssessUserBo;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.dromara.common.web.core.BaseController;
import org.dromara.assess.domain.vo.AssessUserVo;
import org.dromara.assess.domain.bo.AssessUserBo;
import org.dromara.assess.service.IAssessUserService;
import java.util.List;

/**
 * 用户考核
 *
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/assess/user")
public class AssessUserController extends BaseController{
    private final IAssessUserService assessUserService;

    /**
     * 查询考核列表
     */
    @SaCheckPermission("assess:user:list")
    @GetMapping("/list")
    public TableDataInfo<AssessUserVo> list(AssessUserBo bo, PageQuery pageQuery) {
        return assessUserService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询单个考核的所有用户
     */
    @SaCheckPermission("assess:user:list")
    @GetMapping("/list/user/{assessId}")
    public TableDataInfo<AssessUserVo> listByAssessId(AssessUserBo bo, PageQuery pageQuery,Long assessId) {
        bo.setAssessId(assessId);
        return assessUserService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询单个用户的所有考核
     */
    @SaCheckPermission("assess:user:list")
    @GetMapping("/list/assess/{userId}")
    public TableDataInfo<AssessUserVo> listByUseId(AssessUserBo bo, PageQuery pageQuery,Long userId) {
        bo.setUserId(userId);
        return assessUserService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出考核列表
     */
    @SaCheckPermission("assess:user:export")
    @Log(title = "考核", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(AssessUserBo bo, HttpServletResponse response) {
        List<AssessUserVo> list = assessUserService.queryList(bo);
        ExcelUtil.exportExcel(list, "考核", AssessUserVo.class, response);
    }

    /**
     * 获取考核详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("assess:user:query")
    @GetMapping("/{id}")
    public R<AssessUserVo> getInfo(@NotNull(message = "主键不能为空")
                                                                 @PathVariable Long id) {
        return R.ok(assessUserService.queryById(id));
    }

    /**
     * 新增考核
     */
    @SaCheckPermission("assess:user:add")
    @Log(title = "考核", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody AssessUserBo bo) {
        return toAjax(assessUserService.insertByBo(bo));
    }

    /**
     * 修改考核
     */
    @SaCheckPermission("assess:user:edit")
    @Log(title = "考核", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody AssessUserBo bo) {
        return toAjax(assessUserService.updateByBo(bo));
    }

    /**
     * 删除考核
     *
     * @param ids 主键串
     */
    @SaCheckPermission("assess:user:remove")
    @Log(title = "考核", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(assessUserService.deleteWithValidByIds(List.of(ids), true));
    }


}
