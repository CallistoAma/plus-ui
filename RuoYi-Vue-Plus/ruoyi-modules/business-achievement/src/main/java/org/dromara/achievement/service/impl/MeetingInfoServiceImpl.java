package org.dromara.achievement.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.dto.MeetingInfoDto;
import org.dromara.achievement.domain.po.AchClaimPo;
import org.dromara.achievement.domain.po.AchUserPo;
import org.dromara.achievement.domain.po.BookInfoPo;
import org.dromara.achievement.domain.po.MeetingInfoPo;
import org.dromara.achievement.domain.vo.MeetingInfoVo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.annotation.AutoClaim;
import org.dromara.achievement.mapper.AchClaimMapper;
import org.dromara.achievement.mapper.AchUserMapper;
import org.dromara.achievement.mapper.MeetingInfoMapper;
import org.dromara.achievement.service.IAchDataScopeService;
import org.dromara.achievement.service.IMeetingInfoService;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.helper.DataPermissionHelper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class MeetingInfoServiceImpl extends ServiceImpl<MeetingInfoMapper, MeetingInfoPo> implements IMeetingInfoService {

    private final MeetingInfoMapper meetingInfoMapper;
    private final AchUserMapper achUserMapper;
    private final AchClaimMapper achClaimMapper;
    private final IAchDataScopeService achDataScopeService;

    @Override
    public TableDataInfo<MeetingInfoVo> queryPageList(MeetingInfoDto dto, PageQuery pageQuery) {
        LambdaQueryWrapper<MeetingInfoPo> queryWrapper = buildQueryWrapper(dto);
        IPage<MeetingInfoVo> result = meetingInfoMapper.selectVoPage(pageQuery.build(), queryWrapper);
        return TableDataInfo.build(result);
    }

    @Override
    public MeetingInfoVo queryById(Long id) {
        MeetingInfoPo po = this.getById(id);
        if (po == null) {
            throw new ServiceException("未找到该会议信息");
        }
        return MapstructUtils.convert(po, MeetingInfoVo.class);
    }

    @Override
    public boolean updateMeetingInfo(MeetingInfoDto dto) {
        MeetingInfoPo existingPo = this.getById(dto.getId());
        if (existingPo == null) {
            throw new ServiceException("未找到该会议信息");
        }
        MeetingInfoPo updatedPo = MapstructUtils.convert(dto, MeetingInfoPo.class);
        return meetingInfoMapper.updateById(updatedPo) > 0;
    }


    @Override
    @Transactional
    public boolean deleteMeetingInfo(List<Long> ids) {
        achClaimMapper.delete(Wrappers.<AchClaimPo>lambdaQuery().in(AchClaimPo::getOriginDataId, ids));
        achUserMapper.delete(Wrappers.<AchUserPo>lambdaQuery().in(AchUserPo::getOriginDataId, ids));
        return meetingInfoMapper.deleteByIds(ids) > 0;
    }

    @Override
    public List<MeetingInfoVo> queryList(MeetingInfoDto dto) {
        LambdaQueryWrapper<MeetingInfoPo> queryWrapper = buildQueryWrapper(dto);
        return baseMapper.selectVoList(queryWrapper);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @AutoClaim(AchievementTypeEnum.MEETING_INFO)
    public Map<String, Long> addMeetingInfo(MeetingInfoDto dto) {
        // 校验重复数据逻辑 (例如：会议名称 + 时间)
        LambdaQueryWrapper<MeetingInfoPo> queryWrapper = Wrappers.<MeetingInfoPo>lambdaQuery()
                .eq(MeetingInfoPo::getMeetingName, dto.getMeetingName())
                .eq(MeetingInfoPo::getMeetingTime, dto.getMeetingTime());
        if (meetingInfoMapper.selectOne(queryWrapper) != null) {
            throw new ServiceException("当前会议信息已存在");
        }
        MeetingInfoPo po = MapstructUtils.convert(dto, MeetingInfoPo.class);
        AchUserPo achUserPo = new AchUserPo();
        meetingInfoMapper.insert(po);
        return Map.of("id",po.getId());
    }

    /**
     * 构建查询条件
     *
     * @param dto 查询条件
     * @return LambdaQueryWrapper
     */
    private LambdaQueryWrapper<MeetingInfoPo> buildQueryWrapper(MeetingInfoDto dto) {
        List<Long> ids = achDataScopeService.getUserAchievementIds(AchievementTypeEnum.MEETING_INFO);
        LambdaQueryWrapper<MeetingInfoPo> wrapper = Wrappers.lambdaQuery();
        wrapper.like(dto.getMeetingName() != null, MeetingInfoPo::getMeetingName, dto.getMeetingName())
                .like(dto.getLocationCountry() != null, MeetingInfoPo::getLocationCountry, dto.getLocationCountry())
                .like(dto.getLocationCity() != null, MeetingInfoPo::getLocationCity, dto.getLocationCity())
                .eq(dto.getIsInternational() != null, MeetingInfoPo::getIsInternational, dto.getIsInternational())
                .eq(dto.getMeetingType() != null, MeetingInfoPo::getMeetingType, dto.getMeetingType())
                .eq(dto.getMeetingMode() != null, MeetingInfoPo::getMeetingMode, dto.getMeetingMode())
                .in(ids!=null&&!ids.isEmpty(), MeetingInfoPo::getId, ids)
                .orderByDesc(MeetingInfoPo::getId);
        return wrapper;
    }

}
