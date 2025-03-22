package org.dromara.achievement.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.achievement.domain.dto.ResearchPlatformDto;
import org.dromara.achievement.domain.po.ResearchPlatformPo;
import org.dromara.achievement.domain.vo.ResearchPlatformVo;
import org.dromara.achievement.mapper.ResearchPlatformMapper;
import org.dromara.achievement.service.IResearchPlatformService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 科研平台 Service 实现类
 */
@Service
@RequiredArgsConstructor
public class ResearchPlatformServiceImpl extends ServiceImpl<ResearchPlatformMapper, ResearchPlatformPo> implements IResearchPlatformService {

    private final ResearchPlatformMapper researchPlatformMapper;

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
    public boolean addResearchPlatform(ResearchPlatformDto dto) {
        ResearchPlatformPo po = MapstructUtils.convert(dto, ResearchPlatformPo.class);
        return this.save(po);
    }

    @Override
    public boolean deleteResearchPlatform(Long id) {
        return this.removeById(id);
    }

    @Override
    public List<ResearchPlatformVo> queryList(ResearchPlatformDto dto) {
        LambdaQueryWrapper<ResearchPlatformPo> lqw = buildQueryWrapper(dto);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ResearchPlatformPo> buildQueryWrapper(ResearchPlatformDto dto) {
        LambdaQueryWrapper<ResearchPlatformPo> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(dto.getName() != null, ResearchPlatformPo::getName, dto.getName())
                    .like(dto.getAffiliatedUnit() != null, ResearchPlatformPo::getAffiliatedUnit, dto.getAffiliatedUnit())
                    .like(dto.getLeader() != null, ResearchPlatformPo::getLeader, dto.getLeader());
        return queryWrapper;
    }
}
