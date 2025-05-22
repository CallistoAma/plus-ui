package org.dromara.achievement.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.achievement.domain.po.ResearchPlatformPo;
import org.dromara.achievement.domain.vo.ResearchPlatformVo;
import org.dromara.common.mybatis.annotation.DataColumn;
import org.dromara.common.mybatis.annotation.DataPermission;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.util.List;

/**
 * @Author : Randy Yan
 * @create 2024/11/16 15:31
 * @Description:
 */
@Mapper
public interface ResearchPlatformMapper extends BaseMapperPlus<ResearchPlatformPo, ResearchPlatformVo> {
    @DataPermission({
        @DataColumn(key = "dataOriginId", value = "id"),
        @DataColumn(key = "dataDeptOriginId", value = "id"),
    })
    List<ResearchPlatformPo> selectList(IPage<ResearchPlatformPo> page, @Param("ew") Wrapper<ResearchPlatformPo> queryWrapper);
}
