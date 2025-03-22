package org.dromara.achievement.controller;


import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaIgnore;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.dromara.achievement.domain.dto.BookInfoDto;
import org.dromara.achievement.domain.dto.DictTopJournalDto;
import org.dromara.achievement.domain.po.DictTopJournalPo;
import org.dromara.achievement.domain.vo.DictTopJournalVo;
import org.dromara.achievement.listener.TopJournalListener;
import org.dromara.achievement.service.IDictTopJournalService;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.excel.core.DefaultExcelListener;
import org.dromara.common.excel.core.ExcelResult;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * 字典管理 -- 顶刊
 *
 * @author Liu Yang
 * @since 2024-07-11
 */

@SaIgnore
@RestController
@RequestMapping("/dict/top")
@RequiredArgsConstructor
public class DictTopJournalController {

    private final IDictTopJournalService topJournalService;

    @PostMapping
    public R<Void> addOne(@RequestBody DictTopJournalDto dto) {
        boolean b = topJournalService.saveOrUpdate(MapstructUtils.convert(dto, DictTopJournalPo.class));
        return b ? R.ok() : R.fail();
    }

    @DeleteMapping
    public R<Void> deleteBatchIds(@RequestBody List<Long> ids) {
        boolean b = topJournalService.removeBatchByIds(ids);
        return b ? R.ok() : R.fail();
    }

    @PutMapping
    public R<Void> updateOne(@RequestBody DictTopJournalDto dto) {
        boolean b = topJournalService.updateById(MapstructUtils.convert(dto, DictTopJournalPo.class));
        return b ? R.ok() : R.fail();
    }

    @GetMapping("/{id}")
    public R<DictTopJournalVo> findById(@PathVariable Long id) {
        DictTopJournalPo topJournalPo = topJournalService.getById(id);
        return R.ok(MapstructUtils.convert(topJournalPo, DictTopJournalVo.class));
    }


    @GetMapping("/list")
    public TableDataInfo<DictTopJournalVo> list(DictTopJournalDto dto, PageQuery pageQuery) {
        return topJournalService.queryList(dto,pageQuery);
    }

    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil.exportExcel(new ArrayList<>(), "顶刊信息", DictTopJournalDto.class, response);
    }

    @PostMapping("/import")
    public R<Void> importBook(@RequestPart("topImportFile") MultipartFile file,boolean updateSupport) throws IOException {
        ExcelResult<DictTopJournalDto> result = ExcelUtil.importExcel(file.getInputStream(), DictTopJournalDto.class, new TopJournalListener(updateSupport));
        return R.ok(result.getAnalysis());
    }

}

