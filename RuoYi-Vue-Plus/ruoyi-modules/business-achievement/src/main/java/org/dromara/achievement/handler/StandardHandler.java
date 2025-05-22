package org.dromara.achievement.handler;

import lombok.RequiredArgsConstructor;
import org.dromara.achievement.domain.po.StandardPo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.enums.ClaimStateEnum;
import org.dromara.achievement.mapper.StandardMapper;
import org.springframework.stereotype.Component;

/**
 * @Author : Randy Yan
 * @create 2025/4/20 14:34
 * @Description:
 */
@Component
@RequiredArgsConstructor
public class StandardHandler implements OriginDataHandler<StandardPo> {

    private final StandardMapper mapper;


    @Override
    public Class<StandardPo> supportType() {
        return StandardPo.class;
    }

    @Override
    public StandardPo getById(Long id) {
        return mapper.selectById(id);
    }

    @Override
    public void updateClaimState(StandardPo data, String status) {
        data.setClaimState(ClaimStateEnum.getCodeByDescription(status));
        mapper.updateById(data);
    }

    @Override
    public String extractTitle(StandardPo data) {
        return data.getName();
    }

    @Override
    public Integer getAchTypeCode() {
        return AchievementTypeEnum.STANDARD.getCode();
    }
}


