package org.dromara.achievement.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.dto.SocialPositionDto;
import org.dromara.achievement.domain.po.AchClaimPo;
import org.dromara.achievement.domain.po.AchUserPo;
import org.dromara.achievement.domain.po.SocialPositionPo;
import org.dromara.achievement.domain.vo.SocialPositionVo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.annotation.AutoClaim;
import org.dromara.achievement.mapper.AchClaimMapper;
import org.dromara.achievement.mapper.AchUserMapper;
import org.dromara.achievement.mapper.SocialPositionMapper;
import org.dromara.achievement.service.IAchDataScopeService;
import org.dromara.achievement.service.ISocialPositionService;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;


/**
 * 社会任职服务实现类
 *
 * @author Randy
 * @since 2024-11-16
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SocialPositionServiceImpl extends ServiceImpl<SocialPositionMapper, SocialPositionPo> implements ISocialPositionService {

    private final SocialPositionMapper socialPositionMapper;

    private final AchUserMapper achUserMapper;

    private final IAchDataScopeService achDataScopeService;

    private final AchClaimMapper achClaimMapper;

    @Override
    public TableDataInfo<SocialPositionVo> queryPageList(SocialPositionDto dto, PageQuery pageQuery) {
        LambdaQueryWrapper<SocialPositionPo> queryWrapper = buildQueryWrapper(dto);
        IPage<SocialPositionVo> result = socialPositionMapper.selectVoPage(pageQuery.build(), queryWrapper);
        return TableDataInfo.build(result);
    }

    @Override
    public SocialPositionVo queryById(Long id) {
        SocialPositionPo po = this.getById(id);
        if (po == null) {
            throw new ServiceException("未找到该社会任职数据");
        }
        return MapstructUtils.convert(po, SocialPositionVo.class);
    }

    @Override
    public boolean updateSocialPosition(SocialPositionDto dto) {
        SocialPositionPo existingPo = this.getById(dto.getId());
        if (existingPo == null) {
            throw new ServiceException("未找到该社会任职数据");
        }
        SocialPositionPo updatedPo = MapstructUtils.convert(dto, SocialPositionPo.class);
        return socialPositionMapper.updateById(updatedPo) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @AutoClaim(AchievementTypeEnum.SOCIAL_POSITION)
    public Map<String, Long> add(SocialPositionDto dto) {
        // 校验是否存在重复数据（例如，单位 + 姓名 或其他关键字段）
        LambdaQueryWrapper<SocialPositionPo> queryWrapper = Wrappers.<SocialPositionPo>lambdaQuery()
            .eq(SocialPositionPo::getUnit, dto.getUnit())
            .eq(SocialPositionPo::getNameCn, dto.getNameCn())
            .eq(SocialPositionPo::getType, dto.getType());
        if (socialPositionMapper.selectOne(queryWrapper) != null) {
            throw new ServiceException("当前社会任职数据已存在");
        }
        // 插入数据
        SocialPositionPo po = MapstructUtils.convert(dto, SocialPositionPo.class);
        socialPositionMapper.insert(po);
        return Map.of("id", po.getId());
    }

    @Override
    public List<SocialPositionVo> queryList(SocialPositionDto dto) {
        LambdaQueryWrapper<SocialPositionPo> lqw = buildQueryWrapper(dto);
        return baseMapper.selectVoList(lqw);
    }

    @Override
    @Transactional
    public boolean deleteByIds(List<Long> ids) {
        achClaimMapper.delete(Wrappers.<AchClaimPo>lambdaQuery().in(AchClaimPo::getOriginDataId, ids));
        achUserMapper.delete(Wrappers.<AchUserPo>lambdaQuery().in(AchUserPo::getOriginDataId, ids));
        return baseMapper.deleteByIds(ids)>0;
    }

    /**
     * 构建查询条件
     *
     * @param dto 查询条件
     * @return LambdaQueryWrapper
     */
    private LambdaQueryWrapper<SocialPositionPo> buildQueryWrapper(SocialPositionDto dto) {
        List<Long> ids = achDataScopeService.getUserAchievementIds(AchievementTypeEnum.SOCIAL_POSITION);
        LambdaQueryWrapper<SocialPositionPo> wrapper = Wrappers.lambdaQuery();
        wrapper.like(dto.getUnit() != null, SocialPositionPo::getUnit, dto.getUnit())
                .like(dto.getNameCn() != null, SocialPositionPo::getNameCn, dto.getNameCn())
                .like(dto.getNameEn() != null, SocialPositionPo::getNameEn, dto.getNameEn())
                .like(dto.getPrimarySociety() != null, SocialPositionPo::getPrimarySociety, dto.getPrimarySociety())
                .eq(dto.getType() != null, SocialPositionPo::getType, dto.getType())
                .in(ids!=null&&!ids.isEmpty(), SocialPositionPo::getId, ids)
                .orderByDesc(SocialPositionPo::getId);
        return wrapper;
    }

}
