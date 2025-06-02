package org.dromara.assess.domain.vo.teachingAch;

import lombok.Data;
import org.dromara.assess.domain.vo.WorkloadVo;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class InnovationTrainingVo extends WorkloadVo{
    private String projectName;
    private String studentName;
    private String projectLevel;
    private Date approvalDate;
    private BigDecimal approvalWorkload;
    private Date completionDate;
    private BigDecimal completionWorkload;
}
