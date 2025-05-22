package org.dromara.appointment.domain.vo;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;

/**
 * @author Xing
 */
@Data
public class EduExperienceVo {

    /**
     * 开始时间
     */
    @NotBlank(message = "开始时间不能为空", groups = {AddGroup.class, EditGroup.class})
    private String beginDate;

    /**
     * 结束时间
     */
    @NotBlank(message = "结束时间不能为空", groups = {AddGroup.class, EditGroup.class})
    private String endDate;

    /**
     *
     */
    @NotBlank(message = "学校名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String school;

    /**
     * 学位
     */
    @NotBlank(message = "学位不能为空", groups = {AddGroup.class, EditGroup.class})
    private String degree;

    /**
     * 导师
     */
    @NotBlank(message = "导师不能为空", groups = {AddGroup.class, EditGroup.class})
    private String mentor;
    private String uid;
    private int state;
    private String ossId;
}
