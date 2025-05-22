package org.dromara.achievement.enums;

import lombok.Data;
import lombok.Getter;

/**
 * @Author : Randy Yan
 * @create 2025/4/16 13:58
 * @Description:
 */
@Getter
public enum GuideLineType {
    GUIDELINE("指南"),
    CONSENSUS("共识"),
    RECOMMENDATION("建议"),
    SPECIFICATION("规范"),
    OTHER("其他");

    private final String description;

    GuideLineType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}

