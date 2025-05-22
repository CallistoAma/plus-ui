package org.dromara.appointment.domain.vo;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;

/**
 * @author Xing
 */
@Data
public class WorkExperienceVo {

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
    @NotBlank(message = "单位名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String organization;

    /**
     * 科室
     */
    @NotBlank(message = "科室不能为空", groups = {AddGroup.class, EditGroup.class})
    private String department;

    /**
     * 职务
     */
    @NotBlank(message = "职务不能为空", groups = {AddGroup.class, EditGroup.class})
    private String position;
    private String uid;
    private int state;
    private String ossId;

}
