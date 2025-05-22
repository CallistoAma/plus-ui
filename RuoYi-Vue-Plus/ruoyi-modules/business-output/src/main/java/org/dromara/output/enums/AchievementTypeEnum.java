package org.dromara.output.enums;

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

    PAPER(0, "论文", "ach_paper_origin", "ach_paper_handle"),
    STANDARD(1, "标准", "ach_standard", "ach_standard"),
    PATENT(2, "专利", "ach_patent", "ach_patent"),
    AWARD(3, "获奖", "ach_award", "ach_award"),
    GUIDELINE(4, "指南", "ach_guideline", "ach_guideline"),
    BOOK(5, "著作", "ach_book_info", "ach_book_info");

    private final int code;
    private final String description;
    private final String componentName;
    private final String tableName;

    /**
     * 根据 code 获取对应的枚举对象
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
