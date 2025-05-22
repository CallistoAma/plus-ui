package org.dromara.achievement.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @Author : Randy Yan
 * @create 2024/10/1 18:43
 * @Description: 成果类型枚举类
 */
@Getter
@AllArgsConstructor
public enum AchievementTypeEnum {

    PAPER(0, "论文"),
    STANDARD(1, "标准"),
    PATENT(2, "专利"),
    AWARD(3, "获奖"),
    GUIDELINE(4, "指南"),
    BOOK(5, "著作"),
    PR_REGISTRATION(6, "项目登记"),
    SOCIAL_POSITION(7, "社会任职"),
    RESEARCH_PLATFORM(8, "科研平台"),
    MEETING_INFO(9, "会议信息");

    private final int code;
    private final String description;

    /**
     * 根据 code 获取对应的枚举对象
     *
     * @param code 成果类型 code
     * @return AchievementTypeEnum 枚举对象
     */
    public static AchievementTypeEnum getByCode(int code) {
        for (AchievementTypeEnum type : values()) {
            if (type.getCode() == code) {
                return type;
            }
        }
        throw new IllegalArgumentException("未找到匹配的成果类型, code: " + code);
    }
}
