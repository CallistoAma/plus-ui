package org.dromara.workflow.service.impl;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.domain.event.ProcessCreateTaskEvent;
import org.dromara.common.core.domain.event.ProcessDeleteEvent;
import org.dromara.common.core.domain.event.ProcessEvent;
import org.dromara.common.core.enums.BusinessStatusEnum;
import org.dromara.common.core.service.WorkflowService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.workflow.common.ConditionalOnEnable;
import org.dromara.workflow.domain.AnnualAssessFlow;
import org.dromara.workflow.domain.TenureAssessFlow;
import org.dromara.workflow.domain.bo.AnnualAssessFlowBo;
import org.dromara.workflow.domain.vo.AnnualAssessFlowVo;
import org.dromara.workflow.domain.vo.TenureAssessFlowVo;
import org.dromara.workflow.mapper.AnnualAssessFlowMapper;
import org.dromara.workflow.mapper.TenureAssessFlowMapper;
import org.dromara.workflow.service.IAnnualAssessFlowService;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@ConditionalOnEnable
@RequiredArgsConstructor
@Service
@Slf4j
public class AnnualAssessFlowServiceImpl implements IAnnualAssessFlowService {
    private final AnnualAssessFlowMapper baseMapper;
    private final WorkflowService workflowService;

    @Override
    public AnnualAssessFlowVo queryById(Long id) {
        return baseMapper.selectVoById(id);
    }

    @Override
    public AnnualAssessFlowVo queryByDetailId(Long detailId) {
        return baseMapper.selectVoByDetailId(detailId);
    }

    @Override
    public AnnualAssessFlowVo insertByBo(AnnualAssessFlowBo bo) {
        AnnualAssessFlow add = MapstructUtils.convert(bo, AnnualAssessFlow.class);
        if (StringUtils.isBlank(add.getStatus())) {
            add.setStatus(BusinessStatusEnum.DRAFT.getStatus());
        }
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return MapstructUtils.convert(add, AnnualAssessFlowVo.class);

    }

    @Override
    public AnnualAssessFlowVo updateByBo(AnnualAssessFlowBo bo) {
        AnnualAssessFlow update = MapstructUtils.convert(bo, AnnualAssessFlow.class);
        baseMapper.updateById(update);
        return MapstructUtils.convert(update, AnnualAssessFlowVo.class);

    }

    @Override
    public Boolean deleteWithValidByIds(List<Long> ids) {
        workflowService.deleteInstance(ids);
        return baseMapper.deleteByIds(ids) > 0;
    }

    @Override
    public String getTaskIdByBusinessId(String businessId) {
        return baseMapper.getTaskIdByBusinessId(businessId);
    }

    /**
     * 总体流程监听(例如: 草稿，撤销，退回，作废，终止，已完成，单任务完成等)
     * 正常使用只需#processEvent.flowCode=='appointmentFlow1'
     * 示例为了方便则使用startsWith匹配了全部示例key
     *
     * @param processEvent 参数
     */
    @EventListener(condition = "#processEvent.flowCode.startsWith('annualAssessFlow')")
    public void processHandler(ProcessEvent processEvent) {
        log.info("当前任务执行了{}", processEvent.toString());
        AnnualAssessFlow AnnualAssessFlow = baseMapper.selectById(Long.valueOf(processEvent.getBusinessId()));
        AnnualAssessFlow.setStatus(processEvent.getStatus());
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
            AnnualAssessFlow.setStatus(BusinessStatusEnum.WAITING.getStatus());
        }
        baseMapper.updateById(AnnualAssessFlow);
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
    @EventListener(condition = "#processCreateTaskEvent.flowCode.startsWith('annualAssessFlow')")
    public void processCreateTaskHandler(ProcessCreateTaskEvent processCreateTaskEvent) {
        log.info("当前任务创建了{}", processCreateTaskEvent.toString());
        AnnualAssessFlow AnnualAssessFlow = baseMapper.selectById(Long.valueOf(processCreateTaskEvent.getBusinessId()));
        AnnualAssessFlow.setStatus(BusinessStatusEnum.WAITING.getStatus());
        baseMapper.updateById(AnnualAssessFlow);
    }

    /**
     * 监听删除流程事件
     * 正常使用只需#processDeleteEvent.flowCode=='appointmentFlow1'
     * 示例为了方便则使用startsWith匹配了全部示例key
     *
     * @param processDeleteEvent 参数
     */
    @EventListener(condition = "#processDeleteEvent.flowCode.startsWith('annualAssessFlow')")
    public void processDeleteHandler(ProcessDeleteEvent processDeleteEvent) {
        log.info("监听删除流程事件，当前任务执行了{}", processDeleteEvent.toString());
        AnnualAssessFlow AnnualAssessFlow = baseMapper.selectById(Long.valueOf(processDeleteEvent.getBusinessId()));
        if (ObjectUtil.isNull(AnnualAssessFlow)) {
            return;
        }
        baseMapper.deleteById(AnnualAssessFlow.getId());
    }
}
