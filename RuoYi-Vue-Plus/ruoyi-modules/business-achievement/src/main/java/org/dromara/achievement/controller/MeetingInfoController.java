package org.dromara.achievement.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.achievement.domain.dto.MeetingInfoDto;
import org.dromara.achievement.domain.vo.MeetingInfoVo;
import org.dromara.achievement.domain.vo.ResearchPlatformVo;
import org.dromara.achievement.listener.MeetingInfoImportListener;
import org.dromara.achievement.listener.ResearchPlatformImportListener;
import org.dromara.achievement.service.IMeetingInfoService;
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

/**
 * 会议信息 Controller
 *
 * @author Randy
 * @since 2024-11-16
 */
@Validated
@RestController
@RequestMapping("/ach/meeting/info")
@RequiredArgsConstructor
public class MeetingInfoController {

    private final IMeetingInfoService meetingInfoService;

    /**
     * 分页查询会议信息列表
     *
     * @param dto       查询条件
     * @param pageQuery 分页参数
     * @return 表格数据
     */
    @SaCheckPermission("achievement:meeting:list")
    @GetMapping("/list")
    public TableDataInfo<MeetingInfoVo> list(MeetingInfoDto dto, PageQuery pageQuery) {
        return meetingInfoService.queryPageList(dto, pageQuery);
    }

    /**
     * 根据 ID 查询会议信息详情
     *
     * @param id 数据ID
     * @return 会议信息详情
     */
    @SaCheckPermission("achievement:meeting:query")
    @GetMapping("/{id}")
    public R<MeetingInfoVo> query(@NotNull(message = "主键不能为空") @PathVariable Long id) {
        return R.ok(meetingInfoService.queryById(id));
    }

    /**
     * 新增会议信息
     *
     * @param dto 新增的数据
     * @return 新增结果
     */
    @SaCheckPermission("achievement:meeting:add")
    @PostMapping("/add")
    public R<Long> add(@Validated(AddGroup.class) @RequestBody MeetingInfoDto dto) {
        return R.ok(meetingInfoService.addMeetingInfo(dto));
    }

    /**
     * 更新会议信息
     *
     * @param dto 更新的数据
     * @return 更新结果
     */
    @SaCheckPermission("achievement:meeting:edit")
    @PutMapping("/update")
    public R<Void> update(@Validated(EditGroup.class) @RequestBody MeetingInfoDto dto) {
        return meetingInfoService.updateMeetingInfo(dto) ? R.ok() : R.fail("更新失败");
    }

    /**
     * 批量删除会议信息
     *
     * @param ids 数据ID集合
     * @return 删除结果
     */
    @SaCheckPermission("achievement:meeting:remove")
    @DeleteMapping("/delete")
    public R<Void> delete(@RequestBody List<Long> ids) {
        return meetingInfoService.removeByIds(ids) ? R.ok() : R.fail("删除失败");
    }

    /**
     * 导出会议信息
     *
     */
    @SaCheckPermission("achievement:meeting:export")
    @PostMapping("/export")
    public void export(MeetingInfoDto dto, HttpServletResponse response) {
        List<MeetingInfoVo> list = meetingInfoService.queryList(dto);
        ExcelUtil.exportExcel(list, "会议信息", MeetingInfoVo.class, response);
    }

    @SaCheckPermission("achievement:meeting:downloadTemplate")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil.exportExcel(new ArrayList<>(), "会议信息", MeetingInfoVo.class, response);
    }

    @SaCheckPermission("achievement:meeting:import")
    @PostMapping("/import")
    public R<Void> importBook(@RequestPart("importFile") MultipartFile file, boolean isReview) throws IOException {
        ExcelResult<MeetingInfoVo> result = ExcelUtil.importExcel(file.getInputStream(), MeetingInfoVo.class, new MeetingInfoImportListener(isReview));
        return R.ok(result.getAnalysis());
    }
}
