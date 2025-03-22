package org.dromara.achievement.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.dto.AchClaimDto;
import org.dromara.achievement.domain.po.AchClaimPo;
import org.dromara.achievement.domain.vo.AchClaimVo;
import org.dromara.achievement.mapper.AchClaimMapper;
import org.dromara.achievement.service.IAchClaimService;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class AchClaimServiceImpl extends ServiceImpl<AchClaimMapper, AchClaimPo> implements IAchClaimService {

    private final AchClaimMapper paperClaimDataMapper;

    @Override
    public TableDataInfo<AchClaimVo> queryPageList(AchClaimDto paperClaimDataDto , PageQuery pageQuery) {
        LambdaQueryWrapper<AchClaimPo> lqw = buildQueryWrapper(paperClaimDataDto);
        Page<AchClaimVo> result = paperClaimDataMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    private LambdaQueryWrapper<AchClaimPo> buildQueryWrapper(AchClaimDto dto) {
        LambdaQueryWrapper<AchClaimPo> lqw = new LambdaQueryWrapper<>();
        lqw.eq(StringUtils.isNotEmpty(dto.getClaimState()), AchClaimPo::getStatus, dto.getClaimState())
            .eq(dto.getClaimType() != null, AchClaimPo::getClaimType, dto.getClaimType())
            .eq(dto.getAchType()!=null, AchClaimPo::getAchType, dto.getAchType())
            .like(StringUtils.isNotEmpty(dto.getAchTitle()), AchClaimPo::getAchTitle, dto.getAchTitle())
            .orderByDesc(AchClaimPo::getSubmittedAt);
        return lqw;
    }
}
