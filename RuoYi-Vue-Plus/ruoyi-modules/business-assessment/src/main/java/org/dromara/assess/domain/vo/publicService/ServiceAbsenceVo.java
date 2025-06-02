package org.dromara.assess.domain.vo.publicService;

import lombok.Data;
import org.dromara.assess.domain.vo.WorkloadVo;
@Data
public class ServiceAbsenceVo extends WorkloadVo {
    private String refusedServiceContent;
    private String responsibleDept;
}
