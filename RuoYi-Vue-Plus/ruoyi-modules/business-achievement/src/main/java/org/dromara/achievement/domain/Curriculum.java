package org.dromara.achievement.domain;

import io.swagger.v3.oas.models.security.SecurityScheme;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.util.Date;

import java.io.Serial;

/**
 * 课堂教学对象 worktime1
 *
 * @author Lion Li
 * @date 2025-02-23
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("achievement_curriculum")
public class Curriculum extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 序号
     */
    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    /**
     * 课程名称
     */
    private String courseName;


    /**
     * 授课对象
     */
    private String courseStudent;

    /**
     * 授课专业
     */
    private String courseMajor;

    /**
     * 课程类型
     */
    private String courseType;

    /**
     * 课程性质
     */
    private String courseNature;

    /**
     * 授课人数
     */
    private Long courseEnrollment;

    /**
     * 课程质量
     */
    private BigDecimal courseQuality;

    /**
     * 备注
     */
    private String courseRemark;

    /**
     * 授课学期
     */
    private String courseSemester;

    /**
     * 具体日期
     */
    private Date courseDate;

    /**
     * 授课学时
     */
    private Integer courseHour;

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
