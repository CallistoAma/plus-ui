package org.dromara.achievement.listener;

import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.importdto.SoftwareCopyrightImportDto;
import org.dromara.achievement.domain.po.PatentPo;
import org.dromara.achievement.domain.vo.AuthorVo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.enums.ClaimStateEnum;
import org.dromara.achievement.enums.PatentType;
import org.dromara.achievement.service.IPatentService;
import org.dromara.achievement.util.AuthorMatchUtil;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.SpringUtils;

import java.util.ArrayList;
import java.util.List;

@Slf4j
public class SoftwareCopyrightImportListener extends AbstractAchImportListener<SoftwareCopyrightImportDto>{

    private final IPatentService patentService;
    private final Boolean isReview; // 是否需要审核

    public SoftwareCopyrightImportListener(Boolean isReview) {
        this.patentService = SpringUtils.getBean(IPatentService.class);
        this.isReview = isReview;
    }

    @Override
    protected void doExtraProcessing(Object domain, SoftwareCopyrightImportDto dto) {
        PatentPo patentPo = (PatentPo) domain;
        // 设置认领状态
        if (!isReview) {
            patentPo.setClaimState(ClaimStateEnum.ADMIN.getCode());
        }
        patentPo.setType(PatentType.SOFTWARE_COPYRIGHT.getDescription());
        patentPo.setAuthorFullNamesJson(getAuthorsJson(patentPo.getAuthorFullNames()));
    }

    @Override
    protected Class<SoftwareCopyrightImportDto> getImportDtoClass() {
        return SoftwareCopyrightImportDto.class;
    }

    @Override
    protected Object convertToDomain(SoftwareCopyrightImportDto dto) {
        return MapstructUtils.convert(dto,PatentPo.class);
    }

    @Override
    protected void saveDomain(Object domain) {
        patentService.save((PatentPo) domain);
    }

    @Override
    protected Long getDomainId(Object domain) {
        return ((PatentPo) domain).getId();
    }

    @Override
    protected String getAllAuthors(SoftwareCopyrightImportDto dto) {
        return dto.getAuthorFullNames();
    }

    @Override
    protected List<String> getRelationAuthors(SoftwareCopyrightImportDto dto) {
        return AuthorMatchUtil.getMatchingAuthors(dto.getAuthorFullNames());
    }

    @Override
    protected String getTitle(SoftwareCopyrightImportDto dto) {
        return dto.getCopyrightName();
    }

    @Override
    protected int getAchType() {
        return AchievementTypeEnum.PATENT.getCode();
    }


    private static String getAuthorsJson(String authorFullNames) {
        // 创建 AuthorVo 对象列表
        List<AuthorVo> authorVoList = new ArrayList<>();
        // 如果输入为空，返回空的 JSON 数组
        if (authorFullNames == null || authorFullNames.trim().isEmpty()) {
            AuthorVo authorVo = new AuthorVo();
            authorVoList.add(authorVo);
            return JSON.toJSONString(authorVoList); // 输入为空，返回空的 JSON 数组
        }
        // 按逗号分割全名字符串
        String[] names = authorFullNames.split("、");

        for (String name : names) {
            AuthorVo author = new AuthorVo();
            author.setName(name.trim()); // 设置名称
            author.setIdentity(new String[]{}); // identity 为空数组
            author.setAuthorCategory(new String[]{}); // authorCategory 为空数组
            author.setAddress(""); // address 为空字符串
            authorVoList.add(author);
        }
        // 转换为 JSON 字符串
        return JSON.toJSONString(authorVoList);
    }
}
