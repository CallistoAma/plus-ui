package org.dromara.achievement.listener;

import com.alibaba.fastjson.JSONObject;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.importdto.AwardImportDto;
import org.dromara.achievement.domain.po.AwardPo;
import org.dromara.achievement.domain.vo.AuthorVo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.enums.ClaimStateEnum;
import org.dromara.achievement.service.IAwardService;
import org.dromara.achievement.util.AuthorMatchUtil;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.SpringUtils;


import java.util.ArrayList;
import java.util.List;

@Slf4j
public class AwardImportListener extends AbstractAchImportListener<AwardImportDto>{

    private final IAwardService awardService;
    private final Boolean isReview; // 是否需要审核


    public AwardImportListener(Boolean isReview) {
        this.awardService = SpringUtils.getBean(IAwardService.class);
        this.isReview = isReview;
    }

    @Override
    protected void doExtraProcessing(Object domain, AwardImportDto dto) {
        AwardPo awardPo = (AwardPo) domain;
        // 设置认领状态
        if (!isReview) {
            awardPo.setClaimState(ClaimStateEnum.ADMIN.getCode());
        }

        List<AuthorVo> authorVos = new ArrayList<>();
        for (String author : getRelationAuthors(dto)) {
            AuthorVo authorVo = new AuthorVo();
            authorVo.setName(author);
            authorVos.add(authorVo);
        }
        //将所有作者转为json 保存到相应的字段中
        String jsonString = JSONObject.toJSONString(authorVos);
        awardPo.setPrimaryContributorsJson(jsonString);
    }

    @Override
    protected Class<AwardImportDto> getImportDtoClass() {
        return AwardImportDto.class;
    }

    @Override
    protected Object convertToDomain(AwardImportDto dto) {
        return MapstructUtils.convert(dto, AwardPo.class);
    }

    @Override
    protected void saveDomain(Object domain) {
        awardService.save((AwardPo)domain);
    }

    @Override
    protected Long getDomainId(Object domain) {
        return ((AwardPo) domain).getId();
    }

    @Override
    protected String getAllAuthors(AwardImportDto dto) {
        return dto.getPrimaryContributors();
    }

    @Override
    protected List<String> getRelationAuthors(AwardImportDto dto) {
        return AuthorMatchUtil.getMatchingAuthors(dto.getPrimaryContributors());
    }

    @Override
    protected String getTitle(AwardImportDto dto) {
        return dto.getProjectName();
    }

    @Override
    protected int getAchType() {
        return AchievementTypeEnum.AWARD.getCode();
    }

}
