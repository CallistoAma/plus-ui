package org.dromara.achievement.domain.bo;

import com.alibaba.excel.annotation.ExcelProperty;
import org.dromara.achievement.domain.Other;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 其他教学工作业务对象 worktime3
 *
 * @author Lion Li
 * @date 2025-02-24
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = Other.class, reverseConvertGenerate = false)
public class OtherBo extends BaseEntity {

    /**
     * 序号
     */
    @NotNull(message = "序号不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 工作类型
     */
    @NotBlank(message = "工作类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String jobType;

    /**
     * 具体内容
     */
    @NotBlank(message = "具体内容不能为空", groups = { AddGroup.class, EditGroup.class })
    private String jobContent;

    /**
     * 起止时间
     */
    @NotNull(message = "起止时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date jobTime;

    /**
     * 履职情况
     */
    @NotBlank(message = "履职情况不能为空", groups = { AddGroup.class, EditGroup.class })
    private String jobContition;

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
