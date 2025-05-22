package org.dromara.workflow.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.workflow.domain.bo.AppointmentFlowBo;
import org.dromara.workflow.domain.vo.AppointmentFlowVo;

import java.util.List;

/**
 * 请假Service接口
 *
 * @author may
 * @date 2023-07-21
 */
public interface IAppointmentFlowService {

    /**
     * 查询请假
     */
    AppointmentFlowVo queryById(Long id);

    /**
     * 查询请假列表
     */
    TableDataInfo<AppointmentFlowVo> queryPageList(AppointmentFlowBo bo, PageQuery pageQuery);

    /**
     * 查询请假列表
     */
    List<AppointmentFlowVo> queryList(AppointmentFlowBo bo);

    /**
     * 新增请假
     */
    AppointmentFlowVo insertByBo(AppointmentFlowBo bo);

    /**
     * 修改请假
     */
    AppointmentFlowVo updateByBo(AppointmentFlowBo bo);

    /**
     * 校验并批量删除请假信息
     */
    Boolean deleteWithValidByIds(List<Long> ids);
}
