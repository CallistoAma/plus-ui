package org.dromara.achievement.listener;

import com.alibaba.fastjson.JSONObject;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.importdto.GuidelineImportDto;
import org.dromara.achievement.domain.po.GuidelinePo;
import org.dromara.achievement.domain.vo.AuthorVo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.enums.ClaimStateEnum;
import org.dromara.achievement.service.IGuidelineService;
import org.dromara.achievement.util.AuthorMatchUtil;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.SpringUtils;

import java.util.ArrayList;
import java.util.List;

@Slf4j
public class GuidelineImportListener extends AbstractAchImportListener<GuidelineImportDto> {

    private final IGuidelineService guidelineService;
    private final Boolean isReview; // 是否需要审核

    public GuidelineImportListener(Boolean isReview) {
        this.guidelineService = SpringUtils.getBean(IGuidelineService.class);
        this.isReview = isReview;
    }
    @Override
    protected void doExtraProcessing(Object domain, GuidelineImportDto dto) {
        GuidelinePo guidelinePo = (GuidelinePo) domain;
        // 设置认领状态
        if (!isReview) {
            guidelinePo.setClaimState(ClaimStateEnum.ADMIN.getCode());
        }

        List<AuthorVo> authorVos = new ArrayList<>();
        for (String author : getRelationAuthors(dto)) {
            AuthorVo authorVo = new AuthorVo();
            authorVo.setName(author);
            authorVos.add(authorVo);
        }
        //将所有作者转为json 保存到相应的字段中
        String jsonString = JSONObject.toJSONString(authorVos);
        guidelinePo.setAuthorJson(jsonString);
    }

    @Override
    protected Class<GuidelineImportDto> getImportDtoClass() {
        return GuidelineImportDto.class;
    }

    @Override
    protected Object convertToDomain(GuidelineImportDto dto) {
        return MapstructUtils.convert(dto, GuidelinePo.class);
    }

    @Override
    protected void saveDomain(Object domain) {
        guidelineService.save((GuidelinePo) domain);
    }

    @Override
    protected Long getDomainId(Object domain) {
        return ((GuidelinePo) domain).getId();
    }

    @Override
    protected String getAllAuthors(GuidelineImportDto dto) {
        return dto.getAuthor();
    }

    @Override
    protected List<String> getRelationAuthors(GuidelineImportDto dto) {
        return AuthorMatchUtil.getMatchingAuthors(dto.getAuthor());
    }

    @Override
    protected String getTitle(GuidelineImportDto dto) {
        return dto.getName();
    }

    @Override
    protected int getAchType() {
        return AchievementTypeEnum.GUIDELINE.getCode();
    }
}
