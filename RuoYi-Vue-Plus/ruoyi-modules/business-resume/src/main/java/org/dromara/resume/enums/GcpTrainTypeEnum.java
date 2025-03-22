package org.dromara.resume.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * gcp培训类型枚举类
 * @author Xing
 */
@AllArgsConstructor
@Getter
public enum GcpTrainTypeEnum {

    /**
     * NMPA培训
     */
    NMPA(0),

    /**
     * 院内培训
     */
    ORGANIZATION(1),

    /**
     * 其他
     */
    OTHER(2);

    private final Integer value;

}
