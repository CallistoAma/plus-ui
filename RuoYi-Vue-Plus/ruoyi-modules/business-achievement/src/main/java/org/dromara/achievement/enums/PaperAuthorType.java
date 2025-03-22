package org.dromara.achievement.enums;

import lombok.Getter;

/**
 * @Author : Randy Yan
 * @create 2024/12/17 13:51
 * @Description:
 */
@Getter
public enum PaperAuthorType {

    FIRST_AUTHOR("第一作者"),
    PARTICIPATING_AUTHOR("参与作者"),
    CORRESPONDING_AUTHOR("通讯作者");

    private final String displayName;

    PaperAuthorType(String displayName) {
        this.displayName = displayName;
    }

}

