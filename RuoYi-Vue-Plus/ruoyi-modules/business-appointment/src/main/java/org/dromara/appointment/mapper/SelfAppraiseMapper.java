package org.dromara.appointment.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import org.dromara.common.mybatis.annotation.DataColumn;
import org.dromara.common.mybatis.annotation.DataPermission;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.appointment.domain.SelfAppraise;
import org.dromara.appointment.domain.vo.SelfAppraiseVo;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;

/**
 * 自我评估Mapper接口
 *
 * @author
 * @date 2025-03-08
 */
public interface SelfAppraiseMapper extends BaseMapperPlus<SelfAppraise, SelfAppraiseVo> {

    @DataPermission({
            @DataColumn(key = "department", value = "department")
            // 这里假设数据权限关联字段是 department，你可根据实际情况修改
    })
    Page<SelfAppraiseVo> customPageList(@Param("page") Page<SelfAppraise> page, @Param("ew") Wrapper<SelfAppraise> wrapper);

    @Override
    @DataPermission({
            @DataColumn(key = "department", value = "department")
    })
    List<SelfAppraise> selectList(IPage<SelfAppraise> page, @Param(Constants.WRAPPER) Wrapper<SelfAppraise> queryWrapper);

    @Override
    @DataPermission({
            @DataColumn(key = "department", value = "department")
    })
    List<SelfAppraise> selectList(@Param(Constants.WRAPPER) Wrapper<SelfAppraise> queryWrapper);

    @Override
    @DataPermission(value = {
            @DataColumn(key = "department", value = "department")
    }, joinStr = "AND")
    List<SelfAppraise> selectByIds(@Param(Constants.COLL) Collection<? extends Serializable> idList);

    @Override
    @DataPermission({
            @DataColumn(key = "department", value = "department")
    })
    int updateById(@Param(Constants.ENTITY) SelfAppraise entity);

    SelfAppraiseVo selectVoById(Integer id);

    Page<SelfAppraiseVo> selectVoPage(Page<SelfAppraise> page, @Param(Constants.WRAPPER) Wrapper<SelfAppraise> queryWrapper);

    List<SelfAppraiseVo> selectVoList(@Param(Constants.WRAPPER) Wrapper<SelfAppraise> queryWrapper);

    boolean insertBatch(List<SelfAppraise> list);
}
