package org.dromara.achievement.handler;

import lombok.RequiredArgsConstructor;
import org.dromara.achievement.domain.po.SocialPositionPo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.enums.ClaimStateEnum;
import org.dromara.achievement.mapper.SocialPositionMapper;
import org.springframework.stereotype.Component;

/**
 * @Author : Randy Yan
 * @create 2025/4/20 14:34
 * @Description:
 */
@Component
@RequiredArgsConstructor
public class SocialPositionHandler implements OriginDataHandler<SocialPositionPo> {

    private final SocialPositionMapper mapper;


    @Override
    public Class<SocialPositionPo> supportType() {
        return SocialPositionPo.class;
    }

    @Override
    public SocialPositionPo getById(Long id) {
        return mapper.selectById(id);
    }

    @Override
    public void updateClaimState(SocialPositionPo data, String status) {
        data.setClaimState(ClaimStateEnum.getCodeByDescription(status));
        mapper.updateById(data);
    }

    @Override
    public String extractTitle(SocialPositionPo data) {
        return data.getNameCn();
    }

    @Override
    public Integer getAchTypeCode() {
        return AchievementTypeEnum.SOCIAL_POSITION.getCode();
    }
}


