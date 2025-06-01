package org.dromara.achievement.service.impl;


import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.compress.utils.Lists;
import org.dromara.achievement.domain.dto.PatentDto;
import org.dromara.achievement.domain.importdto.PatentImportDto;
import org.dromara.achievement.domain.importdto.SoftwareCopyrightImportDto;
import org.dromara.achievement.domain.po.AchClaimPo;
import org.dromara.achievement.domain.po.AchUserPo;
import org.dromara.achievement.domain.po.PatentPo;
import org.dromara.achievement.domain.po.PatentPo;
import org.dromara.achievement.domain.vo.PatentVo;
import org.dromara.achievement.domain.vo.PatentVo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.annotation.AutoClaim;
import org.dromara.achievement.enums.PatentType;
import org.dromara.achievement.listener.PatentImportListener;
import org.dromara.achievement.listener.SoftwareCopyrightImportListener;
import org.dromara.achievement.mapper.AchClaimMapper;
import org.dromara.achievement.mapper.AchUserMapper;
import org.dromara.achievement.mapper.PatentMapper;
import org.dromara.achievement.service.IAchDataScopeService;
import org.dromara.achievement.service.IPatentService;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.excel.core.ExcelResult;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.output.service.IOutputService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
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
 * @author Randy Yan
 * 专利数据
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class PatentServiceImpl extends ServiceImpl<PatentMapper, PatentPo> implements IPatentService {

    private final PatentMapper patentMapper;

    private final IAchDataScopeService achDataScopeService;

    private final AchUserMapper achUserMapper;

    private final AchClaimMapper achClaimMapper;

    private final IOutputService iOutputService;


    @Override
    public TableDataInfo<PatentVo> queryPageList(PatentDto dto, PageQuery pageQuery) {
        LambdaQueryWrapper<PatentPo> lqw = buildQueryWrapper(dto);
        Page<PatentPo> page = this.page(pageQuery.build(), lqw);
        IPage<PatentVo> resultPage = new Page<>();
        BeanUtils.copyProperties(page, resultPage);
        if (CollectionUtils.isEmpty(page.getRecords())) {
            return TableDataInfo.build();
        }
        List<PatentVo> resultList = Lists.newArrayList();
        page.getRecords().forEach(po -> {
            PatentVo vo = new PatentVo();
            BeanUtils.copyProperties(po, vo);
            resultList.add(vo);
        });
        resultPage.setRecords(resultList);
        return TableDataInfo.build(resultPage);
    }

    private LambdaQueryWrapper<PatentPo> buildQueryWrapper(PatentDto dto) {
        List<Long> ids = achDataScopeService.getUserAchievementIds(AchievementTypeEnum.PATENT);

        LambdaQueryWrapper<PatentPo> lqw = new LambdaQueryWrapper<>();
        lqw.like(dto.getPublishId() != null, PatentPo::getPublishId, dto.getPublishId())
            .like(dto.getTitle() != null, PatentPo::getTitle, dto.getTitle())
            .like(dto.getAuthorFullNames()!= null, PatentPo::getAuthorFullNames, dto.getAuthorFullNames())
//            .like(dto.getCode() != null, PatentPo::getCode, dto.getCode())
            .like(dto.getType()!=null,PatentPo::getType,dto.getType())
//            .like(dto.getOffice()!=null,PatentPo::getOffice,dto.getOffice())
            .eq(dto.getClaimState() != null, PatentPo::getClaimState, dto.getClaimState())
            .in(ids!=null&&!ids.isEmpty(), PatentPo::getId, ids)
            .orderByDesc(PatentPo::getId);
        return lqw;
    }

    @Override
    public PatentVo queryById(Long id) {
        PatentPo patentPo = this.getById(id);
        return MapstructUtils.convert(patentPo, PatentVo.class);
    }

    @Override
    public boolean updatePatent(PatentDto dto) {
        PatentPo patentPo = this.getById(dto.getId());
        if (null == patentPo) {
            throw new ServiceException("未找到该专利数据");
        }
        return patentMapper.updateById(MapstructUtils.convert(dto, PatentPo.class)) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @AutoClaim(AchievementTypeEnum.PATENT)
    public Map<String,Long> add(PatentDto patentDto) {
        //校验专利号是否存在
        if(!PatentType.SOFTWARE_COPYRIGHT.getDescription().equals(patentDto.getType())
            && StringUtils.isNotEmpty(patentDto.getPublishId())){
            PatentPo po = this.getOne(Wrappers.<PatentPo>lambdaQuery()
                .eq(PatentPo::getPublishId, patentDto.getPublishId()));
            if(null != po) {
                throw new ServiceException("当前专利号数据已存在");
            }
        }

        PatentPo patentPo = MapstructUtils.convert(patentDto, PatentPo.class);
        patentMapper.insert(patentPo);
        return Map.of("id",patentPo.getId());
    }

    @Override
    public List<PatentDto> exportList(PatentDto dto) {
        List<PatentPo> patentPos = patentMapper.selectList(buildQueryWrapper(dto));
        List<PatentDto> patentDtos = new ArrayList<>();
        patentPos.forEach(patentPo -> {
            PatentDto patentDto = new PatentDto();
            BeanUtils.copyProperties(patentPo, patentDto);
            patentDtos.add(patentDto);
        });
        return patentDtos;
    }

    @Override
    @Transactional
    public void removeAllData(List<Long> ids) {
        patentMapper.deleteByIds(ids);
        achClaimMapper.delete(Wrappers.<AchClaimPo>lambdaQuery().in(AchClaimPo::getOriginDataId, ids));
        achUserMapper.delete(Wrappers.<AchUserPo>lambdaQuery().in(AchUserPo::getOriginDataId, ids));
        iOutputService.delete(AchievementTypeEnum.PATENT.getCode(),ids);
    }

    @Override
    public void exportImportTemplate(HttpServletResponse response) {
        try {
            String fileName = URLEncoder.encode("专利软著导入模板", StandardCharsets.UTF_8);
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setCharacterEncoding("utf-8");
            response.setHeader("Content-disposition", "attachment;filename=" + fileName + ".xlsx");

            ExcelWriter excelWriter = EasyExcel.write(response.getOutputStream()).build();
            WriteSheet patentSheet = EasyExcel.writerSheet(0, "专利数据")
                .head(PatentImportDto.class)
                .build();
            excelWriter.write(new ArrayList<>(), patentSheet);

            WriteSheet softwareSheet = EasyExcel.writerSheet(1, "软著数据")
                .head(SoftwareCopyrightImportDto.class)
                .build();
            excelWriter.write(new ArrayList<>(), softwareSheet);

            excelWriter.finish();
        } catch (IOException e) {
            throw new RuntimeException("导出模板失败", e);
        }
    }

    @Override
    public String importPatent(MultipartFile file, boolean isReview) {
        try {
            byte[] bytes = file.getBytes();
            InputStream is1 = new ByteArrayInputStream(bytes);
            InputStream is2 = new ByteArrayInputStream(bytes);
            int sheetCount = EasyExcel.read(is1).build().excelExecutor().sheetList().size();

            ExcelResult<PatentImportDto> patentResult =
                ExcelUtil.importExcel(is2, PatentImportDto.class, new PatentImportListener(isReview), 0);
            String mergedMsg = patentResult.getAnalysis();

            if (sheetCount > 1) {
                InputStream is3 = new ByteArrayInputStream(bytes);
                ExcelResult<SoftwareCopyrightImportDto> softResult = ExcelUtil.importExcel(is3, SoftwareCopyrightImportDto.class,
                    new SoftwareCopyrightImportListener(isReview), 1);
                if (softResult.getAnalysis() != null && !softResult.getAnalysis().isBlank()) {
                    mergedMsg += "<br/>" + softResult.getAnalysis();
                }
            }
            return mergedMsg;
        } catch (Exception e) {
            log.error("专利/软著导入异常", e);
            throw new RuntimeException("导入失败，请检查文件格式或内容是否正确！");
        }
    }

    @Override
    public List<PatentVo> listDataByids(List<Long> ids) {
        List<PatentPo> page = this.listByIds(ids);
        List<PatentVo> resultPage = new ArrayList<>();

        List<PatentVo> resultList = Lists.newArrayList();
        page.forEach(po -> {
            PatentVo vo = new PatentVo();
            BeanUtils.copyProperties(po, vo);
            resultList.add(vo);
        });
        return resultList;
    }

}
