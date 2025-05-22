package org.dromara.achievement.handler;

import lombok.RequiredArgsConstructor;
import org.dromara.achievement.domain.po.PatentPo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.enums.ClaimStateEnum;
import org.dromara.achievement.mapper.PatentMapper;
import org.springframework.stereotype.Component;

/**
 * @Author : Randy Yan
 * @create 2025/4/20 14:34
 * @Description:
 */
@Component
@RequiredArgsConstructor
public class PatentHandler implements OriginDataHandler<PatentPo> {

    private final PatentMapper mapper;


    @Override
    public Class<PatentPo> supportType() {
        return PatentPo.class;
    }

    @Override
    public PatentPo getById(Long id) {
        return mapper.selectById(id);
    }

    @Override
    public void updateClaimState(PatentPo data, String status) {
        data.setClaimState(ClaimStateEnum.getCodeByDescription(status));
        mapper.updateById(data);
    }

    @Override
    public String extractTitle(PatentPo data) {
        return data.getTitle();
    }

    @Override
    public Integer getAchTypeCode() {
        return AchievementTypeEnum.PATENT.getCode();
    }
}


