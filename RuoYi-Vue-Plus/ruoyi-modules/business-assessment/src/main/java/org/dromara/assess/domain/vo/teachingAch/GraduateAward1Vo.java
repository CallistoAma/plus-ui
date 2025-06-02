package org.dromara.assess.domain.vo.teachingAch;

import lombok.Data;
import org.dromara.assess.domain.vo.WorkloadVo;

import java.util.Date;

@Data
public class GraduateAward1Vo extends WorkloadVo {
    private String thesisTitle;
    private String studentName;
    private String awardTitle;
    private Date awardDate;
}
