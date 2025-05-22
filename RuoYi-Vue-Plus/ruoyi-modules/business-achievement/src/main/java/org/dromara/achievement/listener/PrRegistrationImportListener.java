package org.dromara.achievement.listener;

import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.importdto.PrRegistrationImportDto;
import org.dromara.achievement.domain.po.PrRegistrationPo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.enums.ClaimStateEnum;
import org.dromara.achievement.service.IPrRegistrationService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.SpringUtils;

import java.util.List;

@Slf4j
public class PrRegistrationImportListener extends AbstractAchImportListener<PrRegistrationImportDto>{

    private final IPrRegistrationService prRegistrationService;
    private final Boolean isReview; // 是否需要审核

    public PrRegistrationImportListener(Boolean isReview) {
        this.prRegistrationService = SpringUtils.getBean(IPrRegistrationService.class);
        this.isReview = isReview;
    }

    @Override
    protected void doExtraProcessing(Object domain, PrRegistrationImportDto dto) {
        PrRegistrationPo prRegistrationPo = (PrRegistrationPo) domain;
        if(!isReview){
            prRegistrationPo.setClaimState(ClaimStateEnum.ADMIN.getCode());
        }
    }

    @Override
    protected Class<PrRegistrationImportDto> getImportDtoClass() {
        return PrRegistrationImportDto.class;
    }

    @Override
    protected Object convertToDomain(PrRegistrationImportDto dto) {
        return MapstructUtils.convert(dto, PrRegistrationPo.class);
    }

    @Override
    protected void saveDomain(Object domain) {
        prRegistrationService.save((PrRegistrationPo)domain);
    }

    @Override
    protected Long getDomainId(Object domain) {
        return ((PrRegistrationPo)domain).getId();
    }

    @Override
    protected String getAllAuthors(PrRegistrationImportDto dto) {
        return dto.getLeader();
    }

    @Override
    protected List<String> getRelationAuthors(PrRegistrationImportDto dto) {
        return List.of(dto.getLeader());
    }

    @Override
    protected String getTitle(PrRegistrationImportDto dto) {
        return dto.getProjectName();
    }

    @Override
    protected int getAchType() {
        return AchievementTypeEnum.PR_REGISTRATION.getCode();
    }

}
