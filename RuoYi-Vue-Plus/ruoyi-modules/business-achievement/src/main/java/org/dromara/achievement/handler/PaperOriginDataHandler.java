package org.dromara.achievement.handler;

import lombok.RequiredArgsConstructor;
import org.dromara.achievement.domain.po.PaperOriginDataPo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.enums.ClaimStateEnum;
import org.dromara.achievement.mapper.PaperOriginDataMapper;
import org.springframework.stereotype.Component;

/**
 * @Author : Randy Yan
 * @create 2025/4/20 14:34
 * @Description:
 */
@Component
@RequiredArgsConstructor
public class PaperOriginDataHandler implements OriginDataHandler<PaperOriginDataPo> {

    private final PaperOriginDataMapper mapper;

    @Override
    public Class<PaperOriginDataPo> supportType() {
        return PaperOriginDataPo.class;
    }

    @Override
    public PaperOriginDataPo getById(Long id) {
        return mapper.selectById(id);
    }

    @Override
    public void updateClaimState(PaperOriginDataPo data, String status) {
        data.setClaimState(ClaimStateEnum.getCodeByDescription(status));
        mapper.updateById(data);
    }

    @Override
    public String extractTitle(PaperOriginDataPo data) {
        return data.getPaperTitle();
    }

    @Override
    public Integer getAchTypeCode() {
        return AchievementTypeEnum.PAPER.getCode();
    }
}


