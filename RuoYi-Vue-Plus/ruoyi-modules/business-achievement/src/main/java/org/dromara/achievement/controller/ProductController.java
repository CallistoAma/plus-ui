package org.dromara.achievement.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.achievement.domain.vo.OtherVo;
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
import org.dromara.achievement.domain.vo.ProductVo;
import org.dromara.achievement.domain.bo.ProductBo;
import org.dromara.achievement.service.ProductService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 教学成果
 *
 * @author Lion Li
 * @date 2025-02-24
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/achievement/product")
public class ProductController extends BaseController {

    private final ProductService worktime4Service;

    /**
     * 查询教学成果列表
     */
    @SaCheckPermission("achievement:product:list")
    @GetMapping("/list")
    public TableDataInfo<ProductVo> list(ProductBo bo, PageQuery pageQuery) {
        return worktime4Service.queryPageList(bo, pageQuery);
    }

    /**
     * 导出教学成果列表
     */
    @SaCheckPermission("achievement:product:export")
    @Log(title = "教学成果", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ProductBo bo, HttpServletResponse response) {
        List<ProductVo> list = worktime4Service.queryList(bo);
        ExcelUtil.exportExcel(list, "教学成果", ProductVo.class, response);
    }

    /**
     * 获取教学成果详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("achievement:product:query")
    @GetMapping("/{id}")
    public R<ProductVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(worktime4Service.queryById(id));
    }

    /**
     * 批量
     * @param ids
     * @return
     */
    @SaCheckPermission("achievement:product:listByIds")
    @GetMapping("/listByIds")
    public R<List<ProductVo>> listByIds(@RequestBody List<Long> ids) {
        return R.ok(worktime4Service.listDataByids(ids));
    }

    /**
     * 新增教学成果
     */
    @SaCheckPermission("achievement:product:add")
    @Log(title = "教学成果", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ProductBo bo) {
        return toAjax(worktime4Service.insertByBo(bo));
    }

    /**
     * 修改教学成果
     */
    @SaCheckPermission("achievement:product:edit")
    @Log(title = "教学成果", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ProductBo bo) {
        return toAjax(worktime4Service.updateByBo(bo));
    }

    /**
     * 删除教学成果
     *
     * @param ids 主键串
     */
    @SaCheckPermission("achievement:product:remove")
    @Log(title = "教学成果", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(worktime4Service.deleteWithValidByIds(List.of(ids), true));
    }

    /**
     * 提交课堂教学
     */
    @SaCheckPermission("achievement:product:submit")
    @PutMapping("/{ids}/submit")
    public R<Void> submit(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(worktime4Service.submitByIds(List.of(ids), true));
    }

    /**
     * 审核不通过课堂教学
     */
    @SaCheckPermission("achievement:product:audit")
    @PutMapping("/{ids}/auditFail")
    public R<Void> auditFail(@NotEmpty(message = "主键不能为空")
                             @PathVariable Long[] ids) {
        return toAjax(worktime4Service.auditFailByIds(List.of(ids), true));
    }

    /**
     * 审核通过课堂教学
     */
    @SaCheckPermission("achievement:product:audit")
    @PutMapping("/{ids}/auditPass")
    public R<Void> auditPass(@NotEmpty(message = "主键不能为空")
                             @PathVariable Long[] ids) {
        return toAjax(worktime4Service.auditPassByIds(List.of(ids), true));
    }
}
