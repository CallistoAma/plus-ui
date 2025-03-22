package org.dromara.achievement.mapper;

import org.dromara.achievement.domain.po.PrRegistrationPo;
import org.dromara.achievement.domain.vo.PrRegistrationVo;
import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface PrRegistrationMapper extends BaseMapperPlus<PrRegistrationPo,PrRegistrationVo> {

}
