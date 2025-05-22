package org.dromara.assess.domain.vo;


import com.alibaba.fastjson.JSON;
import org.dromara.assess.domain.*;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = AssessDetail.class)
public class AssessDetailVo implements Serializable {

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
     * 考核状态
     */
    private Long assessStatus;

    //仍需转换
    /**
     * 个人信息表
     */
    @ExcelProperty(value = "个人信息表")
    private AssessPersonInfoVo personInfo;

    /**
     * 教学工作量表
     */
    @ExcelProperty(value = "教学工作量表")
    private AssessTeachInfoVo teach;

    /**
     * 成果表
     */
    @ExcelProperty(value = "成果表")
    private AssessAchievementInfoVo achievement;

    /**
     * 自我评价表
     */
    @ExcelProperty(value = "自我评价表")
    private AssessSelfAppraiseVo assessSelfAppraise;

}
