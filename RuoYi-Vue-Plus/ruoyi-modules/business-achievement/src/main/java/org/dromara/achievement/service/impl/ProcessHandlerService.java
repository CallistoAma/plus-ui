package org.dromara.achievement.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.po.*;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.enums.ClaimStateEnum;
import org.dromara.achievement.enums.ClaimTypeEnum;
import org.dromara.achievement.mapper.*;
import org.dromara.common.core.domain.event.ProcessEvent;
import org.dromara.common.core.enums.BusinessStatusEnum;
import org.dromara.common.core.utils.DateUtils;
import org.dromara.common.core.utils.SpringUtils;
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
    /**
     * 通用流程处理方法
     *
     * @param processEvent   流程事件
     * @param originId       原始数据ID
     * @param originDataType 数据类型 (如: PaperOriginDataPo.class, StandardPo.class)
     */
    @Transactional
    public void handleProcess(ProcessEvent processEvent, Long originId, Class<?> originDataType) {
        log.info("执行流程:{}，业务ID:{}, 流程状态:{}", processEvent.getKey(), processEvent.getBusinessKey(),processEvent.getStatus());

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
            setAchTitleByType(originData, firstClaimDataPo); //可以考虑反射实现 后续再说
            claimMapper.insert(firstClaimDataPo);
            log.info("认领信息已插入，状态同步为 {}", firstClaimDataPo.getStatus());
        }

        // 更新原始数据的认领状态
        updateOriginClaimState(originData, processEvent);
    }

    /**
     * 根据数据类型和ID获取原始数据
     */
    private Object getOriginDataById(Long originId, Class<?> originDataType) {
        if (originDataType.equals(PaperOriginDataPo.class)) {
            return SpringUtils.getBean(PaperOriginDataMapper.class).selectById(originId);
        } else if (originDataType.equals(StandardPo.class)) {
            return SpringUtils.getBean(StandardMapper.class).selectById(originId);
        } else if (originDataType.equals(PatentPo.class)) {
            return SpringUtils.getBean(PatentMapper.class).selectById(originId);
        }else if(originDataType.equals(AwardPo.class)){
            return SpringUtils.getBean(AwardMapper.class).selectById(originId);
        }else if(originDataType.equals(GuidelinePo.class)){
            return SpringUtils.getBean(GuidelineMapper.class).selectById(originId);
        }
        throw new IllegalArgumentException("不支持的数据类型");
    }

    /**
     * 更新认领信息
     */
    private void updateClaimInfo(AchClaimPo claimDataPo, ProcessEvent processEvent) {
        // 处理个人或单位认领
        if (isPersonalClaim(processEvent)) {
            Long userId = LoginHelper.getUserId();
            if (userId == null) {
                throw new IllegalArgumentException("用户ID不能为空");
            }
            claimDataPo.setUserId(userId).setClaimType(ClaimTypeEnum.PERSONAL_CLAIM.getCode());
        } else if (isUnitClaim(processEvent)) {
            Long deptId = LoginHelper.getDeptId();
            if (deptId == null) {
                throw new IllegalArgumentException("部门ID不能为空");
            }
            claimDataPo.setUnitId(deptId).setClaimType(ClaimTypeEnum.UNIT_CLAIM.getCode());
        }

        // 更新认领状态
        claimDataPo.setStatus(processEvent.getStatus());

        // 如果流程完成，记录审批通过时间
        if (BusinessStatusEnum.FINISH.getStatus().equals(processEvent.getStatus())) {
            String now = DateUtils.dateTimeNow("YYYY-MM-dd HH:mm:ss");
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
            firstClaimDataPo.setSubmittedAt(DateUtils.dateTimeNow("YYYY-MM-dd HH:mm:ss"));
            log.info("认领提交时间为 {}", DateUtils.dateTimeNow("YYYY-MM-dd HH:mm:ss"));
        }

        return firstClaimDataPo;
    }

    /**
     * 更新原始数据的认领状态
     */
    private void updateOriginClaimState(Object originData, ProcessEvent processEvent) {
        String status = processEvent.getStatus();
        if(StringUtils.isEmpty(status)){
            throw new IllegalArgumentException("状态不能为空");
        }
        if(processEvent.isSubmit()){
            status = BusinessStatusEnum.WAITING.getStatus();
        }
        if (originData instanceof PaperOriginDataPo paperOriginDataPo) {
            paperOriginDataPo.setClaimState(ClaimStateEnum.getCodeByDescription(status));
            SpringUtils.getBean(PaperOriginDataMapper.class).updateById(paperOriginDataPo);
        } else if (originData instanceof StandardPo standardPo) {
            standardPo.setClaimState(ClaimStateEnum.getCodeByDescription(status));
            SpringUtils.getBean(StandardMapper.class).updateById(standardPo);
        } else if (originData instanceof PatentPo patentPo) {
            patentPo.setClaimState(ClaimStateEnum.getCodeByDescription(status));
            SpringUtils.getBean(PatentMapper.class).updateById(patentPo);
        } else if (originData instanceof AwardPo awardPo) {
            awardPo.setClaimState(ClaimStateEnum.getCodeByDescription(status));
            SpringUtils.getBean(AwardMapper.class).updateById(awardPo);
        } else if (originData instanceof GuidelinePo guidelinePo) {
            guidelinePo.setClaimState(ClaimStateEnum.getCodeByDescription(status));
            SpringUtils.getBean(GuidelineMapper.class).updateById(guidelinePo);
        } else {
            throw new IllegalArgumentException("未知的数据类型，无法更新认领状态");
        }
    }

    /**
     * 判断是否为个人认领
     */
    private boolean isPersonalClaim(ProcessEvent processEvent) {
        return StringUtils.isNotEmpty(processEvent.getKey()) && processEvent.getKey().endsWith("_claim");
    }

    /**
     * 判断是否为单位认领
     */
    private boolean isUnitClaim(ProcessEvent processEvent) {
        return StringUtils.isNotEmpty(processEvent.getKey()) && processEvent.getKey().endsWith("_uclaim");
    }

    //TODO: 可以优化用反射做 后续再考虑吧！！！！！

    /**
     * 根据数据类型设置认领信息的标题
     *
     * @param originData       原始数据对象（可以是 PaperOriginDataPo, StandardPo 等）
     * @param firstClaimDataPo 认领信息对象
     */
    private void setAchTitleByType(Object originData, AchClaimPo firstClaimDataPo) {
        if (originData instanceof PaperOriginDataPo) {
            // 论文类型
            firstClaimDataPo.setAchTitle(((PaperOriginDataPo) originData).getPaperTitle()).setAchType(AchievementTypeEnum.PAPER.getCode());
        } else if (originData instanceof StandardPo) {
            // 标准类型
            firstClaimDataPo.setAchTitle(((StandardPo) originData).getName()).setAchType(AchievementTypeEnum.STANDARD.getCode());
        } else if (originData instanceof PatentPo) {
            // 专利类型
            firstClaimDataPo.setAchTitle(((PatentPo) originData).getTitle()).setAchType(AchievementTypeEnum.PATENT.getCode());
        } else if (originData instanceof AwardPo) {
            // 获奖类型
            firstClaimDataPo.setAchTitle(((AwardPo) originData).getProjectName()).setAchType(AchievementTypeEnum.AWARD.getCode());
        } else if (originData instanceof GuidelinePo) {
            // 指南类型
            firstClaimDataPo.setAchTitle(((GuidelinePo) originData).getName()).setAchType(AchievementTypeEnum.GUIDELINE.getCode());
        } else {
            throw new IllegalArgumentException("未知的数据类型，无法设置认领标题");
        }
    }

}
