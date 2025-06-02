package org.dromara.assess.domain.bo.platformAndProgram;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.dromara.assess.domain.bo.WorkloadBo;

import java.util.Date;
@Data
public class TalentProgramBo extends WorkloadBo {
    private String talentProgramName;
    private String level;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @JSONField(format = "yyyy-MM-dd")
    private Date selectionDate;
}
