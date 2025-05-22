package org.dromara.achievement.handler;

import lombok.RequiredArgsConstructor;
import org.dromara.achievement.domain.po.GuidelinePo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.enums.ClaimStateEnum;
import org.dromara.achievement.mapper.GuidelineMapper;
import org.springframework.stereotype.Component;

/**
 * @Author : Randy Yan
 * @create 2025/4/20 14:34
 * @Description:
 */
@Component
@RequiredArgsConstructor
public class GuidelineHandler implements OriginDataHandler<GuidelinePo> {

    private final GuidelineMapper mapper;


    @Override
    public Class<GuidelinePo> supportType() {
        return GuidelinePo.class;
    }

    @Override
    public GuidelinePo getById(Long id) {
        return mapper.selectById(id);
    }

    @Override
    public void updateClaimState(GuidelinePo data, String status) {
        data.setClaimState(ClaimStateEnum.getCodeByDescription(status));
        mapper.updateById(data);
    }

    @Override
    public String extractTitle(GuidelinePo data) {
        return data.getName();
    }

    @Override
    public Integer getAchTypeCode() {
        return AchievementTypeEnum.GUIDELINE.getCode();
    }
}


