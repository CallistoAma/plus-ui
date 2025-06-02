package org.dromara.assess.domain.vo.platformAndProgram;

import lombok.Data;
import org.dromara.assess.domain.vo.WorkloadVo;

import java.util.Date;
@Data
public class TalentProgramVo extends WorkloadVo {
    private String talentProgramName;
    private String level;
    private Date selectionDate;
}
