package org.dromara.achievement.listener;

import lombok.RequiredArgsConstructor;
import org.dromara.achievement.handler.FlowCodePoMappingRegistry;
import org.dromara.achievement.service.impl.ProcessHandlerService;
import org.dromara.common.core.domain.event.ProcessEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class AchGeneralProcessListener {
    private final FlowCodePoMappingRegistry registry;

    private final ProcessHandlerService processHandlerService;

    @EventListener
    @Transactional(rollbackFor = Exception.class)
    public void handle(ProcessEvent event) {
        String flowCode = event.getFlowCode();
        registry.getPoClassByFlowCode(flowCode)
            .ifPresent(poClass ->
                processHandlerService.handleProcess(event, Long.parseLong(event.getBusinessId()), poClass)
            );
    }
}
