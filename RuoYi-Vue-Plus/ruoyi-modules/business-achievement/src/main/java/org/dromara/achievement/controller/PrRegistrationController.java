package org.dromara.achievement.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.achievement.domain.dto.BookInfoDto;
import org.dromara.achievement.domain.dto.PrRegistrationDto;
import org.dromara.achievement.domain.importdto.PrRegistrationImportDto;
import org.dromara.achievement.domain.vo.PrRegistrationVo;
import org.dromara.achievement.listener.PrRegistrationImportListener;
import org.dromara.achievement.service.IPrRegistrationService;
import org.dromara.common.core.domain.R;
import org.dromara.common.excel.core.ExcelResult;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 项目登记Controller
 *
 * @Author : Randy Yan
 * @create 2024/11/16 13:36
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ach/project/registration")
public class PrRegistrationController {

    private final IPrRegistrationService prRegistrationService;

    /**
     * 查询项目登记列表
     */
    @SaCheckPermission("achievement:pr_registration:list")
    @GetMapping("/list")
    public TableDataInfo<PrRegistrationVo> list(PrRegistrationDto dto, PageQuery pageQuery) {
        return prRegistrationService.queryPageList(dto, pageQuery);
    }

    /**
     * 导出项目登记列表
     */
    @SaCheckPermission("achievement:pr_registration:export")
    @Log(title = "项目登记", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PrRegistrationDto dto, HttpServletResponse response) {
        List<PrRegistrationVo> list = prRegistrationService.queryList(dto);
        ExcelUtil.exportExcel(list, "项目登记", PrRegistrationVo.class, response);
    }

    /**
     * 获取项目登记详细信息
     */
    @SaCheckPermission("achievement:pr_registration:query")
    @GetMapping("/{id}")
    public R<PrRegistrationVo> getInfo(@NotNull(message = "主键不能为空") @PathVariable Long id) {
        return R.ok(prRegistrationService.queryById(id));
    }

    /**
     * 新增项目登记
     */
    @SaCheckPermission("achievement:pr_registration:add")
    @Log(title = "项目登记", businessType = BusinessType.INSERT)
    @PostMapping
    public R<Map<String, Long>> add(@Validated @RequestBody PrRegistrationDto dto) {
        return R.ok(prRegistrationService.insertByDto(dto));
    }

    /**
     * 修改项目登记
     */
    @SaCheckPermission("achievement:pr_registration:edit")
    @Log(title = "项目登记", businessType = BusinessType.UPDATE)
    @PutMapping
    public R<Void> edit(@Validated @RequestBody PrRegistrationDto dto) {
        return toAjax(prRegistrationService.updateByDto(dto));
    }

    /**
     * 删除项目登记
     */
    @SaCheckPermission("achievement:pr_registration:remove")
    @Log(title = "项目登记", businessType = BusinessType.DELETE)
    @DeleteMapping
    public R<Void> remove(@RequestBody List<Long> ids) {
        return toAjax(prRegistrationService.deleteWithValidByIds(ids));
    }

    @SaCheckPermission("achievement:pr_registration:downloadTemplate")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil.exportExcel(new ArrayList<>(), "项目登记信息", PrRegistrationImportDto.class, response);
    }

    @SaCheckPermission("achievement:pr_registration:import")
    @PostMapping("/import")
    public R<Void> importBook(@RequestPart("importFile") MultipartFile file, boolean isReview) throws IOException {
        ExcelResult<PrRegistrationImportDto> result = ExcelUtil.importExcel(file.getInputStream(), PrRegistrationImportDto.class, new PrRegistrationImportListener(isReview));
        return R.ok(result.getAnalysis());
    }

    /**
     * 响应返回结果
     *
     * @param rows 影响行数
     * @return 操作结果
     */
    protected R<Void> toAjax(int rows) {
        return rows > 0 ? R.ok() : R.fail();
    }
}
