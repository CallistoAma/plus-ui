package org.dromara.assess.domain.vo.teachingAch;

import lombok.Data;
import org.dromara.assess.domain.vo.WorkloadVo;

import java.util.Date;

@Data
public class TeachingPaperVo extends WorkloadVo {
    private String papertitle;
    private String journal;
    private Date publicationDate;
    private String journalType;
    private String personalRanking;
    private Boolean isCorrespondingAuthor;
}
