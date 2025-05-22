package org.dromara.achievement.domain.vo;

import java.math.BigDecimal;
import java.util.Date;

import org.dromara.achievement.domain.Curriculum;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;


/**
 * 课堂教学视图对象 worktime1
 *
 * @author Lion Li
 * @date 2025-02-23
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = Curriculum.class)
public class CurriculumVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 序号
     */
    @ExcelProperty(value = "序号")
    private Long id;

    /**
     * 课程名称
     */
    @ExcelProperty(value = "课程名称")
    private String courseName;

    /**
     * 授课对象
     */
    @ExcelProperty(value = "授课对象")
    private String courseStudent;

    /**
     * 授课专业
     */
    @ExcelProperty(value = "授课专业")
    private String courseMajor;

    /**
     * 课程类型
     */
    @ExcelProperty(value = "课程类型")
    private String courseType;

    /**
     * 课程性质
     */
    @ExcelProperty(value = "课程性质")
    private String courseNature;

    /**
     * 授课人数
     */
    @ExcelProperty(value = "授课人数")
    private Integer courseEnrollment;

    /**
     * 课程质量
     */
    @ExcelProperty(value = "课程质量")
    private BigDecimal courseQuality;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String courseRemark;

    /**
     * 授课学期
     */
    @ExcelProperty(value = "授课学期")
    private String courseSemester;

    /**
     * 具体日期
     */
    @ExcelProperty(value = "具体日期")
    private Date courseDate;

    /**
     * 授课学时
     */
    @ExcelProperty(value = "授课学时")
    private Long courseHour;

    /**
     * 附件
     */
    private String attachment;

    /**
     * 附件名
     */
    @ExcelProperty(value = "附件")
    private String attachmentName;

    /**
     * 状态
     */
    @ExcelProperty(value = "状态")
    private Long state;
}
