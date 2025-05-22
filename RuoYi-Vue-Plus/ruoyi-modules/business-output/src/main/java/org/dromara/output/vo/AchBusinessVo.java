package org.dromara.output.vo;

import lombok.Data;

/**
 * @author Xing
 */
@Data
public class AchBusinessVo {

    /**
     * 业务模块
     * {@link org.dromara.output.enums.BusinessModuleEnum}
     */
    private Integer businessModule;

    /**
     * 业务id
     */
    private Long businessId;

    /**
     * 名称
     */
    private String name;

}
