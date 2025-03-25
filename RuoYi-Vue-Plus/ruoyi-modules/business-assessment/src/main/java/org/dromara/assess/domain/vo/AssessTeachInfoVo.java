package org.dromara.assess.domain.vo;


import com.alibaba.fastjson.JSON;
import org.dromara.assess.domain.AssessPersonInfo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.assess.domain.AssessSelfAppraise;
import org.dromara.assess.domain.AssessTeachInfo;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = AssessTeachInfo.class)
public class AssessTeachInfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 序号
     */
    private Long id;

    /**
     * 考核id
     */
    private Long assessId;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 课堂教学
     */
    @ExcelProperty(value = "课堂教学")
    private JSON curriculum;

    /**
     * 课外教学
     */
    @ExcelProperty(value = "课外教学")
    private JSON extra;

    /**
     * 其他教学
     */
    @ExcelProperty(value = "其他教学")
    private JSON other;


}
