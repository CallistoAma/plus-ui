package org.dromara.achievement.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.achievement.domain.po.PaperHandleDataPo;
import org.dromara.achievement.domain.vo.PaperHandleDataVo;
import org.dromara.common.mybatis.annotation.DataColumn;
import org.dromara.common.mybatis.annotation.DataPermission;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.util.List;


@Mapper
public interface PaperHandleDataMapper extends BaseMapperPlus<PaperHandleDataPo, PaperHandleDataVo> {
    @DataPermission({
        @DataColumn(key = "dataOriginId", value = "paper_id"),
        @DataColumn(key = "dataDeptOriginId", value = "paper_id"),
    })
    List<PaperHandleDataPo> selectList(IPage<PaperHandleDataPo> page, @Param("ew") Wrapper<PaperHandleDataPo> queryWrapper);
}
