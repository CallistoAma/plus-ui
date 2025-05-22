package org.dromara.workflow.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.workflow.domain.bo.StaffProfileFlowBo;
import org.dromara.workflow.domain.vo.StaffProfileFlowVo;

import java.util.List;

/**
 * 请假Service接口
 *
 * @author may
 * @date 2023-07-21
 */
public interface IStaffProfileFlowService {

    /**
     * 根据taskId查询流程
     */
    StaffProfileFlowVo queryById(Long id);

    /**
     * 根据userId查询流程
     */
    StaffProfileFlowVo queryByUserId(Long id);

    /**
     * 查询请假列表
     */
    TableDataInfo<StaffProfileFlowVo> queryPageList(StaffProfileFlowBo bo, PageQuery pageQuery);

    /**
     * 批量查询流程列表
     */
    TableDataInfo<StaffProfileFlowVo> queryByIds(List<Long> ids);

    /**
     * 查询请假列表
     */
    List<StaffProfileFlowVo> queryList(StaffProfileFlowBo bo);

    /**
     * 新增请假
     */
    StaffProfileFlowVo insertByBo(StaffProfileFlowBo bo);

    /**
     * 修改请假
     */
    StaffProfileFlowVo updateByBo(StaffProfileFlowBo bo);

    /**
     * 根据BusinessId获得TaskId
     */
    String getTaskIdByBusinessId(String businessId);

    /**
     * 校验并批量删除请假信息
     */
    Boolean deleteWithValidByIds(List<Long> ids);
}
