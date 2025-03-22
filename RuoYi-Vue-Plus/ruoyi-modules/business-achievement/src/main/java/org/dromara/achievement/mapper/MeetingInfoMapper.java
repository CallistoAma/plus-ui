package org.dromara.achievement.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.achievement.domain.po.MeetingInfoPo;
import org.dromara.achievement.domain.vo.MeetingInfoVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

@Mapper
public interface MeetingInfoMapper extends BaseMapperPlus<MeetingInfoPo, MeetingInfoVo> {
}
