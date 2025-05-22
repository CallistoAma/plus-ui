package org.dromara.appointment.domain.vo;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;

/**
 * @author Xing
 */
@Data
public class ResumeAwardVo {

    /**
     * 开始时间
     */
    @NotBlank(message = "开始时间不能为空", groups = {AddGroup.class, EditGroup.class})
    private String beginDate;

    /**
     * 奖项名称
     */
    @NotBlank(message = "奖项名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String name;
    private String uid;
    private int state;
    private String ossId;
}
