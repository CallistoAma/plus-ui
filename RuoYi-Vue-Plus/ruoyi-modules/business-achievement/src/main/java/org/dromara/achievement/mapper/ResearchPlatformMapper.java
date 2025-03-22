package org.dromara.achievement.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.achievement.domain.po.ResearchPlatformPo;
import org.dromara.achievement.domain.vo.ResearchPlatformVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

/**
 * @Author : Randy Yan
 * @create 2024/11/16 15:31
 * @Description:
 */
@Mapper
public interface ResearchPlatformMapper extends BaseMapperPlus<ResearchPlatformPo, ResearchPlatformVo> {
}
