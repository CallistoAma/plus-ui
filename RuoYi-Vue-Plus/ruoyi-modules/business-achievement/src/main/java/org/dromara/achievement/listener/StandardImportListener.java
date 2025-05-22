package org.dromara.achievement.listener;

import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.importdto.StandardImportDto;
import org.dromara.achievement.domain.po.StandardPo;
import org.dromara.achievement.domain.vo.AuthorVo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.enums.ClaimStateEnum;
import org.dromara.achievement.service.IStandardService;
import org.dromara.achievement.util.AuthorMatchUtil;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.SpringUtils;

import java.util.ArrayList;
import java.util.List;

@Slf4j
public class StandardImportListener extends AbstractAchImportListener<StandardImportDto>{

    private final IStandardService standardService;
    private final Boolean isReview; // 是否需要审核

    // 构造函数注入需要的服务
    public StandardImportListener(Boolean isReview) {
        this.standardService = SpringUtils.getBean(IStandardService.class);
        this.isReview = isReview;
    }

    @Override
    protected void doExtraProcessing(Object domain, StandardImportDto dto) {
        StandardPo standardPo = (StandardPo) domain;
        if (!isReview) {
            standardPo.setClaimState(ClaimStateEnum.ADMIN.getCode());
        }
        standardPo.setDraftsmanJson(getAuthorsJson(dto.getDraftsman())); // 保存作者信息
    }

    @Override
    protected Class<StandardImportDto> getImportDtoClass() {
        return StandardImportDto.class;
    }

    @Override
    protected Object convertToDomain(StandardImportDto dto) {
        return MapstructUtils.convert(dto, StandardPo.class);
    }

    @Override
    protected void saveDomain(Object domain) {
        standardService.save((StandardPo) domain);
    }

    @Override
    protected Long getDomainId(Object domain) {
        return ((StandardPo) domain).getId();
    }

    @Override
    protected String getAllAuthors(StandardImportDto dto) {
        return dto.getDraftsman();
    }

    @Override
    protected List<String> getRelationAuthors(StandardImportDto dto) {
        return AuthorMatchUtil.getMatchingAuthors(dto.getDraftsman());
    }

    @Override
    protected String getTitle(StandardImportDto dto) {
        return dto.getName();
    }

    @Override
    protected int getAchType() {
        return AchievementTypeEnum.STANDARD.getCode();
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
