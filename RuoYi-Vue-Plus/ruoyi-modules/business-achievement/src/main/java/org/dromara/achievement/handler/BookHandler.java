package org.dromara.achievement.handler;

import lombok.RequiredArgsConstructor;
import org.dromara.achievement.domain.po.BookInfoPo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.enums.ClaimStateEnum;
import org.dromara.achievement.mapper.BookInfoMapper;
import org.springframework.stereotype.Component;

/**
 * @Author : Randy Yan
 * @create 2025/4/20 14:34
 * @Description:
 */
@Component
@RequiredArgsConstructor
public class BookHandler implements OriginDataHandler<BookInfoPo> {

    private final BookInfoMapper mapper;


    @Override
    public Class<BookInfoPo> supportType() {
        return BookInfoPo.class;
    }

    @Override
    public BookInfoPo getById(Long id) {
        return mapper.selectById(id);
    }

    @Override
    public void updateClaimState(BookInfoPo data, String status) {
        data.setClaimState(ClaimStateEnum.getCodeByDescription(status));
        mapper.updateById(data);
    }

    @Override
    public String extractTitle(BookInfoPo data) {
        return data.getBookName();
    }

    @Override
    public Integer getAchTypeCode() {
        return AchievementTypeEnum.BOOK.getCode();
    }
}


