package org.dromara.achievement.domain.dto;

import lombok.Data;

@Data
public class AchUserQueryDto {
    // 用户ID
    private Long userId;
    // 成果类型：对应每一类成果的表名
    private String achType;
}
