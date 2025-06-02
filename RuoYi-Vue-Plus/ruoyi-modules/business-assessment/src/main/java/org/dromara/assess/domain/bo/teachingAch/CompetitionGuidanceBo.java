package org.dromara.assess.domain.bo.teachingAch;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.dromara.assess.domain.bo.WorkloadBo;

import java.math.BigDecimal;
import java.util.Date;
@Data
public class CompetitionGuidanceBo extends WorkloadBo{
    private String competitionName;
    private String studentName;
    private String advisors;
    private String competitionLevel;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @JSONField(format = "yyyy-MM-dd")
    private Date competitionDate;
    private BigDecimal advisingWorkload;
    private String isAwarded;
    private String awardLevel;
    private BigDecimal awardWorkload;
}
