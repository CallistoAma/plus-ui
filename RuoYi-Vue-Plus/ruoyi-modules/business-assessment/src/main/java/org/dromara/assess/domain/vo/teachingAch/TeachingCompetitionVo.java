package org.dromara.assess.domain.vo.teachingAch;

import lombok.Data;
import org.dromara.assess.domain.vo.WorkloadVo;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class TeachingCompetitionVo extends WorkloadVo {
    private String competitionName;
    private Date participationDate;
    private BigDecimal participationWorkload;
    private Boolean isAwarded;
    private String awardLevel;
    private BigDecimal awardWorkload;
}
