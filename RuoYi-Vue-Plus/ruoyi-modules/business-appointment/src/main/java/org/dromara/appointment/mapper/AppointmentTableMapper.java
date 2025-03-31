package org.dromara.appointment.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import org.dromara.common.mybatis.annotation.DataColumn;
import org.dromara.common.mybatis.annotation.DataPermission;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.appointment.domain.AppointmentTable;
import org.dromara.appointment.domain.vo.AppointmentTableVo;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;

/**
 * 聘任表 Mapper 接口
 *
 * @author
 * @date 2025-03-24
 */
public interface AppointmentTableMapper extends BaseMapperPlus<AppointmentTable, AppointmentTableVo> {
    @DataPermission({
        @DataColumn(key = "department", value = "department")
        // 这里假设数据权限关联字段是 department，你可根据实际情况修改
    })
    Page<AppointmentTableVo> customPageList(@Param("page") Page<AppointmentTable> page, @Param("ew") Wrapper<AppointmentTable> wrapper);

    @Override
    @DataPermission({
        @DataColumn(key = "department", value = "department")
    })
    List<AppointmentTable> selectList(IPage<AppointmentTable> page, @Param(Constants.WRAPPER) Wrapper<AppointmentTable> queryWrapper);

    @Override
    @DataPermission({
        @DataColumn(key = "department", value = "department")
    })
    List<AppointmentTable> selectList(@Param(Constants.WRAPPER) Wrapper<AppointmentTable> queryWrapper);

    @Override
    @DataPermission(value = {
        @DataColumn(key = "department", value = "department")
    }, joinStr = "AND")
    List<AppointmentTable> selectByIds(@Param(Constants.COLL) Collection<? extends Serializable> idList);

    @Override
    @DataPermission({
        @DataColumn(key = "department", value = "department")
    })
    int updateById(@Param(Constants.ENTITY) AppointmentTable entity);

    AppointmentTableVo selectVoById(Integer appointmentId);

    Page<AppointmentTableVo> selectVoPage(Page<AppointmentTable> page, @Param(Constants.WRAPPER) Wrapper<AppointmentTable> queryWrapper);

    List<AppointmentTableVo> selectVoList(@Param(Constants.WRAPPER) Wrapper<AppointmentTable> queryWrapper);

    boolean insertBatch(List<AppointmentTable> list);
}
