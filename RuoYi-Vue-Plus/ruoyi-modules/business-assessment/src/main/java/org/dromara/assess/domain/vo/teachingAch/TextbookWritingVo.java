package org.dromara.assess.domain.vo.teachingAch;

import lombok.Data;
import org.dromara.assess.domain.vo.WorkloadVo;

import java.util.Date;

@Data
public class TextbookWritingVo extends WorkloadVo {
    private String textbookTitle;
    private String publisher;
    private String textbookCategory;
    private Date publicationDate;
    private String authorRank;
    private String rankingRule;
}
