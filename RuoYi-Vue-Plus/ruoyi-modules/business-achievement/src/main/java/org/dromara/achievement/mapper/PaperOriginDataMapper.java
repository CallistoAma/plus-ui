package org.dromara.achievement.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.achievement.domain.po.PaperOriginDataPo;
import org.dromara.achievement.domain.vo.PaperOriginDataVo;
import org.dromara.common.mybatis.annotation.DataColumn;
import org.dromara.common.mybatis.annotation.DataPermission;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.util.List;


/**
 * 论文原始数据Mapper接口
 * @Author Randy Yan
 */
@Mapper
public interface PaperOriginDataMapper extends BaseMapperPlus<PaperOriginDataPo, PaperOriginDataVo> {
    @DataPermission({
        @DataColumn(key = "dataOriginId", value = "id"),
        @DataColumn(key = "dataDeptOriginId", value = "id"),
    })
    List<PaperOriginDataPo> selectList(IPage<PaperOriginDataPo> page, @Param("ew") Wrapper<PaperOriginDataPo> queryWrapper);
}
