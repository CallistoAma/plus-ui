package org.dromara.assess.domain.bo.research;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.dromara.assess.domain.bo.WorkloadBo;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class ResearchProjectBo extends WorkloadBo {
    private String projectTitle;
    private String projectSource;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @JSONField(format = "yyyy-MM-dd")
    private Date startDate;
    private BigDecimal projectLevelWorkload;
    private String projectLeader;
    private BigDecimal totalFunding;
    private BigDecimal fundingToSchool;
    private BigDecimal individualFunding;
    private BigDecimal fundingThisYear;
    private BigDecimal yearlyResearchWorkload;

}
