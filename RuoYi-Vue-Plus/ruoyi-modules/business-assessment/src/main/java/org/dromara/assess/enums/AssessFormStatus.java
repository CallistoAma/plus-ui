package org.dromara.assess.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum AssessFormStatus {
    /**
     * 未发布
     */
    UNPUBLISHED(0L,"unpublished", "未发布"),
    /**
     * 已发布
     */
    PUBLISHED(1L,"published", "已发布");
    /**
     * 状态序号
     */
    private final Long statusNum;
    /**
     * 状态
     */
    private final String status;

    /**
     * 描述
     */
    private final String desc;
}
