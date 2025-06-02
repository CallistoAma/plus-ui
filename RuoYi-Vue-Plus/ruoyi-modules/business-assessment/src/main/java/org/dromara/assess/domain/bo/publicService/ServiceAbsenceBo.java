package org.dromara.assess.domain.bo.publicService;

import lombok.Data;
import org.dromara.assess.domain.bo.WorkloadBo;
@Data
public class ServiceAbsenceBo extends WorkloadBo {
    private String refusedServiceContent;
    private String responsibleDept;
}
