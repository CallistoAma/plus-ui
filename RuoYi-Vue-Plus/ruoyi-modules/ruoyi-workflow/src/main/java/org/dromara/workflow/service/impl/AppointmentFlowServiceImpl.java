package org.dromara.workflow.service.impl;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.domain.event.ProcessCreateTaskEvent;
import org.dromara.common.core.domain.event.ProcessDeleteEvent;
import org.dromara.common.core.domain.event.ProcessEvent;
import org.dromara.common.core.enums.BusinessStatusEnum;
import org.dromara.common.core.service.WorkflowService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.workflow.common.ConditionalOnEnable;
import org.dromara.workflow.domain.AppointmentFlow;
import org.dromara.workflow.domain.bo.AppointmentFlowBo;
import org.dromara.workflow.domain.vo.AppointmentFlowVo;
import org.dromara.workflow.mapper.AppointmentFlowMapper;
import org.dromara.workflow.service.IAppointmentFlowService;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

/**
 * 请假Service业务层处理
 *
 * @author may
 * @date 2023-07-21
 */
@ConditionalOnEnable
@RequiredArgsConstructor
@Service
@Slf4j
public class AppointmentFlowServiceImpl implements IAppointmentFlowService {

    private final AppointmentFlowMapper baseMapper;
    private final WorkflowService workflowService;

    /**
     * spel条件表达：判断小于2
     *
     * @param appointmentFlowDays 待判断的变量（可不传自行返回true或false）
     * @return boolean
     */
    public boolean eval(Integer appointmentFlowDays) {
        if (appointmentFlowDays <= 2) {
            return true;
        }
        return false;
    }

    /**
     * 查询请假
     */
    @Override
    public AppointmentFlowVo queryById(Long id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询请假列表
     */
    @Override
    public TableDataInfo<AppointmentFlowVo> queryPageList(AppointmentFlowBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<AppointmentFlow> lqw = buildQueryWrapper(bo);
        Page<AppointmentFlowVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询请假列表
     */
    @Override
    public List<AppointmentFlowVo> queryList(AppointmentFlowBo bo) {
        LambdaQueryWrapper<AppointmentFlow> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<AppointmentFlow> buildQueryWrapper(AppointmentFlowBo bo) {
        LambdaQueryWrapper<AppointmentFlow> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getAppointmentFlowType()), AppointmentFlow::getAppointmentFlowType, bo.getAppointmentFlowType());
        lqw.ge(bo.getStartAppointmentFlowDays() != null, AppointmentFlow::getAppointmentFlowDays, bo.getStartAppointmentFlowDays());
        lqw.le(bo.getEndAppointmentFlowDays() != null, AppointmentFlow::getAppointmentFlowDays, bo.getEndAppointmentFlowDays());
        lqw.orderByDesc(BaseEntity::getCreateTime);
        return lqw;
    }

    /**
     * 新增请假
     */
    @Override
    public AppointmentFlowVo insertByBo(AppointmentFlowBo bo) {
        long day = DateUtil.betweenDay(bo.getStartDate(), bo.getEndDate(), true);
        // 截止日期也算一天
        bo.setAppointmentFlowDays((int) day + 1);
        AppointmentFlow add = MapstructUtils.convert(bo, AppointmentFlow.class);
        if (StringUtils.isBlank(add.getStatus())) {
            add.setStatus(BusinessStatusEnum.DRAFT.getStatus());
        }
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return MapstructUtils.convert(add, AppointmentFlowVo.class);
    }

    /**
     * 修改请假
     */
    @Override
    public AppointmentFlowVo updateByBo(AppointmentFlowBo bo) {
        AppointmentFlow update = MapstructUtils.convert(bo, AppointmentFlow.class);
        baseMapper.updateById(update);
        return MapstructUtils.convert(update, AppointmentFlowVo.class);
    }

    /**
     * 批量删除请假
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean deleteWithValidByIds(List<Long> ids) {
        workflowService.deleteInstance(ids);
        return baseMapper.deleteByIds(ids) > 0;
    }

    /**
     * 总体流程监听(例如: 草稿，撤销，退回，作废，终止，已完成，单任务完成等)
     * 正常使用只需#processEvent.flowCode=='appointmentFlow1'
     * 示例为了方便则使用startsWith匹配了全部示例key
     *
     * @param processEvent 参数
     */
    @EventListener(condition = "#processEvent.flowCode.startsWith('appointmentFlow')")
    public void processHandler(ProcessEvent processEvent) {
        log.info("当前任务执行了{}", processEvent.toString());
        AppointmentFlow AppointmentFlow = baseMapper.selectById(Long.valueOf(processEvent.getBusinessId()));
        AppointmentFlow.setStatus(processEvent.getStatus());
        // 用于例如审批附件 审批意见等 存储到业务表内 自行根据业务实现存储流程
        Map<String, Object> params = processEvent.getParams();
        if (MapUtil.isNotEmpty(params)) {
            // 历史任务扩展(通常为附件)
            String hisTaskExt = Convert.toStr(params.get("hisTaskExt"));
            // 办理人
            String handler = Convert.toStr(params.get("handler"));
            // 办理意见
            String message = Convert.toStr(params.get("message"));
        }
        if (processEvent.isSubmit()) {
            AppointmentFlow.setStatus(BusinessStatusEnum.WAITING.getStatus());
        }
        baseMapper.updateById(AppointmentFlow);
    }

    /**
     * 执行任务创建监听
     * 示例：也可通过  @EventListener(condition = "#processCreateTaskEvent.flowCode=='appointmentFlow1'")进行判断
     * 在方法中判断流程节点key
     * if ("xxx".equals(processCreateTaskEvent.getNodeCode())) {
     * //执行业务逻辑
     * }
     *
     * @param processCreateTaskEvent 参数
     */
    @EventListener(condition = "#processCreateTaskEvent.flowCode.startsWith('appointmentFlow')")
    public void processCreateTaskHandler(ProcessCreateTaskEvent processCreateTaskEvent) {
        log.info("当前任务创建了{}", processCreateTaskEvent.toString());
        AppointmentFlow AppointmentFlow = baseMapper.selectById(Long.valueOf(processCreateTaskEvent.getBusinessId()));
        AppointmentFlow.setStatus(BusinessStatusEnum.WAITING.getStatus());
        baseMapper.updateById(AppointmentFlow);
    }

    /**
     * 监听删除流程事件
     * 正常使用只需#processDeleteEvent.flowCode=='appointmentFlow1'
     * 示例为了方便则使用startsWith匹配了全部示例key
     *
     * @param processDeleteEvent 参数
     */
    @EventListener(condition = "#processDeleteEvent.flowCode.startsWith('appointmentFlow')")
    public void processDeleteHandler(ProcessDeleteEvent processDeleteEvent) {
        log.info("监听删除流程事件，当前任务执行了{}", processDeleteEvent.toString());
        AppointmentFlow AppointmentFlow = baseMapper.selectById(Long.valueOf(processDeleteEvent.getBusinessId()));
        if (ObjectUtil.isNull(AppointmentFlow)) {
            return;
        }
        baseMapper.deleteById(AppointmentFlow.getId());
    }

}
