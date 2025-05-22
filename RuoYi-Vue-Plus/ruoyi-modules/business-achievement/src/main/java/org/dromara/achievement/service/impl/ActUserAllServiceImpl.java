package org.dromara.achievement.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.dto.AchUserQueryDto;
import org.dromara.achievement.domain.vo.*;
import org.dromara.achievement.mapper.AchUserMapper;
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
    private final AchUserMapper achUserMapper;

    @Override
    public IPage<StandardVo> queryStandardListByUser(AchUserQueryDto achUserQueryDto, PageQuery pageQuery) {
        return achUserMapper.queryStandardListByUserId(pageQuery.build(), achUserQueryDto.getUserId());
    }

    @Override
    public IPage<PatentVo> queryPatentListByUser(AchUserQueryDto achUserQueryDto, PageQuery pageQuery) {
        return achUserMapper.queryPatentListByUserId(pageQuery.build(), achUserQueryDto.getUserId());
    }

    @Override
    public IPage<GuidelineVo> queryGuidelineListByUser(AchUserQueryDto achUserQueryDto, PageQuery pageQuery) {
        return achUserMapper.queryGuidelineListByUserId(pageQuery.build(), achUserQueryDto.getUserId());
    }

    @Override
    public IPage<PaperHandleDataVo> queryPaperListByUser(AchUserQueryDto achUserQueryDto, PageQuery pageQuery) {
        return achUserMapper.queryPaperListByUserId(pageQuery.build(), achUserQueryDto.getUserId());
    }

    @Override
    public IPage<AwardVo> queryAwardListByUser(AchUserQueryDto achUserQueryDto, PageQuery pageQuery) {
        return achUserMapper.queryAwardListByUserId(pageQuery.build(), achUserQueryDto.getUserId());
    }

    @Override
    public IPage<BookInfoVo> queryBookListByUser(AchUserQueryDto achUserQueryDto, PageQuery pageQuery) {
        return achUserMapper.queryBookListByUserId(pageQuery.build(), achUserQueryDto.getUserId());
    }

    /**
     * 获取个人的成果统计数
     * @param userId
     * @return
     */
    public Map<String, Integer> getAchCountMapByuserId(Long userId) {
        // 成果类型字典集合
        List<Map<String, String>> sysAchTypeDict = achUserMapper.getSysAchTypeDict();
        return sysAchTypeDict.stream()
            .map(stringStringMap -> stringStringMap.get("dict_value"))
            .collect(Collectors.toMap(s -> s, s -> achUserMapper.getAchCountMapByUserId(s, userId)));
    }

}
