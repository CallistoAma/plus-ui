package org.dromara.achievement.listener;

import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.importdto.ResearchPlatformImportDto;
import org.dromara.achievement.domain.po.ResearchPlatformPo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.enums.ClaimStateEnum;
import org.dromara.achievement.service.IResearchPlatformService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.SpringUtils;

import java.util.List;

@Slf4j
public class ResearchPlatformImportListener extends AbstractAchImportListener<ResearchPlatformImportDto>{
    private final IResearchPlatformService researchPlatformService;
    private final Boolean isReview; // 是否需要审核

    public ResearchPlatformImportListener(Boolean isReview) {
        this.researchPlatformService = SpringUtils.getBean(IResearchPlatformService.class);
        this.isReview = isReview;
    }

    @Override
    protected void doExtraProcessing(Object domain, ResearchPlatformImportDto dto) {
        ResearchPlatformPo platformPo = (ResearchPlatformPo) domain;
        if (!isReview) {
            platformPo.setClaimState(ClaimStateEnum.ADMIN.getCode());
        }
    }

    @Override
    protected Class<ResearchPlatformImportDto> getImportDtoClass() {
        return ResearchPlatformImportDto.class;
    }

    @Override
    protected Object convertToDomain(ResearchPlatformImportDto dto) {
        return MapstructUtils.convert(dto,ResearchPlatformPo.class);
    }

    @Override
    protected void saveDomain(Object domain) {
        researchPlatformService.save((ResearchPlatformPo) domain);
    }

    @Override
    protected Long getDomainId(Object domain) {
        return ((ResearchPlatformPo) domain).getId();
    }

    @Override
    protected String getAllAuthors(ResearchPlatformImportDto dto) {
        return dto.getLeader();
    }

    @Override
    protected List<String> getRelationAuthors(ResearchPlatformImportDto dto) {
        return List.of(dto.getLeader());
    }

    @Override
    protected String getTitle(ResearchPlatformImportDto dto) {
        return dto.getName();
    }

    @Override
    protected int getAchType() {
        return AchievementTypeEnum.RESEARCH_PLATFORM.getCode();
    }

}
