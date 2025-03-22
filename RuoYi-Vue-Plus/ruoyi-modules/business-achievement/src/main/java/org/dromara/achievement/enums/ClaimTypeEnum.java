package org.dromara.achievement.enums;

import lombok.Getter;

@Getter
public enum ClaimTypeEnum {
    UNCLAIMED(0, "未认领"),
    PERSONAL_CLAIM(1, "个人认领"),
    UNIT_CLAIM(2, "单位认领");

    private final int code;
    private final String description;

    ClaimTypeEnum(int code, String description) {
        this.code = code;
        this.description = description;
    }

    // 根据 code 获取枚举
    public static ClaimTypeEnum fromCode(int code) {
        for (ClaimTypeEnum state : values()) {
            if (state.getCode() == code) {
                return state;
            }
        }
        throw new IllegalArgumentException("未知的认领类型代码: " + code);
    }
}

