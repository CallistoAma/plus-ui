package org.dromara.achievement.service.impl;


import cn.hutool.core.util.ObjUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.formula.functions.T;
import org.dromara.achievement.domain.dto.DictJcrDto;
import org.dromara.achievement.domain.po.DictJcrPo;
import org.dromara.achievement.domain.vo.DictJcrVo;
import org.dromara.achievement.mapper.DictJCRMapper;
import org.dromara.achievement.service.IDictJCRService;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class DictJCRServiceImpl extends ServiceImpl<DictJCRMapper, DictJcrPo> implements IDictJCRService {
    private final DictJCRMapper baseMapper;

    @Override
    public BigDecimal getImpactFactorBySourceTitle(String sourceTitle) {
        Float impactFactor = baseMapper.getImpactFactorBySourceTitle(sourceTitle);
        return impactFactor != null ? new BigDecimal(String.valueOf(impactFactor)) : null;
    }

    @Override
    public BigDecimal getImpactFactorByIssn(String issn) {
        Float impactFactor = baseMapper.getImpactFactorByIssn(issn);
        return impactFactor != null ? new BigDecimal(String.valueOf(impactFactor)) : null;

    }

    @Override
    public String getJCRBySourceTitle(String journal) {
        return baseMapper.getJCRBySourceTitle(journal);
    }

    @Override
    public String getJCRBySourceIssn(String issn) {
        return baseMapper.getJCRByIssn(issn);
    }

    @Override
    public TableDataInfo<DictJcrVo> queryList(DictJcrDto dto, PageQuery pageQuery) {
        LambdaQueryWrapper<DictJcrPo> lqw = new LambdaQueryWrapper<>();
        lqw.like(ObjUtil.isNotEmpty(dto.getJournal()), DictJcrPo::getJournal, dto.getJournal())
                .like(ObjUtil.isNotEmpty(dto.getCountry()), DictJcrPo::getCountry, dto.getCountry())
                .like(ObjUtil.isNotEmpty(dto.getIssn()), DictJcrPo::getIssn, dto.getIssn())
                .like(ObjUtil.isNotEmpty(dto.getEissn()), DictJcrPo::getEissn, dto.getEissn())
                .like(ObjUtil.isNotEmpty(dto.getWebOfScience()), DictJcrPo::getWebOfScience, dto.getWebOfScience())
                .like(ObjUtil.isNotEmpty(dto.getCategory()), DictJcrPo::getCategory, dto.getCategory())
                .like(ObjUtil.isNotEmpty(dto.getIfQuartile()), DictJcrPo::getIfQuartile, dto.getIfQuartile())
                .like(ObjUtil.isNotEmpty(dto.getCategoryRank()), DictJcrPo::getCategoryRank, dto.getCategoryRank())
                .orderByDesc(DictJcrPo::getId);
        IPage<DictJcrVo> dictJcrVoIPage = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(dictJcrVoIPage);
    }

    @Override
    public DictJcrDto selectJournalName(String journal) {
        DictJcrVo dictJcrVo = baseMapper.selectVoOne(new LambdaQueryWrapper<DictJcrPo>().eq(DictJcrPo::getJournal, journal));
        DictJcrDto dto = new DictJcrDto();
        if (dictJcrVo != null) {
            BeanUtils.copyProperties(dictJcrVo, dto);
            return dto;
        }
        return null;
    }

}
