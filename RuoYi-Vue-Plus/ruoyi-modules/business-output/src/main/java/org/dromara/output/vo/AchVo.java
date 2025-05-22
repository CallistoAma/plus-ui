package org.dromara.output.vo;

import lombok.Data;

/**
 * @author Xing
 */
@Data
public class AchVo {

    private Long id;

    /**
     * 成果类型
     * {@link org.dromara.output.enums.AchievementTypeEnum}
     */
    private Integer achType;

    /**
     * 成果标题
     */
    private String achTitle;

    /**
     * 关联id
     */
    private Long outputId;
}
