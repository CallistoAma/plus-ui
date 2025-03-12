package org.dromara.assess.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.assess.domain.AssessUser;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;


/**
 * 用户考核视图对象 assess_user
 *
 * @author Lion Li
 * @date 2025-03-03
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = AssessUser.class)
public class AssessUserVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 序号
     */
    @ExcelProperty(value = "序号")
    private Long id;

    /**
     * 考核id号
     */
    @ExcelProperty(value = "考核id号")
    private Long assessId;

    /**
     * 用户id号
     */
    @ExcelProperty(value = "用户id号")
    private Long userId;


    /**
     * 考核状态
     */
    @ExcelProperty(value = "考核状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "assess_state")
    private Long assessState;
}
