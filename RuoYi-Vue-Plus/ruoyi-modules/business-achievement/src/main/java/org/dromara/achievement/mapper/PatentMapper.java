package org.dromara.achievement.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.achievement.domain.po.PatentPo;
import org.dromara.achievement.domain.po.StandardPo;
import org.dromara.achievement.domain.vo.PatentVo;
import org.dromara.common.mybatis.annotation.DataColumn;
import org.dromara.common.mybatis.annotation.DataPermission;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author Liu Yang
 * @since 2024-08-18
 */
@Mapper
public interface PatentMapper extends BaseMapperPlus<PatentPo, PatentVo> {
    @DataPermission({
        @DataColumn(key = "dataOriginId", value = "id"),
        @DataColumn(key = "dataDeptOriginId", value = "id"),
    })
    List<PatentPo> selectList(IPage<PatentPo> page, @Param("ew") Wrapper<PatentPo> queryWrapper);
}
