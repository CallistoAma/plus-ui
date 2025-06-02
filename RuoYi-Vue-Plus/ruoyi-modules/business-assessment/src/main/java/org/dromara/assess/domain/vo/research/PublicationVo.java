package org.dromara.assess.domain.vo.research;

import lombok.Data;
import org.dromara.assess.domain.vo.WorkloadVo;

import java.util.Date;

@Data
public class PublicationVo extends WorkloadVo {
    private String bookTitle;
    private String publisher;
    private String bookCategory;
    private Date publicationDate;
    private String authorRole;
    private String wordCount;
}
