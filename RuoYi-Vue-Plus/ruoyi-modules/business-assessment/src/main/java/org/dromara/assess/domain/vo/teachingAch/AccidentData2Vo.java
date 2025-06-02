package org.dromara.assess.domain.vo.teachingAch;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class AccidentData2Vo {
    private Boolean academicMisconductSituation;
    private String student1;
    private BigDecimal deductWorkload1;
    private Boolean problematicThesisCheckResult;
    private String student2;
    private BigDecimal deductWorkload2;
}
