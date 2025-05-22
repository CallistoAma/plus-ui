package org.dromara.achievement.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import org.dromara.achievement.domain.po.PrRegistrationPo;
import org.dromara.achievement.domain.vo.PrRegistrationVo;
import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.annotation.DataColumn;
import org.dromara.common.mybatis.annotation.DataPermission;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PrRegistrationMapper extends BaseMapperPlus<PrRegistrationPo,PrRegistrationVo> {
    @DataPermission({
        @DataColumn(key = "dataOriginId", value = "id"),
        @DataColumn(key = "dataDeptOriginId", value = "id"),
    })
    List<PrRegistrationPo> selectList(IPage<PrRegistrationPo> page, @Param("ew") Wrapper<PrRegistrationPo> queryWrapper);
}
