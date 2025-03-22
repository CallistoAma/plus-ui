package org.dromara.achievement.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.dto.AchUserQueryDto;
import org.dromara.achievement.domain.vo.*;
import org.dromara.achievement.enums.ClaimStateEnum;
import org.dromara.achievement.mapper.AchUserAllMapper;
import org.dromara.achievement.service.IAchUserAllService;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class ActUserAllServiceImpl implements IAchUserAllService{
    private final AchUserAllMapper achUserAllMapper;

    @Override
    public IPage<StandardVo> queryStandardListByUser(AchUserQueryDto achUserQueryDto, PageQuery pageQuery) {
        return achUserAllMapper.queryStandardListByUserId(pageQuery.build(),achUserQueryDto.getUserId());
    }
    @Override
    public IPage<PatentVo> queryPatentListByUser(AchUserQueryDto achUserQueryDto, PageQuery pageQuery) {
        return achUserAllMapper.queryPatentListByUserId(pageQuery.build(),achUserQueryDto.getUserId());
    }

    @Override
    public IPage<GuidelineVo> queryGuidelineListByUser(AchUserQueryDto achUserQueryDto, PageQuery pageQuery) {
        return achUserAllMapper.queryGuidelineListByUserId(pageQuery.build(),achUserQueryDto.getUserId());
    }

    @Override
    public IPage<PaperOriginDataVo> queryPaperListByUser(AchUserQueryDto achUserQueryDto, PageQuery pageQuery) {
        return achUserAllMapper.queryPaperListByUserId(pageQuery.build(),achUserQueryDto.getUserId());
    }

    @Override
    public IPage<AwardVo> queryAwardListByUser(AchUserQueryDto achUserQueryDto, PageQuery pageQuery) {
        return achUserAllMapper.queryAwardListByUserId(pageQuery.build(),achUserQueryDto.getUserId());
    }

    @Override
    public IPage<BookInfoVo> queryBookListByUser(AchUserQueryDto achUserQueryDto, PageQuery pageQuery) {
        return achUserAllMapper.queryBookListByUserId(pageQuery.build(),achUserQueryDto.getUserId());
    }

    /**
     * 获取个人的成果统计数
     * @param userId
     * @return
     */
    public Map<String, Integer> getAchCountMapByuserId(Long userId){
        // 成果类型字典集合
        List<Map<String, String>> sysAchTypeDict = achUserAllMapper.getSysAchTypeDict();
        Map<String, Integer> collect = sysAchTypeDict.stream()
            .map(stringStringMap -> stringStringMap.get("dict_value"))
            .collect(Collectors.toMap(s -> s, s -> achUserAllMapper.getAchCountMapByuserId(s, ClaimStateEnum.getCodeByDescription("finish") ,userId)));

        // System.out.println(collect);
        return collect;
    }

}
