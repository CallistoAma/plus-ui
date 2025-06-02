package org.dromara.assess.domain.vo.teach;

import lombok.Data;
import org.dromara.assess.domain.vo.WorkloadVo;
@Data
public class Clinical2Vo extends WorkloadVo {
    private String content;
    private Integer workDurationHalfdays;
    private String workLocationDept;
}
