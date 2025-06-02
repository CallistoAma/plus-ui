package org.dromara.assess.domain.bo.publicService;

import lombok.Data;
import org.dromara.assess.domain.bo.WorkloadBo;
@Data
public class PublicServiceBo extends WorkloadBo {
    private String publicServiceContent;
    private String responsibleDept;
}
