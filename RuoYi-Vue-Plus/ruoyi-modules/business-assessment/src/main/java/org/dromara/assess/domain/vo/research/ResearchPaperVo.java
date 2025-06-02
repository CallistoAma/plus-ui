package org.dromara.assess.domain.vo.research;

import lombok.Data;
import org.dromara.assess.domain.vo.WorkloadVo;

import java.util.Date;

@Data
public class ResearchPaperVo extends WorkloadVo {
    private String paperTitle;
    private String journalName;
    private Date publicationDate;
    private String authorRanking;
    private Boolean isOrNotLastCorrespondent;
    private String journalCategory;
}
