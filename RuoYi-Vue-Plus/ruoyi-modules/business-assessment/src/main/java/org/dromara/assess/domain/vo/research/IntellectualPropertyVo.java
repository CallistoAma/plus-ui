package org.dromara.assess.domain.vo.research;

import lombok.Data;
import org.dromara.assess.domain.vo.WorkloadVo;

import java.util.Date;

@Data
public class IntellectualPropertyVo extends WorkloadVo {
    private String patentTitle;
    private String patentType;
    private String patentNumber;
    private Date authorizationDate;
    private String inventor;
    private String inventorRanking;
}
