package org.dromara.achievement.domain.dto;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.achievement.domain.po.AchClaimPo;


@Data
@AutoMapper(target = AchClaimPo.class)
public class AchClaimDto {

    private Integer claimType;  // 认领类型：个人1 或 单位2

    private String claimState;  // 认领状态，

    private Integer achType;  // 成果类型

    private String achTitle;  // 成果名称
}
