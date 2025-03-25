package org.dromara.achievement.domain.bo;

import com.alibaba.excel.annotation.ExcelProperty;
import org.dromara.achievement.domain.Extra;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 课外教学业务对象 worktime2
 *
 * @author Lion Li
 * @date 2025-02-24
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = Extra.class, reverseConvertGenerate = false)
public class ExtraBo extends BaseEntity {

    /**
     * 序号
     */
    @NotNull(message = "序号不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 工作内容
     */
    @NotBlank(message = "工作内容不能为空", groups = { AddGroup.class, EditGroup.class })
    private String jobContent;

    /**
     * 工作类型
     */
    @NotBlank(message = "工作类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String jobType;

    /**
     * 指导学生专业、姓名及人数
     */
    @NotBlank(message = "指导学生专业、姓名及人数不能为空", groups = { AddGroup.class, EditGroup.class })
    private String student;

    /**
     * 周数、级别、项目数、场数
     */
    @NotBlank(message = "周数、级别、项目数、场数不能为空", groups = { AddGroup.class, EditGroup.class })
    private String jobMeasure;

    /**
     * 折算学时
     */
    @NotNull(message = "折算学时不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long jobHour;

    /**
     * 附件
     */
    @NotBlank(message = "附件不能为空", groups = { AddGroup.class, EditGroup.class })
    private String attachment;

    /**
     * 附件名
     */
    private String attachmentName;

    /**
     * 状态
     */
    private Long state;
}
