//package org.dromara.appointment.mapper;
//import org.apache.ibatis.annotations.Mapper;
//import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
//import org.dromara.appointment.domain.PositionQueryParam;
//import org.dromara.appointment.domain.Position;
//import java.util.List;
//import com.baomidou.mybatisplus.core.metadata.IPage;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//
//@Mapper
//public interface PositionMapper {
//    /**
//     * 分页查询岗位信息列表
//     * @param page 分页对象
//     * @param param 查询参数
//     * @return 分页后的岗位信息列表
//     */
//    IPage<Position> selectPositionList(Page<Position> page, PositionQueryParam param);
//
//    /**
//     * 根据职位 ID 查询岗位信息
//     * @param positionId 职位 ID
//     * @return 岗位信息
//     */
//    Position selectPositionById(Integer positionId);
//
//    /**
//     * 添加岗位信息
//     * @param position 岗位信息实体
//     * @return 影响的行数
//     */
//    int insertPosition(Position position);
//
//    /**
//     * 修改岗位信息
//     * @param position 岗位信息实体
//     * @return 影响的行数
//     */
//    int updatePosition(Position position);
//
//    /**
//     * 根据职位 ID 删除岗位信息
//     * @param positionId 职位 ID
//     * @return 影响的行数
//     */
//    int deletePositionById(Integer positionId);
//}
package org.dromara.appointment.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import org.dromara.common.mybatis.annotation.DataColumn;
import org.dromara.common.mybatis.annotation.DataPermission;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.appointment.domain.Position;
import org.dromara.appointment.domain.vo.PositionVo;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;

/**
 * 预岗位Mapper接口
 *
 * @author
 * @date 2025-02-15
 */
public interface PositionMapper extends BaseMapperPlus<Position, PositionVo> {

    @DataPermission({
            @DataColumn(key = "deptName", value = "dept_id"),
    })
    Page<PositionVo> customPageList(@Param("page") Page<Position> page, @Param("ew") Wrapper<Position> wrapper);

    @Override
    @DataPermission({
            @DataColumn(key = "deptName", value = "dept_id"),
    })
    List<Position> selectList(IPage<Position> page, @Param(Constants.WRAPPER) Wrapper<Position> queryWrapper);

    @Override
    @DataPermission({
            @DataColumn(key = "deptName", value = "dept_id"),
    })
    List<Position> selectList(@Param(Constants.WRAPPER) Wrapper<Position> queryWrapper);

    @Override
    @DataPermission(value = {
            @DataColumn(key = "deptName", value = "dept_id"),
    }, joinStr = "AND")
    List<Position> selectByIds(@Param(Constants.COLL) Collection<? extends Serializable> idList);

    @Override
    @DataPermission({
            @DataColumn(key = "deptName", value = "dept_id"),
    })
    int updateById(@Param(Constants.ENTITY) Position entity);

}
