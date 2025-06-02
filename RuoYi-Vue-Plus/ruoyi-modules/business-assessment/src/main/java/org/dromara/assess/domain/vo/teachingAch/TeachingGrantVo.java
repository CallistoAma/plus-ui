package org.dromara.assess.domain.vo.teachingAch;

import lombok.Data;
import org.dromara.assess.domain.vo.WorkloadVo;

import java.math.BigDecimal;

@Data
public class TeachingGrantVo extends WorkloadVo {
    private String projectName;
    private String source;
    private String approvalDate;
    private String leader;
    private BigDecimal approvedFund;
    private BigDecimal fundReceived;
    private BigDecimal personalFund;
    private BigDecimal annualAllocatedFund;
}
