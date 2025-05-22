package org.dromara.achievement.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.achievement.domain.dto.PrRegistrationDto;
import org.dromara.achievement.domain.dto.SocialPositionDto;
import org.dromara.achievement.domain.importdto.SocialPositionImportDto;
import org.dromara.achievement.domain.vo.SocialPositionVo;
import org.dromara.achievement.listener.PrRegistrationImportListener;
import org.dromara.achievement.listener.SocialPositionImportListener;
import org.dromara.achievement.service.ISocialPositionService;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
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
 * 社会任职（学会任职和期刊任职） Controller
 *
 * @author Randy
 * @since 2024-11-16
 */
@Validated
@RestController
@RequestMapping("/ach/social/position")
@RequiredArgsConstructor
public class SocialPositionController {

    private final ISocialPositionService socialPositionService;

    /**
     * 分页查询社会任职列表
     *
     * @param dto       查询条件
     * @param pageQuery 分页参数
     * @return 表格数据
     */
    @SaCheckPermission("achievement:position:list")
    @GetMapping("/list")
    public TableDataInfo<SocialPositionVo> list(SocialPositionDto dto, PageQuery pageQuery) {
        return socialPositionService.queryPageList(dto, pageQuery);
    }

    /**
     * 根据 ID 查询社会任职详情
     *
     * @param id 数据ID
     * @return 社会任职详情
     */
    @SaCheckPermission("achievement:position:query")
    @GetMapping("/{id}")
    public R<SocialPositionVo> query(@NotNull(message = "主键不能为空") @PathVariable Long id) {
        return R.ok(socialPositionService.queryById(id));
    }

    /**
     * 新增社会任职
     *
     * @param dto 新增的数据
     * @return 新增结果
     */
    @SaCheckPermission("achievement:position:add")
    @PostMapping("/add")
    public R<Map<String, Long>> add(@Validated(AddGroup.class) @RequestBody SocialPositionDto dto) {
        return R.ok(socialPositionService.add(dto));
    }

    /**
     * 更新社会任职
     *
     * @param dto 更新的数据
     * @return 更新结果
     */
    @SaCheckPermission("achievement:position:edit")
    @PutMapping("/update")
    public R<Void> update(@Validated(EditGroup.class) @RequestBody SocialPositionDto dto) {
        return socialPositionService.updateSocialPosition(dto) ? R.ok() : R.fail("更新失败");
    }

    /**
     * 批量删除社会任职
     *
     * @param ids 数据ID集合
     * @return 删除结果
     */
    @SaCheckPermission("achievement:position:remove")
    @DeleteMapping("/delete")
    public R<Void> delete(@RequestBody List<Long> ids) {
        return socialPositionService.deleteByIds(ids) ? R.ok() : R.fail("删除失败");
    }

    /**
     * 导出项目登记列表
     */
    @SaCheckPermission("achievement:position:export")
    @PostMapping("/export")
    public void export(SocialPositionDto dto, HttpServletResponse response) {
        List<SocialPositionVo> list = socialPositionService.queryList(dto);
        ExcelUtil.exportExcel(list, "社会任职", SocialPositionVo.class, response);
    }

    @SaCheckPermission("achievement:position:downloadTemplate")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil.exportExcel(new ArrayList<>(), "社会任职", SocialPositionImportDto.class, response);
    }

    @SaCheckPermission("achievement:position:import")
    @PostMapping("/import")
    public R<Void> importBook(@RequestPart("importFile") MultipartFile file, boolean isReview) throws IOException {
        ExcelResult<SocialPositionImportDto> result = ExcelUtil.importExcel(file.getInputStream(), SocialPositionImportDto.class, new SocialPositionImportListener(isReview));
        return R.ok(result.getAnalysis());
    }
}
