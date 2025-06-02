package org.dromara.assess.domain.vo.teachingAch;

import lombok.Data;
import org.dromara.assess.domain.vo.WorkloadVo;

import java.math.BigDecimal;
import java.util.Date;
@Data
public class CompetitionGuidanceVo extends WorkloadVo{
    private String competitionName;
    private String studentName;
    private String advisors;
    private String competitionLevel;
    private Date competitionDate;
    private BigDecimal advisingWorkload;
    private Boolean isAwarded;
    private String awardLevel;
    private BigDecimal awardWorkload;
}
