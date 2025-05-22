package org.dromara.achievement.domain.bo;

import org.dromara.achievement.domain.Curriculum;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 课堂教学业务对象 worktime1
 *
 * @author Lion Li
 * @date 2025-02-23
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = Curriculum.class, reverseConvertGenerate = false)
public class CurriculumBo extends BaseEntity {

    /**
     * 序号
     */
    @NotNull(message = "序号不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 课程名称
     */
    @NotBlank(message = "课程名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String courseName;

    /**
     * 授课对象
     */
    @NotBlank(message = "授课对象不能为空", groups = { AddGroup.class, EditGroup.class })
    private String courseStudent;

    /**
     * 授课专业
     */
    @NotBlank(message = "授课专业不能为空", groups = { AddGroup.class, EditGroup.class })
    private String courseMajor;

    /**
     * 课程类型
     */
    @NotBlank(message = "课程类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String courseType;

    /**
     * 课程性质
     */
    @NotBlank(message = "课程性质不能为空", groups = { AddGroup.class, EditGroup.class })
    private String courseNature;

    /**
     * 授课人数
     */
    @NotBlank(message = "授课人数不能为空", groups = { AddGroup.class, EditGroup.class })
    private Integer courseEnrollment;

    /**
     * 课程质量
     */
    @NotBlank(message = "课程质量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal courseQuality;

    /**
     * 备注
     */
    private String courseRemark;

    /**
     * 授课学期
     */
    @NotBlank(message = "授课学期不能为空", groups = { AddGroup.class, EditGroup.class })
    private String courseSemester;

    /**
     * 具体日期
     */
    @NotNull(message = "具体日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date courseDate;

    /**
     * 授课学时
     */
    @NotNull(message = "授课学时不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long courseHour;

    /**
     * 附件
     */
    @NotBlank(message = "附件不能为空", groups = { AddGroup.class, EditGroup.class })
    private String attachment;

    /**
     * 附件名
     */
    @NotBlank(message = "附件不能为空", groups = { AddGroup.class, EditGroup.class })
    private String attachmentName;

    /**
     * 状态
     */
    private Long state;
}
