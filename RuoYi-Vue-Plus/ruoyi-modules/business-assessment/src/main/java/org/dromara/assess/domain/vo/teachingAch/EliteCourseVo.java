package org.dromara.assess.domain.vo.teachingAch;

import lombok.Data;
import org.dromara.assess.domain.vo.WorkloadVo;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class EliteCourseVo extends WorkloadVo {
    private String courseName;
    private String courseType;
    private String leader;
    private String personalRanking;
    private Date applicationDate;
    private BigDecimal applicationWorkload;
    private Date approvalDate;
    private BigDecimal approvalWorkload;
    private String participants;
}
