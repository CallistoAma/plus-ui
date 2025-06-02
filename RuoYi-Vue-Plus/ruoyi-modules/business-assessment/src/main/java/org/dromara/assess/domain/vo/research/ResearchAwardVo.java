package org.dromara.assess.domain.vo.research;

import lombok.Data;
import org.dromara.assess.domain.vo.WorkloadVo;

import java.util.Date;
@Data
public class ResearchAwardVo extends WorkloadVo {
    private String awardTitle;
    private String awardSource;
    private String awardLevel;
    private Date awardDate;
    private String projectLeader;
    private String individualRanking;
    private String awardRecipientList;
}
