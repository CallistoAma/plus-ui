package org.dromara.achievement.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.achievement.domain.po.SocialPositionPo;
import org.dromara.achievement.domain.vo.SocialPositionVo;
import org.dromara.common.mybatis.annotation.DataColumn;
import org.dromara.common.mybatis.annotation.DataPermission;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.util.List;

/**
 * @Author : Randy Yan
 * @create 2024/11/16 14:55
 * @Description:
 */
@Mapper
public interface SocialPositionMapper extends BaseMapperPlus<SocialPositionPo, SocialPositionVo> {
    @DataPermission({
        @DataColumn(key = "dataOriginId", value = "id"),
        @DataColumn(key = "dataDeptOriginId", value = "id"),
    })
    List<SocialPositionPo> selectList(IPage<SocialPositionPo> page, @Param("ew") Wrapper<SocialPositionPo> queryWrapper);
}

