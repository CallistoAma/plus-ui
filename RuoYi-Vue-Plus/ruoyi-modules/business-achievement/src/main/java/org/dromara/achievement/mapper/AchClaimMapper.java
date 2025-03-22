package org.dromara.achievement.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.achievement.domain.po.AchClaimPo;
import org.dromara.achievement.domain.vo.AchClaimVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;


@Mapper
public interface AchClaimMapper extends BaseMapperPlus<AchClaimPo, AchClaimVo> {
}
