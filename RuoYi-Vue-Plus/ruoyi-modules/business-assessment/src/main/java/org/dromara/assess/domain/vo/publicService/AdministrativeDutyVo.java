package org.dromara.assess.domain.vo.publicService;

import lombok.Data;
import org.dromara.assess.domain.vo.WorkloadVo;

@Data
public class AdministrativeDutyVo extends WorkloadVo {
    private String additionalPosition;
    private String dutyDescription;
    private String dutyDuration;
}
