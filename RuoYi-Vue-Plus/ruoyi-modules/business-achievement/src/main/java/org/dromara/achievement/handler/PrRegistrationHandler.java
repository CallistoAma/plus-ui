package org.dromara.achievement.handler;

import lombok.RequiredArgsConstructor;
import org.dromara.achievement.domain.po.PrRegistrationPo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.enums.ClaimStateEnum;
import org.dromara.achievement.mapper.PrRegistrationMapper;
import org.springframework.stereotype.Component;

/**
 * @Author : Randy Yan
 * @create 2025/4/20 14:34
 * @Description:
 */
@Component
@RequiredArgsConstructor
public class PrRegistrationHandler implements OriginDataHandler<PrRegistrationPo> {

    private final PrRegistrationMapper mapper;


    @Override
    public Class<PrRegistrationPo> supportType() {
        return PrRegistrationPo.class;
    }

    @Override
    public PrRegistrationPo getById(Long id) {
        return mapper.selectById(id);
    }

    @Override
    public void updateClaimState(PrRegistrationPo data, String status) {
        data.setClaimState(ClaimStateEnum.getCodeByDescription(status));
        mapper.updateById(data);
    }

    @Override
    public String extractTitle(PrRegistrationPo data) {
        return data.getProjectName();
    }

    @Override
    public Integer getAchTypeCode() {
        return AchievementTypeEnum.PR_REGISTRATION.getCode();
    }
}


