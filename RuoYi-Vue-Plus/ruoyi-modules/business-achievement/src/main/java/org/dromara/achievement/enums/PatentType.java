package org.dromara.achievement.enums;

import lombok.Getter;

@Getter
public enum PatentType {
    GRANTED_INVENTION(0, "授权发明"),
    INVENTION_APPLICATION(1, "发明申请"),
    INVENTION_PATENT(2, "发明专利"),
    SOFTWARE_COPYRIGHT(3, "软件著作");

    private final int code;
    private final String description;

    PatentType(int code, String description) {
        this.code = code;
        this.description = description;
    }

    public int getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public static PatentType fromCode(int code) {
        for (PatentType category : values()) {
            if (category.getCode() == code) {
                return category;
            }
        }
        throw new IllegalArgumentException("未知的专利类型代码: " + code);
    }
}

