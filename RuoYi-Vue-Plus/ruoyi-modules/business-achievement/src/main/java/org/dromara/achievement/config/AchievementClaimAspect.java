package org.dromara.achievement.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.dromara.achievement.domain.dto.IClaimableDto;
import org.dromara.achievement.domain.po.AchUserPo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.annotation.AutoClaim;
import org.dromara.achievement.mapper.AchUserMapper;
import org.dromara.common.satoken.utils.LoginHelper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * @Author : Randy Yan
 * @create 2025/4/24 18:26
 * @Description:
 */
@Aspect
@Component
@Slf4j
@RequiredArgsConstructor
public class AchievementClaimAspect {


    private final AchUserMapper achUserMapper;

    @AfterReturning(pointcut = "@annotation(autoClaim)", returning = "result")
    public void insertClaimInfo(JoinPoint joinPoint, AutoClaim autoClaim, Object result) {
        if (!(result instanceof Map resultMap)) return;
        Object id = resultMap.get("id");
        if (id == null) return;

        Object[] args = joinPoint.getArgs();
        if (args.length == 0) return;
        Object dto = args[0];

        String title = null;
        String allAuthors = null;

        if (dto instanceof IClaimableDto claimableDto) {
            title = claimableDto.getAchTitle();
            allAuthors = claimableDto.getAllAuthors();
        } else {
            log.warn("无法读取成果标题或作者信息");
        }

        AchUserPo claim = new AchUserPo()
            .setAchType(autoClaim.value().getCode())
            .setOriginDataId(Long.parseLong(id.toString()))
            .setUserIds(List.of(LoginHelper.getUserId()))
            .setDeptIds(List.of(LoginHelper.getDeptId()))
            .setAchTitle(title)
            .setAllAuthors(allAuthors);
        achUserMapper.insert(claim);
        log.info("成果-{}-关联已添加,类型-{},数据ID-{},关联用户ID-{},关联部门ID-{},所有作者-{}",
            claim.getAchTitle(), AchievementTypeEnum.getByCode(claim.getAchType()),claim.getOriginDataId(),claim.getUserIds(),claim.getDeptIds(),claim.getAllAuthors());
    }
}

