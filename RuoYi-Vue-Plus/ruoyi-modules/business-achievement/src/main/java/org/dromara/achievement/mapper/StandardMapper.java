package org.dromara.achievement.mapper;


import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.achievement.domain.po.PaperOriginDataPo;
import org.dromara.achievement.domain.po.StandardPo;
import org.dromara.common.mybatis.annotation.DataColumn;
import org.dromara.common.mybatis.annotation.DataPermission;

import java.util.List;

/**
 * @author Xing
 */
@Mapper
public interface StandardMapper extends BaseMapper<StandardPo> {
    @DataPermission({
        @DataColumn(key = "dataOriginId", value = "id"),
        @DataColumn(key = "dataDeptOriginId", value = "id"),
    })
    List<StandardPo> selectList(IPage<StandardPo> page, @Param("ew") Wrapper<StandardPo> queryWrapper);
}
