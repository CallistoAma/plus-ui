package org.dromara.achievement.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.achievement.domain.po.AwardPo;
import org.dromara.achievement.domain.po.GuidelinePo;
import org.dromara.common.mybatis.annotation.DataColumn;
import org.dromara.common.mybatis.annotation.DataPermission;

import java.util.List;

/**
 * @author Xing
 */
@Mapper
public interface AwardMapper extends BaseMapper<AwardPo> {
    @DataPermission({
        @DataColumn(key = "dataOriginId", value = "id"),
        @DataColumn(key = "dataDeptOriginId", value = "id"),
    })
    List<AwardPo> selectList(IPage<AwardPo> page, @Param("ew") Wrapper<AwardPo> queryWrapper);
}
