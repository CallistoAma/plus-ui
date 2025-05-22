package org.dromara.achievement.handler;

import lombok.RequiredArgsConstructor;
import org.dromara.achievement.domain.po.AwardPo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.enums.ClaimStateEnum;
import org.dromara.achievement.mapper.AwardMapper;
import org.springframework.stereotype.Component;

/**
 * @Author : Randy Yan
 * @create 2025/4/20 14:34
 * @Description:
 */
@Component
@RequiredArgsConstructor
public class AwardHandler implements OriginDataHandler<AwardPo> {

    private final AwardMapper mapper;


    @Override
    public Class<AwardPo> supportType() {
        return AwardPo.class;
    }

    @Override
    public AwardPo getById(Long id) {
        return mapper.selectById(id);
    }

    @Override
    public void updateClaimState(AwardPo data, String status) {
        data.setClaimState(ClaimStateEnum.getCodeByDescription(status));
        mapper.updateById(data);
    }

    @Override
    public String extractTitle(AwardPo data) {
        return data.getProjectName();
    }

    @Override
    public Integer getAchTypeCode() {
        return AchievementTypeEnum.AWARD.getCode();
    }
}


