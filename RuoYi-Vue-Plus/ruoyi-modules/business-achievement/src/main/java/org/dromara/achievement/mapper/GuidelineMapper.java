package org.dromara.achievement.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.achievement.domain.po.GuidelinePo;
import org.dromara.achievement.domain.po.PatentPo;
import org.dromara.common.mybatis.annotation.DataColumn;
import org.dromara.common.mybatis.annotation.DataPermission;

import java.util.List;

/**
 * @author Xing
 */
@Mapper
public interface GuidelineMapper extends BaseMapper<GuidelinePo> {
     @DataPermission({
        @DataColumn(key = "dataOriginId", value = "id"),
        @DataColumn(key = "dataDeptOriginId", value = "id"),
    })
     List<GuidelinePo> selectList(IPage<GuidelinePo> page, @Param("ew") Wrapper<GuidelinePo> queryWrapper);
}
