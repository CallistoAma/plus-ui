package org.dromara.assess.domain.vo.platformAndProgram;

import lombok.Data;
import org.dromara.assess.domain.vo.WorkloadVo;

import java.util.Date;
@Data
public class ResearchPlatformVo1 extends WorkloadVo {
    private String platformName;
    private String category;
    private String level;
    private Date applicationDate;
    private String leader;
    private String personalRanking;
    private String participantListAndWorkload;
}
