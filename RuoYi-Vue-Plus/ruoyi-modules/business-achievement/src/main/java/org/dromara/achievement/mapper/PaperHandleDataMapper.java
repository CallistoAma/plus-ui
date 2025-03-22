package org.dromara.achievement.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.achievement.domain.po.PaperHandleDataPo;
import org.dromara.achievement.domain.vo.PaperHandleDataVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;


@Mapper
public interface PaperHandleDataMapper extends BaseMapperPlus<PaperHandleDataPo, PaperHandleDataVo> {
}
