package org.dromara.achievement.domain;

import com.alibaba.excel.annotation.ExcelProperty;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 课外教学对象 worktime2
 *
 * @author Lion Li
 * @date 2025-02-24
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("achievement_extra")
public class Extra extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 序号
     */
    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    /**
     * 工作内容
     */
    private String jobContent;

    /**
     * 工作类型
     */
    private String jobType;

    /**
     * 指导学生专业、姓名及人数
     */
    private String student;

    /**
     * 周数、级别、项目数、场数
     */
    private String jobMeasure;

    /**
     * 折算学时
     */
    private Long jobHour;

    /**
     * 附件
     */
    private String attachment;

    /**
     * 附件名
     */
    private String attachmentName;

    /**
     * 状态
     */
    private Long state;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
