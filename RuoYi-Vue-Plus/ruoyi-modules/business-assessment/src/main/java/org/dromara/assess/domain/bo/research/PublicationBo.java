package org.dromara.assess.domain.bo.research;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.dromara.assess.domain.bo.WorkloadBo;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class PublicationBo extends WorkloadBo {
    private String bookTitle;
    private String publisher;
    private String bookCategory;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @JSONField(format = "yyyy-MM-dd")
    private Date publicationDate;
    private String authorRole;
    private String wordCount;
}
