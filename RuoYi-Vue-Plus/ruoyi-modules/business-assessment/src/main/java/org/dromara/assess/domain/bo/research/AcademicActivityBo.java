package org.dromara.assess.domain.bo.research;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.dromara.assess.domain.bo.WorkloadBo;

import java.util.Date;
@Data
public class AcademicActivityBo extends WorkloadBo {
    private String conferenceTitle;
    private String conferenceLevel;
    private String participationType;
    private String organizer;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @JSONField(format = "yyyy-MM-dd")
    private Date date;
    private String location;
    private String reportType;
}
