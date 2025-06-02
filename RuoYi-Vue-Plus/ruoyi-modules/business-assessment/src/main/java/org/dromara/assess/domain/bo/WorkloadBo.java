package org.dromara.assess.domain.bo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public abstract class WorkloadBo {
    private BigDecimal selfWorkload;
    private BigDecimal deptReview;
    private BigDecimal collegeReview;
}
