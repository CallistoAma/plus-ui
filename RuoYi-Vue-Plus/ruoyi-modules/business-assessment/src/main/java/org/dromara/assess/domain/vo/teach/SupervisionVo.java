package org.dromara.assess.domain.vo.teach;

import lombok.Data;
import org.dromara.assess.domain.vo.WorkloadVo;
@Data
public class SupervisionVo extends WorkloadVo {
    private String undergraduateThesisGuide;
    private Integer studentCount;
    private String studentNames;
}
