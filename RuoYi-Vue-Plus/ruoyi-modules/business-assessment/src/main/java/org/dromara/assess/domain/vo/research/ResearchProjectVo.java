package org.dromara.assess.domain.vo.research;

import lombok.Data;
import org.dromara.assess.domain.vo.WorkloadVo;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class ResearchProjectVo extends WorkloadVo {
    private String projectTitle;
    private String projectSource;
    private Date startDate;
    private BigDecimal projectLevelWorkload;
    private String projectLeader;
    private BigDecimal totalFunding;
    private BigDecimal fundingToSchool;
    private BigDecimal individualFunding;
    private BigDecimal fundingThisYear;
    private BigDecimal yearlyResearchWorkload;

}
