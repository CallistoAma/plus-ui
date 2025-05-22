package org.dromara.achievement.handler;

import lombok.RequiredArgsConstructor;
import org.dromara.achievement.domain.po.ResearchPlatformPo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.enums.ClaimStateEnum;
import org.dromara.achievement.mapper.ResearchPlatformMapper;
import org.springframework.stereotype.Component;

/**
 * @Author : Randy Yan
 * @create 2025/4/20 14:34
 * @Description:
 */
@Component
@RequiredArgsConstructor
public class ResearchPlatformHandler implements OriginDataHandler<ResearchPlatformPo> {

    private final ResearchPlatformMapper mapper;

    @Override
    public Class<ResearchPlatformPo> supportType() {
        return ResearchPlatformPo.class;
    }

    @Override
    public ResearchPlatformPo getById(Long id) {
        return mapper.selectById(id);
    }

    @Override
    public void updateClaimState(ResearchPlatformPo data, String status) {
        data.setClaimState(ClaimStateEnum.getCodeByDescription(status));
        mapper.updateById(data);
    }

    @Override
    public String extractTitle(ResearchPlatformPo data) {
        return data.getName();
    }

    @Override
    public Integer getAchTypeCode() {
        return AchievementTypeEnum.RESEARCH_PLATFORM.getCode();
    }
}


