package org.dromara.achievement.controller;

import cn.dev33.satoken.annotation.SaIgnore;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.formula.functions.T;
import org.dromara.achievement.domain.dto.DictJcrDto;
import org.dromara.achievement.domain.dto.DictTopJournalDto;
import org.dromara.achievement.domain.po.DictJcrPo;
import org.dromara.achievement.domain.vo.DictJcrVo;
import org.dromara.achievement.listener.JcrListener;
import org.dromara.achievement.listener.TopJournalListener;
import org.dromara.achievement.service.IDictJCRService;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.utils.MapstructUtils;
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
 * 字典管理-JCR
 *
 * @author Wei Hang
 * @date 2024-07-11
 */

@SaIgnore
@RestController
@RequestMapping("/dict/jcr")
@RequiredArgsConstructor
public class DictJcrController {
    private final IDictJCRService jcrService;

    @PostMapping
    public R<Void> addOne(@RequestBody DictJcrDto dto) {
        boolean saveResult = jcrService.save(MapstructUtils.convert(dto, DictJcrPo.class));
        return saveResult ? R.ok() : R.fail();
    }

    @DeleteMapping("/{id}")
    public R<Void> deleteOne(@PathVariable Long id) {
        boolean deleteResult = jcrService.removeById(id);
        return deleteResult ? R.ok() : R.fail();
    }

    @DeleteMapping
    public R<Void> deleteBatch(@RequestBody List<Long> ids) {
        boolean deleteResult = jcrService.removeBatchByIds(ids);
        return deleteResult ? R.ok() : R.fail();
    }

    @PutMapping
    public R<Void> updateOne(@RequestBody DictJcrDto dto) {
        boolean updateResult = jcrService.updateById(MapstructUtils.convert(dto, DictJcrPo.class));
        return updateResult ? R.ok() : R.fail();
    }

    @GetMapping("/{id}")
    public R<DictJcrPo> findById(@PathVariable Long id) {
        DictJcrPo jcrPo = jcrService.getById(id);
        return R.ok(jcrPo);
    }

    @GetMapping("/list")
    public TableDataInfo<DictJcrVo> retrieveJcr(DictJcrDto dto, PageQuery pageQuery) {
        return jcrService.queryList(dto, pageQuery);
    }


      @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil.exportExcel(new ArrayList<>(), "JCR信息", DictJcrDto.class, response);
    }

    @PostMapping("/import")
    public R<Void> importBook(@RequestPart("jcrImportFile") MultipartFile file, boolean updateSupport) throws IOException {
        ExcelResult<DictJcrDto> result = ExcelUtil.importExcel(file.getInputStream(), DictJcrDto.class, new JcrListener(updateSupport));
        return R.ok(result.getAnalysis());
    }
}
