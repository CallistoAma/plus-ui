package org.dromara.assess.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;
import org.dromara.assess.domain.AnnualAssessTable;
import org.dromara.assess.domain.AssessTable;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 年度考核视图对象
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = AnnualAssessTable.class)
public class AnnualAssessTableVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 序号
     */

    private Long id;

    /**
     * 用户id
     */

    private Long userId;

    /**
     * 考核详情id
     */

    private Long detailId;
    /**
     * 考核名称
     */
    @ExcelProperty(value = "考核名称")
    private String assessName;

    /**
     * 考核描述
     */
    @ExcelProperty(value = "考核描述")
    private String assessDescription;

    /**
     * 开始日期
     */
    @ExcelProperty(value = "开始日期")
    private Date startDate;

    /**
     * 截止日期
     */
    @ExcelProperty(value = "截止日期")
    private Date endDate;

    /**
     * 考核年份
     */
    @ExcelProperty(value = "考核年份")
    private Long assessYear;

    /**
     * 考核状态
     */
    @ExcelProperty(value = "考核状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "assess_state")
    private Long assessState;
}
