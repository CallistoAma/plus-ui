package org.dromara.achievement.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.po.*;
import org.dromara.achievement.enums.ClaimTypeEnum;
import org.dromara.achievement.mapper.*;
import org.dromara.achievement.handler.OriginDataHandler;
import org.dromara.achievement.handler.OriginDataHandlerRegistry;
import org.dromara.common.core.domain.event.ProcessEvent;
import org.dromara.common.core.enums.BusinessStatusEnum;
import org.dromara.common.core.enums.FormatsType;
import org.dromara.common.core.utils.DateUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.satoken.utils.LoginHelper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @Author : Randy Yan
 * @create 2024/10/1 18:24
 * @Description: 通用的流程监听处理
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class ProcessHandlerService {

    private final AchClaimMapper claimMapper;

    private final OriginDataHandlerRegistry handlerRegistry;

    private <T> OriginDataHandler<T> getHandler(Class<T> clazz) {
        return handlerRegistry.getHandler(clazz);
    }

    /**
     * 通用流程处理方法
     *
     * @param processEvent   流程事件
     * @param originId       原始数据ID
     * @param originDataType 数据类型 (如: PaperOriginDataPo.class, StandardPo.class)
     */
    @Transactional
    public void handleProcess(ProcessEvent processEvent, Long originId, Class<?> originDataType) {
        log.info("执行流程:{}，业务ID:{}, 流程状态:{}", processEvent.getFlowCode(), processEvent.getBusinessId(),processEvent.getStatus());
        // 获取原始数据
        Object originData = getOriginDataById(originId, originDataType);

        // 查询认领信息
        AchClaimPo claimDataPo = claimMapper.selectOne(
            new LambdaQueryWrapper<AchClaimPo>().eq(AchClaimPo::getOriginDataId, originId)
        );

        if (ObjectUtils.isNotNull(claimDataPo)) {
            // 更新认领信息
            updateClaimInfo(claimDataPo, processEvent);
            claimMapper.update(claimDataPo, new LambdaQueryWrapper<AchClaimPo>().eq(AchClaimPo::getOriginDataId, originId));
        } else {
            // 创建首次认领信息
            AchClaimPo firstClaimDataPo = createFirstClaimData(originId, processEvent);
            // 动态设置 AchTitle 和 AchType
            setAchTitleByType(originData, firstClaimDataPo);
            claimMapper.insert(firstClaimDataPo);
            log.info("认领信息已插入，状态同步为 {}", firstClaimDataPo.getStatus());
        }
        // 更新原始数据的认领状态
        updateOriginClaimState(originData, processEvent);
    }

    @SuppressWarnings("unchecked")
    private <T> T getOriginDataById(Long originId, Class<T> originDataType) {
        OriginDataHandler<T> handler = getHandler(originDataType);
        return handler.getById(originId);
    }

    /**
     * 更新认领信息
     */
    private void updateClaimInfo(AchClaimPo claimDataPo, ProcessEvent processEvent) {
        // 更新认领状态
        claimDataPo.setStatus(processEvent.getStatus());

        // 如果流程完成，记录审批通过时间
        if (BusinessStatusEnum.FINISH.getStatus().equals(processEvent.getStatus())) {
            String now = DateUtils.dateTimeNow(FormatsType.YYYY_MM_DD_HH_MM_SS);
            claimDataPo.setApprovedAt(now);
            log.info("审批通过时间为 {}", now);
        }
    }


    /**
     * 创建首次认领信息
     */
    private AchClaimPo createFirstClaimData(Long originId, ProcessEvent processEvent) {
        AchClaimPo firstClaimDataPo = new AchClaimPo()
            .setOriginDataId(originId)
            .setStatus(processEvent.getStatus());

        if (isPersonalClaim(processEvent)) {
            firstClaimDataPo.setUserId(LoginHelper.getUserId()).setClaimType(ClaimTypeEnum.PERSONAL_CLAIM.getCode());
        } else if (isUnitClaim(processEvent)) {
            firstClaimDataPo.setUnitId(LoginHelper.getDeptId()).setClaimType(ClaimTypeEnum.UNIT_CLAIM.getCode());
        }

        if (processEvent.isSubmit()) {
            firstClaimDataPo.setStatus(BusinessStatusEnum.WAITING.getStatus());
            firstClaimDataPo.setSubmittedAt(DateUtils.dateTimeNow(FormatsType.YYYY_MM_DD_HH_MM_SS));
            log.info("认领提交时间为 {}", DateUtils.dateTimeNow(FormatsType.YYYY_MM_DD_HH_MM_SS));
        }

        return firstClaimDataPo;
    }

    /**
     * 更新原始数据的认领状态
     */
    @SuppressWarnings("unchecked")
    private void updateOriginClaimState(Object originData, ProcessEvent processEvent) {
        String status = processEvent.getStatus();
        if(StringUtils.isEmpty(status)){
            throw new IllegalArgumentException("状态不能为空");
        }
        if(processEvent.isSubmit()){
            status = BusinessStatusEnum.WAITING.getStatus();
        }

        OriginDataHandler<Object> handler = getHandler((Class<Object>) originData.getClass());
        handler.updateClaimState(originData, status);
    }

    /**
     * 判断是否为个人认领
     */
    private boolean isPersonalClaim(ProcessEvent processEvent) {
        return StringUtils.isNotEmpty(processEvent.getFlowCode()) && processEvent.getFlowCode().toLowerCase().endsWith("_claim");
    }

    /**
     * 判断是否为单位认领
     */
    private boolean isUnitClaim(ProcessEvent processEvent) {
        return StringUtils.isNotEmpty(processEvent.getFlowCode()) && processEvent.getFlowCode().toLowerCase().endsWith("_uclaim");
    }


    /**
     * 根据数据类型设置认领信息的标题
     *
     * @param originData       原始数据对象（可以是 PaperOriginDataPo, StandardPo 等）
     * @param firstClaimDataPo 认领信息对象
     */
    @SuppressWarnings("unchecked")
    private void setAchTitleByType(Object originData, AchClaimPo firstClaimDataPo) {
        OriginDataHandler<Object> handler = getHandler((Class<Object>) originData.getClass());
        String title = handler.extractTitle(originData);
        Integer achType = handler.getAchTypeCode();
        firstClaimDataPo.setAchTitle(title).setAchType(achType);
    }
}
