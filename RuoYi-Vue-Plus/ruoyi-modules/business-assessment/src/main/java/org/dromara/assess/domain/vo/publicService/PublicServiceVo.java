package org.dromara.assess.domain.vo.publicService;

import lombok.Data;
import org.dromara.assess.domain.vo.WorkloadVo;
@Data
public class PublicServiceVo extends WorkloadVo {
    private String publicServiceContent;
    private String responsibleDept;
}
