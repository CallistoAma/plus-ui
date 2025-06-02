package org.dromara.assess.domain.vo.teach;

import lombok.Data;
import org.dromara.assess.domain.vo.WorkloadVo;

import java.math.BigDecimal;
import java.util.Date;
@Data
public class ClassroomVo1 extends WorkloadVo {
    private String courseName;
    private String courseStudent;
    private String courseMajor;
    private String courseType;
    private String courseNature;
    private Integer courseEnrollment;
    private BigDecimal courseQuality;
    private String courseRemark;
    private String courseSemester;
    private Date courseDate;
    private String courseHour;
    private BigDecimal R1;
    private BigDecimal R2;
    private BigDecimal R3;
    private BigDecimal R4;



}
