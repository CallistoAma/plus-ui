package org.dromara.appointment.domain.vo;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
@Data
public class GcpVo {
    /**
     * 开始时间
     */
    @NotBlank(message = "开始时间不能为空", groups = {AddGroup.class, EditGroup.class})
    private String beginDate;

    /**
     * 证书级别
     */
    private String level;
    /**
     * 证书有效期
     */
    private int expirationDate;
    /**
     * 是否到期
     */
    private String isExpiration;
    private String uid;
    private int state;
    private String ossId;
}
