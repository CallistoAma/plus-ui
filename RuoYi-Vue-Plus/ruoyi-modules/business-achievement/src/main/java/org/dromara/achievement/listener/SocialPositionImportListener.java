package org.dromara.achievement.listener;

import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.importdto.SocialPositionImportDto;
import org.dromara.achievement.domain.po.SocialPositionPo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.enums.ClaimStateEnum;
import org.dromara.achievement.service.ISocialPositionService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.SpringUtils;

import java.util.List;

@Slf4j
public class SocialPositionImportListener extends AbstractAchImportListener<SocialPositionImportDto>{

    private final ISocialPositionService socialPositionService;
    private final Boolean isReview; // 是否需要审核

    public SocialPositionImportListener(Boolean isReview) {
        this.socialPositionService = SpringUtils.getBean(ISocialPositionService.class);
        this.isReview = isReview;
    }
    @Override
    protected void doExtraProcessing(Object domain, SocialPositionImportDto dto) {
        SocialPositionPo socialPositionPo = (SocialPositionPo) domain;
        if (!isReview) {
            socialPositionPo.setClaimState(ClaimStateEnum.ADMIN.getCode());
        }
    }

    @Override
    protected Class<SocialPositionImportDto> getImportDtoClass() {
        return SocialPositionImportDto.class;
    }

    @Override
    protected Object convertToDomain(SocialPositionImportDto dto) {
        return MapstructUtils.convert(dto, SocialPositionPo.class);
    }

    @Override
    protected void saveDomain(Object domain) {
        socialPositionService.save((SocialPositionPo) domain);
    }

    @Override
    protected Long getDomainId(Object domain) {
        return ((SocialPositionPo) domain).getId();
    }

    @Override
    protected String getAllAuthors(SocialPositionImportDto dto) {
        return dto.getNameCn();
    }

    @Override
    protected List<String> getRelationAuthors(SocialPositionImportDto dto) {
        return List.of(dto.getNameCn());
    }

    @Override
    protected String getTitle(SocialPositionImportDto dto) {
        return dto.getNameCn();
    }

    @Override
    protected int getAchType() {
        return AchievementTypeEnum.SOCIAL_POSITION.getCode();
    }

}
