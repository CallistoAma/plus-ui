package org.dromara.achievement.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.achievement.domain.dto.ResearchPlatformDto;
import org.dromara.achievement.domain.po.AchClaimPo;
import org.dromara.achievement.domain.po.AchUserPo;
import org.dromara.achievement.domain.po.BookInfoPo;
import org.dromara.achievement.domain.po.ResearchPlatformPo;
import org.dromara.achievement.domain.vo.ResearchPlatformVo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.annotation.AutoClaim;
import org.dromara.achievement.mapper.AchClaimMapper;
import org.dromara.achievement.mapper.AchUserMapper;
import org.dromara.achievement.mapper.ResearchPlatformMapper;
import org.dromara.achievement.service.IAchDataScopeService;
import org.dromara.achievement.service.IResearchPlatformService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.helper.DataPermissionHelper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

/**
 * 科研平台 Service 实现类
 */
@Service
@RequiredArgsConstructor
public class ResearchPlatformServiceImpl extends ServiceImpl<ResearchPlatformMapper, ResearchPlatformPo> implements IResearchPlatformService {

    private final ResearchPlatformMapper researchPlatformMapper;

    private final IAchDataScopeService achDataScopeService;

    private final AchUserMapper achUserMapper;

    private final AchClaimMapper achClaimMapper;


    @Override
    public TableDataInfo<ResearchPlatformVo> queryPageList(ResearchPlatformDto dto, PageQuery pageQuery) {
        LambdaQueryWrapper<ResearchPlatformPo> lqw = buildQueryWrapper(dto);
        IPage<ResearchPlatformVo> result = researchPlatformMapper.selectVoPage(pageQuery.build(),  lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public ResearchPlatformVo queryById(Long id) {
        ResearchPlatformPo po = this.getById(id);
        return MapstructUtils.convert(po, ResearchPlatformVo.class);
    }

    @Override
    public boolean updateResearchPlatform(ResearchPlatformDto dto) {
        ResearchPlatformPo po = MapstructUtils.convert(dto, ResearchPlatformPo.class);
        return this.updateById(po);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @AutoClaim(AchievementTypeEnum.RESEARCH_PLATFORM)
    public Map<String, Long> addResearchPlatform(ResearchPlatformDto dto) {
        ResearchPlatformPo po = MapstructUtils.convert(dto, ResearchPlatformPo.class);
        researchPlatformMapper.insert(po);
        return Map.of("id",po.getId());
    }

    @Override
    @Transactional
    public boolean deleteResearchPlatform(List<Long> ids) {
        achClaimMapper.delete(Wrappers.<AchClaimPo>lambdaQuery().in(AchClaimPo::getOriginDataId, ids));
        achUserMapper.delete(Wrappers.<AchUserPo>lambdaQuery().in(AchUserPo::getOriginDataId, ids));
        return baseMapper.deleteByIds(ids)>0;
    }

    @Override
    public List<ResearchPlatformVo> queryList(ResearchPlatformDto dto) {
        LambdaQueryWrapper<ResearchPlatformPo> lqw = buildQueryWrapper(dto);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ResearchPlatformPo> buildQueryWrapper(ResearchPlatformDto dto) {
        List<Long> ids = achDataScopeService.getUserAchievementIds(AchievementTypeEnum.RESEARCH_PLATFORM);
        LambdaQueryWrapper<ResearchPlatformPo> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(dto.getName() != null, ResearchPlatformPo::getName, dto.getName())
                    .like(dto.getAffiliatedUnit() != null, ResearchPlatformPo::getAffiliatedUnit, dto.getAffiliatedUnit())
                    .like(dto.getLeader() != null, ResearchPlatformPo::getLeader, dto.getLeader())
                    .in(ids!=null&&!ids.isEmpty(), ResearchPlatformPo::getId, ids)
                    .orderByDesc(ResearchPlatformPo::getId);
        return queryWrapper;
    }

}
