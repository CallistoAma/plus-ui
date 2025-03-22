package org.dromara.appointment.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import org.dromara.common.mybatis.annotation.DataColumn;
import org.dromara.common.mybatis.annotation.DataPermission;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.appointment.domain.AchievementInfo;
import org.dromara.appointment.domain.vo.AchievementInfoVo;

import java.io.Serializable;
import java.util.Collection;

import java.util.List;

/**
 * 业绩成果Mapper接口
 *
 * @author
 * @date 2025-03-08
 */
public interface AchievementInfoMapper extends BaseMapperPlus<AchievementInfo, AchievementInfoVo> {

    @DataPermission({
            @DataColumn(key = "department", value = "department")
            // 这里假设数据权限关联字段是 department，你可根据实际情况修改
    })
    Page<AchievementInfoVo> customPageList(@Param("page") Page<AchievementInfo> page, @Param("ew") Wrapper<AchievementInfo> wrapper);

    @Override
    @DataPermission({
            @DataColumn(key = "department", value = "department")
    })
    List<AchievementInfo> selectList(IPage<AchievementInfo> page, @Param(Constants.WRAPPER) Wrapper<AchievementInfo> queryWrapper);

    @Override
    @DataPermission({
            @DataColumn(key = "department", value = "department")
    })
    List<AchievementInfo> selectList(@Param(Constants.WRAPPER) Wrapper<AchievementInfo> queryWrapper);

    @Override
    @DataPermission(value = {
            @DataColumn(key = "department", value = "department")
    }, joinStr = "AND")
    List<AchievementInfo> selectByIds(@Param(Constants.COLL) Collection<? extends Serializable> idList);

    @Override
    @DataPermission({
            @DataColumn(key = "department", value = "department")
    })
    int updateById(@Param(Constants.ENTITY) AchievementInfo entity);

    AchievementInfoVo selectVoById(Integer id);

    Page<AchievementInfoVo> selectVoPage(Page<AchievementInfo> page, @Param(Constants.WRAPPER) Wrapper<AchievementInfo> queryWrapper);

    List<AchievementInfoVo> selectVoList(@Param(Constants.WRAPPER) Wrapper<AchievementInfo> queryWrapper);

    boolean insertBatch(List<AchievementInfo> list);
}
