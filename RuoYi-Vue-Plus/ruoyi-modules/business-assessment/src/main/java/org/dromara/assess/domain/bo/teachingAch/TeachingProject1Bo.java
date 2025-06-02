package org.dromara.assess.domain.bo.teachingAch;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.dromara.assess.domain.bo.WorkloadBo;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class TeachingProject1Bo extends WorkloadBo {
    private String projectName;
    private String projectSourceLevel;
    private String leader;
    private String personalRanking;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @JSONField(format = "yyyy-MM-dd")
    private Date applicationDate;
    private BigDecimal applicationWorkload;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @JSONField(format = "yyyy-MM-dd")
    private Date approvalDate;
    private BigDecimal approvalWorkload;
    private String participantsAndWorkload;
}
