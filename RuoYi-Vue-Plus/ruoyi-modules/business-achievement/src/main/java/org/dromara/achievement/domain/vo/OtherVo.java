package org.dromara.achievement.domain.vo;

import java.util.Date;

import org.dromara.achievement.domain.Other;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;


/**
 * 其他教学工作视图对象 worktime3
 *
 * @author Lion Li
 * @date 2025-02-24
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = Other.class)
public class OtherVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 序号
     */
    @ExcelProperty(value = "序号")
    private Long id;

    /**
     * 工作类型
     */
    @ExcelProperty(value = "工作类型")
    private String jobType;

    /**
     * 具体内容
     */
    @ExcelProperty(value = "具体内容")
    private String jobContent;

    /**
     * 起止时间
     */
    @ExcelProperty(value = "起止时间")
    private Date jobTime;

    /**
     * 履职情况
     */
    @ExcelProperty(value = "履职情况")
    private String jobContition;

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
