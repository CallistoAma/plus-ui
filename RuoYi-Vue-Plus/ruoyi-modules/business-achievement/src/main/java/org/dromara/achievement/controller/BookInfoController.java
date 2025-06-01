package org.dromara.achievement.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.dto.BookInfoDto;
import org.dromara.achievement.domain.importdto.BookInfoImportDto;
import org.dromara.achievement.domain.vo.AwardVo;
import org.dromara.achievement.domain.vo.BookInfoVo;
import org.dromara.achievement.listener.BookInfoImportListener;
import org.dromara.achievement.service.IBookInfoService;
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

@Validated
@RestController
@RequestMapping("/ach/book")
@RequiredArgsConstructor
@Slf4j
public class BookInfoController {

    private final IBookInfoService bookInfoService;

    /**
     * 查询信息
     */
    @SaCheckPermission("achievement:book:list")
    @GetMapping("/list")
    public TableDataInfo<BookInfoVo> list(BookInfoDto dto, PageQuery pageQuery) {
        return bookInfoService.queryPageList(dto, pageQuery);
    }

    @SaCheckPermission("achievement:book:listByIds")
    @PostMapping("/listByIds")
    public R<List<BookInfoVo>> listByIds(@RequestBody List<Long> ids) {
        return R.ok(bookInfoService.listDataByids(ids));
    }

    /**
     * 查询信息根据ID
     */
    @SaCheckPermission("achievement:book:query")
    @GetMapping("/{id}")
    public R<BookInfoVo> query(@NotNull(message = "主键不能为空")
                               @PathVariable Long id) {
        return R.ok(bookInfoService.queryById(id));
    }

    /**
     * 修改信息
     */
    @SaCheckPermission("achievement:book:edit")
    @PutMapping("/update")
    public R<Void> editBook(@Validated(EditGroup.class) @RequestBody BookInfoDto dto) {
        if (bookInfoService.updateBookInfo(dto))
            return R.ok("修改成功");
        return R.fail("修改失败");
    }

    /**
     * 批量删除信息
     */
    @SaCheckPermission("achievement:book:delete")
    @DeleteMapping("/delete")
    public R<Void> deleteBooks(@RequestBody List<Long> ids) {
        bookInfoService.removeAllData(ids);
        return R.ok();
    }

    /**
     * 新增信息
     */
    @SaCheckPermission("achievement:book:save")
    @PostMapping("/save")
    public R<Map<String, Long>> save(@Validated(AddGroup.class) @RequestBody BookInfoDto bookInfoDto) {
        return R.ok(bookInfoService.add(bookInfoDto));
    }

    /**
     * 获取导入模板
     */
    @SaCheckPermission("achievement:book:downloadTemplate")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil.exportExcel(new ArrayList<>(), "专著信息", BookInfoImportDto.class, response);
    }

    @SaCheckPermission("achievement:book:import")
    @PostMapping("/import")
    public R<Void> importBook(@RequestPart("bookImportFile") MultipartFile file,boolean isReview) throws IOException {
        ExcelResult<BookInfoImportDto> bookInfoDtoExcelResult = ExcelUtil.importExcel(file.getInputStream(), BookInfoImportDto.class, new BookInfoImportListener(isReview));
        return R.ok(bookInfoDtoExcelResult.getAnalysis());
    }

    @SaCheckPermission("achievement:book:export")
    @PostMapping("/export")
    public void export(BookInfoDto dto, HttpServletResponse response) {
        List<BookInfoDto> list = bookInfoService.exportList(dto);
        ExcelUtil.exportExcel(list, "专著数据", BookInfoDto.class, response);
    }
}
