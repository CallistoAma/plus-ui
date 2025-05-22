package org.dromara.achievement.enums;

import lombok.Getter;

/**
 * @Author : Randy Yan
 * @create 2025/4/23 14:56
 * @Description:
 */
@Getter
public enum MeetingInfoType {
    HOST("主办"),
    ORGANIZER("承办"),
    CO_ORGANIZER("协办"),
    PARTICIPANT("参会");

    private final String label;

    MeetingInfoType(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public static MeetingInfoType fromLabel(String label) {
        for (MeetingInfoType type : values()) {
            if (type.label.equals(label)) {
                return type;
            }
        }
        return null;
    }
}

