package org.dromara.appointment.domain.vo;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;

/**
 * @author Xing
 */
@Data
public class ClinicalExperienceVo {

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
     * 项目名称
     */
    @NotBlank(message = "项目名称", groups = {AddGroup.class, EditGroup.class})
    private String projectName;
    private String uid;
    private int state;
    private String ossId;
}
