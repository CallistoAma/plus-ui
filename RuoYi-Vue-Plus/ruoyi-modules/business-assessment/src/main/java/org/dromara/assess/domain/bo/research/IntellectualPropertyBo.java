package org.dromara.assess.domain.bo.research;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.dromara.assess.domain.bo.WorkloadBo;

import java.util.Date;

@Data
public class IntellectualPropertyBo extends WorkloadBo {
    private String patentTitle;
    private String patentType;
    private String patentNumber;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @JSONField(format = "yyyy-MM-dd")
    private Date authorizationDate;
    private String inventor;
    private String inventorRanking;
}
