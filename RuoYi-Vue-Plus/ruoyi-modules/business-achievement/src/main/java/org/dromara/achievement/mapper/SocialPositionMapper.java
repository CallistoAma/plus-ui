package org.dromara.achievement.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.achievement.domain.po.SocialPositionPo;
import org.dromara.achievement.domain.vo.SocialPositionVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

/**
 * @Author : Randy Yan
 * @create 2024/11/16 14:55
 * @Description:
 */
@Mapper
public interface SocialPositionMapper extends BaseMapperPlus<SocialPositionPo, SocialPositionVo> {}

