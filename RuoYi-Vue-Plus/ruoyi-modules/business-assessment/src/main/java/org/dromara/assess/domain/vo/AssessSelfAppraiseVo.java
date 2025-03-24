package org.dromara.assess.domain.vo;


import org.dromara.assess.domain.AssessPersonInfo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.assess.domain.AssessSelfAppraise;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = AssessSelfAppraise.class)
public class AssessSelfAppraiseVo implements Serializable {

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
     * 思想政治与师德师风情况
     */
    @ExcelProperty(value = "思想政治与师德师风情况")
    private String politicalAndEducation;

    /**
     * 教学科研、社会服务和继续教育等情况
     */
    @ExcelProperty(value = "教学科研、社会服务和继续教育等情况")
    private String researchAndVolutary;

    /**
     * 新一聘期教学科研工作计划
     */
    @ExcelProperty(value = "新一聘期教学科研工作计划")
    private String newPlan;

    /**
     * 电子签名文件id
     */
    private Long signatureOssId;

}
