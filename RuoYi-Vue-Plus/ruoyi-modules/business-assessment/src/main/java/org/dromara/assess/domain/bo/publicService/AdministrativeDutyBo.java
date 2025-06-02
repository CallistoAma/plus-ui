package org.dromara.assess.domain.bo.publicService;

import lombok.Data;
import org.dromara.assess.domain.bo.WorkloadBo;

import java.util.Date;
@Data
public class AdministrativeDutyBo extends WorkloadBo {
    private String additionalPosition;
    private String dutyDescription;
    private String dutyDuration;
}
