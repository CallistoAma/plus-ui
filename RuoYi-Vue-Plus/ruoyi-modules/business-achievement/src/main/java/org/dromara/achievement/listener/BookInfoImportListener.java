package org.dromara.achievement.listener;

import com.alibaba.fastjson.JSONObject;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.importdto.BookInfoImportDto;
import org.dromara.achievement.domain.po.BookInfoPo;
import org.dromara.achievement.domain.vo.AuthorVo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.enums.ClaimStateEnum;
import org.dromara.achievement.service.IBookInfoService;
import org.dromara.achievement.util.AuthorMatchUtil;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.SpringUtils;

import java.util.ArrayList;
import java.util.List;

@Slf4j
public class BookInfoImportListener extends AbstractAchImportListener<BookInfoImportDto>{

    private final IBookInfoService bookInfoService;
    private final Boolean isReview; // 是否需要审核

    public BookInfoImportListener(Boolean isReview) {
        this.bookInfoService = SpringUtils.getBean(IBookInfoService.class);
        this.isReview = isReview;
    }

    @Override
    protected void doExtraProcessing(Object domain, BookInfoImportDto dto) {
        BookInfoPo bookInfoPo = (BookInfoPo) domain;
        // 设置认领状态
        if (!isReview) {
            bookInfoPo.setClaimState(ClaimStateEnum.ADMIN.getCode());
        }
        List<String> authors = getRelationAuthors(dto);
        List<AuthorVo> authorVos = new ArrayList<>();
        for (String author : authors) {
            AuthorVo authorVo = new AuthorVo();
            authorVo.setName(author);
            authorVo.setCategory(dto.getCategory());
            authorVo.setPersonalWords(dto.getPersonalWords());
            authorVos.add(authorVo);
        }
        //将所有作者转为json 保存到相应的字段中
        String jsonString = JSONObject.toJSONString(authorVos);
        bookInfoPo.setAuthorJson(jsonString);
    }

    @Override
    protected Class<BookInfoImportDto> getImportDtoClass() {
        return BookInfoImportDto.class;
    }

    @Override
    protected Object convertToDomain(BookInfoImportDto dto) {
        return MapstructUtils.convert(dto,BookInfoPo.class);
    }

    @Override
    protected void saveDomain(Object domain) {
        bookInfoService.save((BookInfoPo) domain);
    }

    @Override
    protected Long getDomainId(Object domain) {
        return ((BookInfoPo) domain).getId();
    }

    @Override
    protected String getAllAuthors(BookInfoImportDto dto) {
        return dto.getAuthor();
    }

    @Override
    protected List<String> getRelationAuthors(BookInfoImportDto dto) {
        return AuthorMatchUtil.getMatchingAuthors(dto.getAuthor());
    }

    @Override
    protected String getTitle(BookInfoImportDto dto) {
        return dto.getBookName();
    }

    @Override
    protected int getAchType() {
        return AchievementTypeEnum.BOOK.getCode();
    }

}
