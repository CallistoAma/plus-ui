package org.dromara.assess.domain.vo.teachingAch;

import lombok.Data;
import org.dromara.assess.domain.vo.WorkloadVo;

import java.util.Date;

@Data
public class HonorsVo extends WorkloadVo {
    private String honorTitle;
    private String honorLevel;
    private Date selectionDate;
}
