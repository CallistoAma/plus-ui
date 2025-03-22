//package org.dromara.appointment.service;
//
//import org.dromara.appointment.domain.Position;
//import org.dromara.appointment.domain.PositionQueryParam;
//
//import java.util.List;
//
//import com.baomidou.mybatisplus.core.metadata.IPage;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//
//public interface IPositionService {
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
package org.dromara.appointment.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.appointment.domain.Position;
import org.dromara.appointment.domain.bo.PositionBo;
import org.dromara.appointment.domain.vo.PositionVo;

import java.util.Collection;
import java.util.List;

/**
 * 预约岗位Service接口
 *
 * @author YourName
 * @date 2025-02-15
 */
public interface IPositionService {

    /**
     * 查询单个
     *
     * @return
     */
    PositionVo queryById(Integer positionId);

    /**
     * 查询列表
     */
    TableDataInfo<PositionVo> queryPageList(PositionBo bo, PageQuery pageQuery);

    /**
     * 自定义分页查询
     */
    TableDataInfo<PositionVo> customPageList(PositionBo bo, PageQuery pageQuery);

    /**
     * 查询列表
     */
    List<PositionVo> queryList(PositionBo bo);

    /**
     * 根据新增业务对象插入预约岗位
     *
     * @param bo 预约岗位新增业务对象
     * @return
     */
    Boolean insertByBo(PositionBo bo);

    /**
     * 根据编辑业务对象修改预约岗位
     *
     * @param bo 预约岗位编辑业务对象
     * @return
     */
    Boolean updateByBo(PositionBo bo);

    /**
     * 校验并删除数据
     *
     * @param positionIds 主键集合
     * @param isValid     是否校验,true-删除前校验,false-不校验
     * @return
     */
    Boolean deleteWithValidByIds(Collection<Integer> positionIds, Boolean isValid);

    /**
     * 批量保存
     */
    Boolean saveBatch(List<Position> list);
}
