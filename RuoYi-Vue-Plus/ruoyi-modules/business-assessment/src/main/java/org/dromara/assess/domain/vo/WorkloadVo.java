package org.dromara.assess.domain.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public abstract class WorkloadVo {
    private BigDecimal selfWorkload;
    private BigDecimal deptReview;
    private BigDecimal collegeReview;
}
