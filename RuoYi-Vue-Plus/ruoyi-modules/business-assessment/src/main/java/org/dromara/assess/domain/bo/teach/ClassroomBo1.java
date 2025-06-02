package org.dromara.assess.domain.bo.teach;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import org.dromara.assess.domain.bo.WorkloadBo;

import java.math.BigDecimal;
import java.util.Date;
@Data
public class ClassroomBo1 extends WorkloadBo {
    private String courseName;
    private String courseStudent;
    private String courseMajor;
    private String courseType;
    private String courseNature;
    private Integer courseEnrollment;
    private BigDecimal courseQuality;

    @JSONField(name = "R1")
    @JsonProperty("R1")
    private BigDecimal r1;

    @JSONField(name = "R2")
    @JsonProperty("R2")
    private BigDecimal r2;

    @JSONField(name = "R3")
    @JsonProperty("R3")
    private BigDecimal r3;

    @JSONField(name = "R4")
    @JsonProperty("R4")
    private BigDecimal r4;
    private String courseRemark;
    private String courseSemester;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @JSONField(format = "yyyy-MM-dd")
    private Date courseDate;
    private String courseHour;
}
