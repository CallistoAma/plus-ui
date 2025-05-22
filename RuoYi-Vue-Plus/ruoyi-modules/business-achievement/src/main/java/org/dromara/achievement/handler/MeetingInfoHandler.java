package org.dromara.achievement.handler;

import lombok.RequiredArgsConstructor;
import org.dromara.achievement.domain.po.MeetingInfoPo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.enums.ClaimStateEnum;
import org.dromara.achievement.mapper.MeetingInfoMapper;
import org.springframework.stereotype.Component;

/**
 * @Author : Randy Yan
 * @create 2025/4/20 14:34
 * @Description:
 */
@Component
@RequiredArgsConstructor
public class MeetingInfoHandler implements OriginDataHandler<MeetingInfoPo> {

    private final MeetingInfoMapper mapper;


    @Override
    public Class<MeetingInfoPo> supportType() {
        return MeetingInfoPo.class;
    }

    @Override
    public MeetingInfoPo getById(Long id) {
        return mapper.selectById(id);
    }

    @Override
    public void updateClaimState(MeetingInfoPo data, String status) {
        data.setClaimState(ClaimStateEnum.getCodeByDescription(status));
        mapper.updateById(data);
    }

    @Override
    public String extractTitle(MeetingInfoPo data) {
        return data.getMeetingName();
    }

    @Override
    public Integer getAchTypeCode() {
        return AchievementTypeEnum.MEETING_INFO.getCode();
    }
}


