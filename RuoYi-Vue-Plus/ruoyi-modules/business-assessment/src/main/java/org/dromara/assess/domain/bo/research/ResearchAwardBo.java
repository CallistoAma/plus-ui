package org.dromara.assess.domain.bo.research;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.dromara.assess.domain.bo.WorkloadBo;

import java.util.Date;
@Data
public class ResearchAwardBo extends WorkloadBo {
    private String awardTitle;
    private String awardSource;
    private String awardLevel;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @JSONField(format = "yyyy-MM-dd")
    private Date awardDate;
    private String projectLeader;
    private String individualRanking;
    private String awardRecipientList;
}
