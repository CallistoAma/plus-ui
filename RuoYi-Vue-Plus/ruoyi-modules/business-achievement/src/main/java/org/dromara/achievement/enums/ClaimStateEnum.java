package org.dromara.achievement.enums;


import lombok.Getter;

/**
 * @Author : Randy Yan
 * @create 2024/10/2 19:23
 * @Description: 成果认领枚举类
 */
@Getter
public enum ClaimStateEnum {


    /**
     * 草稿
     */
    DRAFT(0, "draft"),
    /**
     * 待审核
     */
    WAITING(1, "waiting"),
    /**
     * 已完成
     */
    FINISH(2, "finish"),
    /**
     * 已作废
     */
    INVALID(3, "invalid"),
    /**
     * 已退回
     */
    BACK(4, "back"),
    /**
     * 已撤销
     */
    CANCEL(5, "cancel"),
    /**
     * 已终止
     */
    TERMINATION(6, "termination"),

     /**
     * 管理员导入无需审核
     */
    ADMIN(7, "admin");

    private final int code;
    private final String description;

    ClaimStateEnum(int code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * 根据 code 获取对应的枚举
     */
    public static ClaimStateEnum fromCode(int code) {
        for (ClaimStateEnum status : ClaimStateEnum.values()) {
            if (status.getCode() == code) {
                return status;
            }
        }
        throw new IllegalArgumentException("未知状态码：" + code);
    }

    /**
     * 根据 description 获取对应的 code
     */
    public static int getCodeByDescription(String description) {
        for (ClaimStateEnum status : ClaimStateEnum.values()) {
            if (status.getDescription().equalsIgnoreCase(description)) {
                return status.getCode();
            }
        }
        throw new IllegalArgumentException("Unknown description: " + description);
    }

}

