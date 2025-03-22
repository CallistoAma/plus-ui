package org.dromara.achievement.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.dto.MeetingInfoDto;
import org.dromara.achievement.domain.po.MeetingInfoPo;
import org.dromara.achievement.domain.vo.MeetingInfoVo;
import org.dromara.achievement.mapper.MeetingInfoMapper;
import org.dromara.achievement.service.IMeetingInfoService;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class MeetingInfoServiceImpl extends ServiceImpl<MeetingInfoMapper, MeetingInfoPo> implements IMeetingInfoService {

    private final MeetingInfoMapper meetingInfoMapper;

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
    public boolean deleteMeetingInfo(Long id) {
        return meetingInfoMapper.deleteById(id) > 0;
    }

    @Override
    public List<MeetingInfoVo> queryList(MeetingInfoDto dto) {
        LambdaQueryWrapper<MeetingInfoPo> queryWrapper = buildQueryWrapper(dto);
        return baseMapper.selectVoList(queryWrapper);
    }

    @Override
    public Long addMeetingInfo(MeetingInfoDto dto) {
        // 校验重复数据逻辑 (例如：会议名称 + 时间)
        LambdaQueryWrapper<MeetingInfoPo> queryWrapper = Wrappers.<MeetingInfoPo>lambdaQuery()
                .eq(MeetingInfoPo::getMeetingName, dto.getMeetingName())
                .eq(MeetingInfoPo::getMeetingTime, dto.getMeetingTime());
        if (meetingInfoMapper.selectOne(queryWrapper) != null) {
            throw new ServiceException("当前会议信息已存在");
        }

        MeetingInfoPo po = MapstructUtils.convert(dto, MeetingInfoPo.class);
        if (meetingInfoMapper.insert(po) > 0) {
            assert po != null;
            return po.getId();
        }
        throw new ServiceException("新增会议信息失败");
    }

    /**
     * 构建查询条件
     *
     * @param dto 查询条件
     * @return LambdaQueryWrapper
     */
    private LambdaQueryWrapper<MeetingInfoPo> buildQueryWrapper(MeetingInfoDto dto) {
        LambdaQueryWrapper<MeetingInfoPo> wrapper = Wrappers.lambdaQuery();
        wrapper.like(dto.getMeetingName() != null, MeetingInfoPo::getMeetingName, dto.getMeetingName())
                .like(dto.getLocationCountry() != null, MeetingInfoPo::getLocationCountry, dto.getLocationCountry())
                .like(dto.getLocationCity() != null, MeetingInfoPo::getLocationCity, dto.getLocationCity())
                .eq(dto.getIsInternational() != null, MeetingInfoPo::getIsInternational, dto.getIsInternational())
                .eq(dto.getMeetingType() != null, MeetingInfoPo::getMeetingType, dto.getMeetingType())
                .eq(dto.getMeetingMode() != null, MeetingInfoPo::getMeetingMode, dto.getMeetingMode());
        return wrapper;
    }
}
