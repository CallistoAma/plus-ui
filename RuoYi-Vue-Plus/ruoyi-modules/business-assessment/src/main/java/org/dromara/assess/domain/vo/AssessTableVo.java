package org.dromara.assess.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;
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
 * 考核视图对象 assess_table
 *
 * @author Lion Li
 * @date 2025-03-03
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = AssessTable.class)
public class AssessTableVo implements Serializable {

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
     * 考核类型
     */
    @ExcelProperty(value = "考核类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "assess_type")
    private Long assessType;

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
     * 考核状态
     */
    @ExcelProperty(value = "考核状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "assess_state")
    private Long assessState;
}
