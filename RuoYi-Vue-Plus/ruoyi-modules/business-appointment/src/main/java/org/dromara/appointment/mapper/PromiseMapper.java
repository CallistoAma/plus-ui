package org.dromara.appointment.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import org.dromara.common.mybatis.annotation.DataColumn;
import org.dromara.common.mybatis.annotation.DataPermission;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.appointment.domain.Promise;
import org.dromara.appointment.domain.vo.PromiseVo;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;

/**
 * 申请承诺Mapper接口
 *
 * @author
 * @date 2025-03-08
 */
public interface PromiseMapper extends BaseMapperPlus<Promise, PromiseVo> {

    @DataPermission({
            @DataColumn(key = "department", value = "department")
            // 这里假设数据权限关联字段是 department，你可根据实际情况修改
    })
    Page<PromiseVo> customPageList(@Param("page") Page<Promise> page, @Param("ew") Wrapper<Promise> wrapper);

    @Override
    @DataPermission({
            @DataColumn(key = "department", value = "department")
    })
    List<Promise> selectList(IPage<Promise> page, @Param(Constants.WRAPPER) Wrapper<Promise> queryWrapper);

    @Override
    @DataPermission({
            @DataColumn(key = "department", value = "department")
    })
    List<Promise> selectList(@Param(Constants.WRAPPER) Wrapper<Promise> queryWrapper);

    @Override
    @DataPermission(value = {
            @DataColumn(key = "department", value = "department")
    }, joinStr = "AND")
    List<Promise> selectByIds(@Param(Constants.COLL) Collection<? extends Serializable> idList);

    @Override
    @DataPermission({
            @DataColumn(key = "department", value = "department")
    })
    int updateById(@Param(Constants.ENTITY) Promise entity);

    PromiseVo selectVoById(Integer id);

    Page<PromiseVo> selectVoPage(Page<Promise> page, @Param(Constants.WRAPPER) Wrapper<Promise> queryWrapper);

    List<PromiseVo> selectVoList(@Param(Constants.WRAPPER) Wrapper<Promise> queryWrapper);

    boolean insertBatch(List<Promise> list);
}
