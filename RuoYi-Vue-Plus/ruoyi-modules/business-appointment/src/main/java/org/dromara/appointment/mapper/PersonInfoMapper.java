package org.dromara.appointment.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import org.dromara.common.mybatis.annotation.DataColumn;
import org.dromara.common.mybatis.annotation.DataPermission;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.appointment.domain.PersonInfo;
import org.dromara.appointment.domain.vo.PersonInfoVo;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;

/**
 * 人员信息Mapper接口
 *
 * @author
 * @date 2025-03-06
 */
public interface PersonInfoMapper extends BaseMapperPlus<PersonInfo, PersonInfoVo> {

    @DataPermission({
            @DataColumn(key = "department", value = "department")
    })
    Page<PersonInfoVo> customPageList(@Param("page") Page<PersonInfo> page, @Param("ew") Wrapper<PersonInfo> wrapper);

    @Override
    @DataPermission({
            @DataColumn(key = "department", value = "department")
    })
    List<PersonInfo> selectList(IPage<PersonInfo> page, @Param(Constants.WRAPPER) Wrapper<PersonInfo> queryWrapper);

    @Override
    @DataPermission({
            @DataColumn(key = "department", value = "department")
    })
    List<PersonInfo> selectList(@Param(Constants.WRAPPER) Wrapper<PersonInfo> queryWrapper);

    @Override
    @DataPermission(value = {
            @DataColumn(key = "department", value = "department")
    }, joinStr = "AND")
    List<PersonInfo> selectByIds(@Param(Constants.COLL) Collection<? extends Serializable> idList);

    @Override
    @DataPermission({
            @DataColumn(key = "department", value = "department")
    })
    int updateById(@Param(Constants.ENTITY) PersonInfo entity);

    PersonInfoVo selectVoById(Integer id);

    Page<PersonInfoVo> selectVoPage(Page<PersonInfo> page, @Param(Constants.WRAPPER) Wrapper<PersonInfo> queryWrapper);

    List<PersonInfoVo> selectVoList(@Param(Constants.WRAPPER) Wrapper<PersonInfo> queryWrapper);

    boolean insertBatch(List<PersonInfo> list);
}
