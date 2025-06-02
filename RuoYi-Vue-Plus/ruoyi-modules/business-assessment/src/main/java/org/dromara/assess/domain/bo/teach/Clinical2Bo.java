package org.dromara.assess.domain.bo.teach;

import lombok.Data;
import org.dromara.assess.domain.bo.WorkloadBo;
@Data
public class Clinical2Bo extends WorkloadBo {
    private String content;
    private Integer workDurationHalfdays;
    private String workLocationDept;
}
