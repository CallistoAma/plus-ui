package org.dromara.assess.domain.vo;


import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.assess.domain.entity.AssessPersonInfo;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = AssessPersonInfo.class)
public class AssessPersonInfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 序号
     */
    @ExcelProperty(value = "序号")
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
     * 教工号
     */
    @ExcelProperty(value = "教工号")
    private String staffId;

    /**
     * 单位
     */
    @ExcelProperty(value = "单位")
    private String organization;

    /**
     * 科室
     */
    @ExcelProperty(value = "科室")
    private String department;

    /**
     * 姓名
     */
    @ExcelProperty(value = "姓名")
    private String name;

    /**
     * 性别
     */
    @ExcelProperty(value = "性别")
    private Long Gender ;

    /**
     * 出生日期
     */
    @ExcelProperty(value = "出生日期")
    private Date birth;

    /**
     * 受聘临床教师职务
     */
    @ExcelProperty(value = "受聘临床教师职务")
    private String teachingPosition ;

    /**
     * 医疗职称
     */
    @ExcelProperty(value = "医疗职称")
    private String medicalTitle ;

    /**
     * 党政职务
     */
    @ExcelProperty(value = "党政职务")
    private String administrativePosition ;

    /**
     * 合同期限
     */
    @ExcelProperty(value = "合同期限")
    private String contractTerm ;

    /**
     * 本聘期内是否受过各级各类处分
     */
    @ExcelProperty(value = "本聘期内是否受过各级各类处分")
    private String ifDisciplinaryAction ;

    /**
     * 出境或外派挂职等（六个月）
     */
    @ExcelProperty(value = "出境或外派挂职等（六个月）")
    private String overseasOrExternalSecondment ;

}
