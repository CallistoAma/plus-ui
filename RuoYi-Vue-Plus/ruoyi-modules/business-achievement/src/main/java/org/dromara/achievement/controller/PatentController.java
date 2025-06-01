package org.dromara.achievement.controller;


import cn.dev33.satoken.annotation.SaCheckPermission;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.achievement.domain.dto.PatentDto;
import org.dromara.achievement.domain.dto.StandardDto;
import org.dromara.achievement.domain.importdto.PatentImportDto;
import org.dromara.achievement.domain.importdto.SoftwareCopyrightImportDto;
import org.dromara.achievement.domain.vo.GuidelineVo;
import org.dromara.achievement.domain.vo.PatentVo;
import org.dromara.achievement.listener.PatentImportListener;
import org.dromara.achievement.service.IPatentService;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.core.DefaultExcelListener;
import org.dromara.common.excel.core.ExcelResult;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;


/**
 * 专利数据 接口
 *
 * @author Randy Yan
 * @date 2024-10-02
 */
@Validated
@RestController
@RequestMapping("/ach/patent")
@RequiredArgsConstructor
public class PatentController {

    private final IPatentService patentService;

    /**
     * 查询专利数据
     */
    @SaCheckPermission("achievement:patent:list")
    @GetMapping("/list")
    public TableDataInfo<PatentVo> list(PatentDto dto, PageQuery pageQuery) {
        return patentService.queryPageList(dto, pageQuery);
    }
    @SaCheckPermission("achievement:patent:listByIds")
    @PostMapping("/listByIds")
    public R<List<PatentVo>> listByIds(@RequestBody List<Long> ids) {
        return R.ok(patentService.listDataByids(ids));
    }
    /**
     * 查询专利数据根据ID
     */
    @SaCheckPermission("achievement:patent:query")
    @GetMapping("/{id}")
    public R<PatentVo> query(@NotNull(message = "主键不能为空")
                             @PathVariable Long id) {
        return R.ok(patentService.queryById(id));
    }

    /**
     * 修改专利
     */
    @SaCheckPermission("achievement:patent:edit")
    @PutMapping("/update")
    public R<Void> editPatent(@Validated(EditGroup.class) @RequestBody PatentDto dto) {
        if (patentService.updatePatent(dto))
            return R.ok("修改成功");
        return R.fail("修改失败");
    }


    /**
     * 批量删除
     */
    @SaCheckPermission("achievement:patent:delete")
    @DeleteMapping("/delete")
    public R<Void> deletePatents(@RequestBody List<Long> ids) {
        patentService.removeAllData(ids);
        return R.ok();
    }

    /**
     * 新增专利数据
     */
    @SaCheckPermission("achievement:patent:save")
    @PostMapping("/save")
    public R<Map<String,Long>> save(@Validated(AddGroup.class) @RequestBody PatentDto patentDto) {
        return R.ok(patentService.add(patentDto));
    }


    /**
     * 获取导入模板
     */
    @SaCheckPermission("achievement:patent:downloadTemplate")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        patentService.exportImportTemplate(response);
    }

    /**
     * 管理员上传标准数据解析
     */
    @SaCheckPermission("achievement:patent:import")
    @PostMapping("/import")
    public R<Void> importPatent(@RequestPart("patentImportFile") MultipartFile file,boolean isReview) throws IOException {
        String result = patentService.importPatent(file, isReview);
        return R.ok(result);
    }

    @SaCheckPermission("achievement:patent:export")
    @PostMapping("/export")
    public void export(PatentDto dto, HttpServletResponse response) {
        List<PatentDto> list = patentService.exportList(dto);
        ExcelUtil.exportExcel(list, "专利数据", PatentDto.class, response);
    }
}

