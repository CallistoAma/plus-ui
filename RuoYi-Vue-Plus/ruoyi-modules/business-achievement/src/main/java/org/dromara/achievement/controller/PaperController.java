package org.dromara.achievement.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.achievement.domain.dto.PaperHandleDataDto;
import org.dromara.achievement.domain.dto.PaperOriginDataDto;
import org.dromara.achievement.domain.vo.BookInfoVo;
import org.dromara.achievement.domain.vo.PaperHandleDataVo;
import org.dromara.achievement.domain.vo.PaperOriginDataVo;
import org.dromara.achievement.listener.PaperHandleImportListener;
import org.dromara.achievement.listener.PaperImportListener;
import org.dromara.achievement.service.IPaperHandleDataService;
import org.dromara.achievement.service.IPaperOriginDataService;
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
 * @author Randy
 * 论文数据相关接口
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ach/paper")
public class PaperController {

    private final IPaperOriginDataService paperOriginDataService;

    private final IPaperHandleDataService paperHandleDataService;


    /**
     * 查询论文原始数据(未认领）
     */
    @SaCheckPermission("achievement:paper_origin:list")
    @GetMapping("/origin/list")
    public TableDataInfo<PaperOriginDataVo> list(PaperOriginDataDto dto, PageQuery pageQuery) {
        return paperOriginDataService.queryPageList(dto, pageQuery);
    }

    /**
     * 查询论文原始数据根据ID
     */
    @SaCheckPermission("achievement:paper_origin:query")
    @GetMapping("/origin/{id}")
    public R<PaperOriginDataVo> query(@NotNull(message = "主键不能为空")
                                      @PathVariable Long id) {
        return R.ok(paperOriginDataService.queryById(id));
    }

    /**
     * 新增原始数据
     */
    @SaCheckPermission("achievement:paper_origin:save")
    @PostMapping("/origin")
    public R<Map<String, Long>> save(@RequestBody PaperOriginDataDto dto) {
        return R.ok(paperOriginDataService.save(dto));
    }

    @SaCheckPermission("achievement:paper_origin:listByIds")
    @PostMapping("/listByIds")
    public R<List<PaperOriginDataVo>> listByIds(@RequestBody List<Long> ids) {
        return R.ok(paperOriginDataService.listDataByids(ids));
    }

     /**
     * 删除原始数据
     */
    @SaCheckPermission("achievement:paper_origin:remove")
    @DeleteMapping("/origin/{id}")
    public R<Void> remove(@PathVariable Long id) {
        if(paperOriginDataService.removeAllData(id))
            return R.ok("删除成功！");
        return R.fail("删除失败！");
    }

    /**
     * 查询处理后论文数据根据ID
     */
    @SaCheckPermission("achievement:paper_handle:query")
    @GetMapping("/handle/{id}")
    public R<PaperHandleDataVo> queryHandle(@NotNull(message = "主键不能为空")
                                            @PathVariable Long id) {
        return R.ok(paperHandleDataService.queryHandleById(id));
    }

    /**
     * 修改处理后论文数据根据ID
     */
    @SaCheckPermission("achievement:paper_handle:edit")
    @PutMapping("/handle/edit")
    public R<Void> editHandle(@RequestBody PaperHandleDataDto dto) {
        if (paperHandleDataService.updateHandle(dto))
            return R.ok("修改成功");
        return R.fail("修改失败");
    }

    /**
     * 认领完论文列表
     */
    @SaCheckPermission("achievement:paper_handle:list")
    @GetMapping("/handle/list")
    public TableDataInfo<PaperHandleDataVo> list(PaperHandleDataDto dto, PageQuery pageQuery) {
        return paperHandleDataService.queryPageList(dto,pageQuery);
    }

    /**
     * 认领论文数据导出
     */
    @SaCheckPermission("achievement:paper_handle:export")
    @PostMapping("/handle/export")
    public void export(PaperHandleDataDto dto, HttpServletResponse response) {
        List<PaperHandleDataDto> list = paperHandleDataService.exportClaimList(dto);
        ExcelUtil.exportExcel(list, "认领数据", PaperHandleDataDto.class, response);
    }

    /**
     * 管理员上传论文原始数据解析
     */
    @SaCheckPermission("achievement:paper:import")
    @PostMapping("/import")
    public R<Void> importPaper(@RequestPart("paperImportFile") MultipartFile file) throws IOException {
        // 使用监听器解析 Excel 数据
        ExcelResult<PaperOriginDataDto> result = ExcelUtil.importExcel(file.getInputStream(), PaperOriginDataDto.class, new PaperImportListener());
        // 返回解析结果
        return R.ok(result.getAnalysis());
    }

    /**
     * 管理员上传收录论文
     */
    @SaCheckPermission("achievement:paper_handle:import")
    @PostMapping("/handle/import")
    public R<Void> importHandlePaper(@RequestPart("paperHandleImportFile") MultipartFile file) throws IOException {
        // 使用监听器解析 Excel 数据
        ExcelResult<PaperHandleDataDto> result = ExcelUtil.importExcel(file.getInputStream(), PaperHandleDataDto.class, new PaperHandleImportListener());
        // 返回解析结果
        return R.ok(result.getAnalysis());
    }

     /**
     * 获取原始论文导入模板
     */
    @SaCheckPermission("achievement:paper:downloadTemplate")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil.exportExcel(new ArrayList<>(), "论文数据", PaperOriginDataDto.class, response);
    }
    /**
     * 获取收录论文导入模板
     */
    @SaCheckPermission("achievement:paper_handle:downloadTemplate")
    @PostMapping("/importHandleTemplate")
    public void importHandleTemplate(HttpServletResponse response) {
        ExcelUtil.exportExcel(new ArrayList<>(), "论文数据", PaperHandleDataDto.class, response);
    }

}
