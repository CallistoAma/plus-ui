package org.dromara.achievement.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.compress.utils.Lists;
import org.apache.commons.lang3.StringUtils;
import org.dromara.achievement.domain.po.AchClaimPo;
import org.dromara.achievement.domain.po.AchUserPo;
import org.dromara.achievement.domain.po.GuidelinePo;
import org.dromara.achievement.domain.vo.GuidelineVo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.annotation.AutoClaim;
import org.dromara.achievement.mapper.AchClaimMapper;
import org.dromara.achievement.mapper.AchUserMapper;
import org.dromara.achievement.service.IAchDataScopeService;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.achievement.domain.dto.GuidelineDto;
import org.dromara.achievement.domain.dto.ListGuidelineDto;
import org.dromara.achievement.domain.po.GuidelinePo;
import org.dromara.achievement.domain.vo.GuidelineVo;
import org.dromara.achievement.mapper.GuidelineMapper;
import org.dromara.achievement.service.IGuidelineService;
import org.dromara.common.mybatis.helper.DataPermissionHelper;
import org.dromara.output.service.IOutputService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @author Xing
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class GuidelineServiceImpl extends ServiceImpl<GuidelineMapper, GuidelinePo> implements IGuidelineService {

    private final GuidelineMapper guidelineMapper;

    private final AchUserMapper achUserMapper;

    private  final AchClaimMapper achClaimMapper;

    private final IOutputService iOutputService;

    private final IAchDataScopeService achDataScopeService;


    @Override
    @Transactional(rollbackFor = Exception.class)
    @AutoClaim(AchievementTypeEnum.GUIDELINE)
    public Map<String,Long> save(GuidelineDto guidelineDto) {
        GuidelinePo guidelinePo = MapstructUtils.convert(guidelineDto, GuidelinePo.class);
        guidelineMapper.insert(guidelinePo);
        return Map.of("id",guidelinePo.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean update(GuidelineDto guidelineDto) {
        GuidelinePo po = this.getById(guidelineDto.getId());
        if (null == po) {
            throw new ServiceException("未找到数据");
        }
        BeanUtils.copyProperties(guidelineDto, po);
        return this.updateById(po);
    }

    @Override
    public IPage<GuidelineVo> listData(ListGuidelineDto listGuidelineDto, PageQuery pageQuery) {
        List<Long> ids = achDataScopeService.getUserAchievementIds(AchievementTypeEnum.GUIDELINE);
        Page<GuidelinePo> page = this.page(pageQuery.build(), Wrappers.<GuidelinePo>lambdaQuery()
            .like(StringUtils.isNotBlank(listGuidelineDto.getName()), GuidelinePo::getName, listGuidelineDto.getName())
            .like(StringUtils.isNotBlank(listGuidelineDto.getPeriodical()), GuidelinePo::getPeriodical, listGuidelineDto.getPeriodical())
            .like(StringUtils.isNotBlank(listGuidelineDto.getYear()), GuidelinePo::getYear, listGuidelineDto.getYear())
            .like(StringUtils.isNotBlank(listGuidelineDto.getNamedAuthor()), GuidelinePo::getNamedAuthor, listGuidelineDto.getNamedAuthor())
            .like(StringUtils.isNotBlank(listGuidelineDto.getAuthor()), GuidelinePo::getAuthor, listGuidelineDto.getAuthor())
            .like(StringUtils.isNotBlank(listGuidelineDto.getOrganization()), GuidelinePo::getOrganization, listGuidelineDto.getOrganization())
            .eq(StringUtils.isNotBlank(listGuidelineDto.getType()), GuidelinePo::getType, listGuidelineDto.getType())
            .eq(ObjectUtils.isNotEmpty(listGuidelineDto.getClaimState()), GuidelinePo::getClaimState, listGuidelineDto.getClaimState())
            .in(ids!=null&&!ids.isEmpty(), GuidelinePo::getId, ids)
            .orderByDesc(GuidelinePo::getId)); // 倒序排列
        IPage<GuidelineVo> resultPage = new Page<>();
        BeanUtils.copyProperties(page, resultPage);
        if (CollectionUtils.isEmpty(page.getRecords())) {
            return resultPage;
        }
        List<GuidelineVo> resultList = Lists.newArrayList();
        page.getRecords().forEach(po -> {
            GuidelineVo vo = new GuidelineVo();
            BeanUtils.copyProperties(po, vo);
            resultList.add(vo);
        });
        resultPage.setRecords(resultList);
        return resultPage;
    }

    @Override
    public List<GuidelineDto> exportList(GuidelineDto dto) {
        List<Long> ids = achDataScopeService.getUserAchievementIds(AchievementTypeEnum.GUIDELINE);
        List<GuidelinePo> guidelinePos = guidelineMapper.selectList(Wrappers.<GuidelinePo>lambdaQuery()
            .like(StringUtils.isNotBlank(dto.getName()), GuidelinePo::getName, dto.getName())
            .like(StringUtils.isNotBlank(dto.getPeriodical()), GuidelinePo::getPeriodical, dto.getPeriodical())
            .like(StringUtils.isNotBlank(dto.getYear()), GuidelinePo::getYear, dto.getYear())
            .like(StringUtils.isNotBlank(dto.getNamedAuthor()), GuidelinePo::getNamedAuthor, dto.getNamedAuthor())
            .like(StringUtils.isNotBlank(dto.getAuthor()), GuidelinePo::getAuthor, dto.getAuthor())
            .like(StringUtils.isNotBlank(dto.getOrganization()), GuidelinePo::getOrganization, dto.getOrganization())
            .eq(ObjectUtils.isNotEmpty(dto.getClaimState()), GuidelinePo::getClaimState, dto.getClaimState())
            .in(ids!=null&&!ids.isEmpty(), GuidelinePo::getId, ids)
            .orderByDesc(GuidelinePo::getId));
        List<GuidelineDto> guidelineDtos = Lists.newArrayList();
        guidelinePos.forEach(po -> {
            GuidelineDto guidelineDto = new GuidelineDto();
            BeanUtils.copyProperties(po, guidelineDto);
            guidelineDtos.add(guidelineDto);
        });
        return guidelineDtos;
    }

    @Override
    @Transactional
    public void removeAllData(List<Long> ids) {
        guidelineMapper.deleteByIds(ids);
        achClaimMapper.delete(Wrappers.<AchClaimPo>lambdaQuery().in(AchClaimPo::getOriginDataId, ids));
        achUserMapper.delete(Wrappers.<AchUserPo>lambdaQuery().in(AchUserPo::getOriginDataId, ids));
        iOutputService.delete(AchievementTypeEnum.GUIDELINE.getCode(),ids);
    }

    @Override
    public List<GuidelineVo> listDataByids(List<Long> ids) {
        List<GuidelinePo> page = this.listByIds(ids);
        List<GuidelineVo> resultPage = new ArrayList<>();

        List<GuidelineVo> resultList = Lists.newArrayList();
        page.forEach(po -> {
            GuidelineVo vo = new GuidelineVo();
            BeanUtils.copyProperties(po, vo);
            resultList.add(vo);
        });
        return resultList;
    }
}
