package org.dromara.assess.domain.vo.research;

import lombok.Data;
import org.dromara.assess.domain.vo.WorkloadVo;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class AchievementTransferVo extends WorkloadVo {
    private String researchOutcomeTitle;
    private BigDecimal convertedAmountToSchool;
    private Date conversionDate;
    private BigDecimal conversionWorkload;
    private String conversionWorkloadSharing;
}
