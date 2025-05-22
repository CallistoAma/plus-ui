package org.dromara.achievement.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import org.dromara.achievement.domain.dto.AchUserQueryDto;
import org.dromara.achievement.domain.vo.*;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Map;

public interface IAchUserAllService  {

    IPage<StandardVo> queryStandardListByUser(AchUserQueryDto achUserQueryDto, PageQuery pageQuery);
    IPage<PatentVo> queryPatentListByUser(AchUserQueryDto achUserQueryDto, PageQuery pageQuery);
    IPage<GuidelineVo> queryGuidelineListByUser(AchUserQueryDto achUserQueryDto, PageQuery pageQuery);
    IPage<PaperHandleDataVo> queryPaperListByUser(AchUserQueryDto achUserQueryDto, PageQuery pageQuery);
    IPage<AwardVo> queryAwardListByUser(AchUserQueryDto achUserQueryDto, PageQuery pageQuery);
    IPage<BookInfoVo> queryBookListByUser(AchUserQueryDto achUserQueryDto, PageQuery pageQuery);
    Map<String, Integer> getAchCountMapByuserId(Long userid);

}
