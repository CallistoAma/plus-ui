package org.dromara.achievement.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.achievement.domain.dto.ResearchPlatformDto;
import org.dromara.achievement.domain.importdto.ResearchPlatformImportDto;
import org.dromara.achievement.domain.vo.ResearchPlatformVo;
import org.dromara.achievement.domain.vo.SocialPositionVo;
import org.dromara.achievement.listener.ResearchPlatformImportListener;
import org.dromara.achievement.listener.SocialPositionImportListener;
import org.dromara.achievement.service.IResearchPlatformService;
import org.dromara.achievement.util.PlatformExportConvertorUtil;
import org.dromara.common.core.domain.R;
import org.dromara.common.excel.core.ExcelResult;
import org.dromara.common.excel.utils.ExcelUtil;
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
 * 科研平台 Controller
 */
@Validated
@RestController
@RequestMapping("/ach/research/platform")
@RequiredArgsConstructor
public class ResearchPlatformController {

    private final IResearchPlatformService researchPlatformService;

    /**
     * 查询科研平台列表
     */
    @SaCheckPermission("achievement:researchPlatform:list")
    @GetMapping("/list")
    public TableDataInfo<ResearchPlatformVo> list(ResearchPlatformDto dto, PageQuery pageQuery) {
        return researchPlatformService.queryPageList(dto, pageQuery);
    }

    /**
     * 查询科研平台详情
     */
    @SaCheckPermission("achievement:researchPlatform:query")
    @GetMapping("/{id}")
    public R<ResearchPlatformVo> query(@NotNull(message = "主键不能为空") @PathVariable Long id) {
        return R.ok(researchPlatformService.queryById(id));
    }

    /**
     * 新增科研平台
     */
    @SaCheckPermission("achievement:researchPlatform:add")
    @PostMapping
    public R<Map<String, Long>> add(@Validated @RequestBody ResearchPlatformDto dto) {
        return R.ok(researchPlatformService.addResearchPlatform(dto));
    }

    /**
     * 修改科研平台
     */
    @SaCheckPermission("achievement:researchPlatform:edit")
    @PutMapping
    public R<Void> edit(@Validated @RequestBody ResearchPlatformDto dto) {
        if (researchPlatformService.updateResearchPlatform(dto)) {
            return R.ok("修改成功");
        }
        return R.fail("修改失败");
    }

    /**
     * 批量删除科研平台
     */
    @SaCheckPermission("achievement:researchPlatform:remove")
    @DeleteMapping
    public R<Void> deleteBatch(@RequestBody List<Long> ids) {
        if (researchPlatformService.deleteResearchPlatform(ids)) {
            return R.ok("批量删除成功");
        }
        return R.fail("批量删除失败");
    }

    /**
     * 导出科研平台
     *
     */
    @SaCheckPermission("achievement:researchPlatform:export")
    @PostMapping("/export")
    public void export(ResearchPlatformDto dto, HttpServletResponse response) {
        List<ResearchPlatformVo> convert = PlatformExportConvertorUtil.convert(researchPlatformService.queryList(dto));
        ExcelUtil.exportExcel(convert, "科研平台", ResearchPlatformVo.class, response);
    }

    @SaCheckPermission("achievement:researchPlatform:downloadTemplate")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil.exportExcel(new ArrayList<>(), "科研平台", ResearchPlatformImportDto.class, response);
    }

    @SaCheckPermission("achievement:researchPlatform:import")
    @PostMapping("/import")
    public R<Void> importBook(@RequestPart("importFile") MultipartFile file, boolean isReview) throws IOException {
        ExcelResult<ResearchPlatformImportDto> result = ExcelUtil.importExcel(file.getInputStream(), ResearchPlatformImportDto.class, new ResearchPlatformImportListener(isReview));
        return R.ok(result.getAnalysis());
    }
}
