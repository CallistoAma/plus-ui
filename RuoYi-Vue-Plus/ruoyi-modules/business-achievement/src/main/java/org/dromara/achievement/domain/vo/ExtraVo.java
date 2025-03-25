package org.dromara.achievement.domain.vo;

import org.dromara.achievement.domain.Extra;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;


/**
 * 课外教学视图对象 worktime2
 *
 * @author Lion Li
 * @date 2025-02-24
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = Extra.class)
public class ExtraVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 序号
     */
    @ExcelProperty(value = "序号")
    private Long id;

    /**
     * 工作内容
     */
    @ExcelProperty(value = "工作内容")
    private String jobContent;

    /**
     * 工作类型
     */
    @ExcelProperty(value = "工作类型")
    private String jobType;

    /**
     * 指导学生专业、姓名及人数
     */
    @ExcelProperty(value = "指导学生专业、姓名及人数")
    private String student;

    /**
     * 周数、级别、项目数、场数
     */
    @ExcelProperty(value = "周数、级别、项目数、场数")
    private String jobMeasure;

    /**
     * 折算学时
     */
    @ExcelProperty(value = "折算学时")
    private Long jobHour;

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
