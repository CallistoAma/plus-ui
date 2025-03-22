package org.dromara.appointment.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import org.dromara.common.mybatis.annotation.DataColumn;
import org.dromara.common.mybatis.annotation.DataPermission;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.appointment.domain.TeachInfo;
import org.dromara.appointment.domain.vo.TeachInfoVo;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;

/**
 * 教学信息 Mapper 接口
 *
 * @author
 * @date 2025-03-08
 */
public interface TeachInfoMapper extends BaseMapperPlus<TeachInfo, TeachInfoVo> {

    @DataPermission({
            @DataColumn(key = "department", value = "department")
            // 这里假设数据权限关联字段是 department，你可根据实际情况修改
    })
    Page<TeachInfoVo> customPageList(@Param("page") Page<TeachInfo> page, @Param("ew") Wrapper<TeachInfo> wrapper);

    @Override
    @DataPermission({
            @DataColumn(key = "department", value = "department")
    })
    List<TeachInfo> selectList(IPage<TeachInfo> page, @Param(Constants.WRAPPER) Wrapper<TeachInfo> queryWrapper);

    @Override
    @DataPermission({
            @DataColumn(key = "department", value = "department")
    })
    List<TeachInfo> selectList(@Param(Constants.WRAPPER) Wrapper<TeachInfo> queryWrapper);

    @Override
    @DataPermission(value = {
            @DataColumn(key = "department", value = "department")
    }, joinStr = "AND")
    List<TeachInfo> selectByIds(@Param(Constants.COLL) Collection<? extends Serializable> idList);

    @Override
    @DataPermission({
            @DataColumn(key = "department", value = "department")
    })
    int updateById(@Param(Constants.ENTITY) TeachInfo entity);

    TeachInfoVo selectVoById(Integer id);

    Page<TeachInfoVo> selectVoPage(Page<TeachInfo> page, @Param(Constants.WRAPPER) Wrapper<TeachInfo> queryWrapper);

    List<TeachInfoVo> selectVoList(@Param(Constants.WRAPPER) Wrapper<TeachInfo> queryWrapper);

    boolean insertBatch(List<TeachInfo> list);
}
