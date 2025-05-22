package org.dromara.achievement.listener;

import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.importdto.MeetingInfoImportDto;
import org.dromara.achievement.domain.po.MeetingInfoPo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.enums.ClaimStateEnum;
import org.dromara.achievement.enums.MeetingInfoType;
import org.dromara.achievement.service.IMeetingInfoService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.SpringUtils;

import java.util.List;

@Slf4j
public class MeetingInfoImportListener extends AbstractAchImportListener<MeetingInfoImportDto>{

    private final IMeetingInfoService meetingInfoService;
    private final Boolean isReview;

    public MeetingInfoImportListener(Boolean isReview) {
        this.meetingInfoService = SpringUtils.getBean(IMeetingInfoService.class);
        this.isReview = isReview;
    }

    @Override
    protected void doExtraProcessing(Object domain, MeetingInfoImportDto dto) {
        MeetingInfoPo meetingInfoPo = (MeetingInfoPo) domain;
        if(!isReview){
            meetingInfoPo.setClaimState(ClaimStateEnum.ADMIN.getCode());
        }
    }

    @Override
    protected Class<MeetingInfoImportDto> getImportDtoClass() {
        return MeetingInfoImportDto.class;
    }

    @Override
    protected Object convertToDomain(MeetingInfoImportDto dto) {
        return MapstructUtils.convert(dto,MeetingInfoPo.class);
    }

    @Override
    protected void saveDomain(Object domain) {
        meetingInfoService.save((MeetingInfoPo) domain);
    }

    @Override
    protected Long getDomainId(Object domain) {
        return ((MeetingInfoPo) domain).getId();
    }

    @Override
    protected String getAllAuthors(MeetingInfoImportDto dto) {
        MeetingInfoType type = MeetingInfoType.fromLabel(dto.getMeetingType());
        if (type == MeetingInfoType.PARTICIPANT) {
            return dto.getAttendeeName();
        } else {
            return dto.getFiller();
        }
    }

    @Override
    protected List<String> getRelationAuthors(MeetingInfoImportDto dto) {
        return List.of(getAllAuthors(dto));
    }

    @Override
    protected String getTitle(MeetingInfoImportDto dto) {
        return dto.getMeetingName();
    }

    @Override
    protected int getAchType() {
        return AchievementTypeEnum.MEETING_INFO.getCode();
    }

}
