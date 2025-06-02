package org.dromara.assess.domain.vo.teachingAch;

import lombok.Data;
import org.dromara.assess.domain.vo.WorkloadVo;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class AcademicContestVo extends WorkloadVo {
    private String competitionName;
    private String competitionLevel;
    private String leader;
    private Date approvalDate;
    private BigDecimal awardWorkload;
    private String organizers;
}
