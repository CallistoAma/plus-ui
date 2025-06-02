package org.dromara.assess.domain.bo.teach;

import io.swagger.v3.oas.models.security.SecurityScheme;
import lombok.Data;
import org.dromara.assess.domain.bo.WorkloadBo;
@Data
public class SupervisionBo extends WorkloadBo {
    private String undergraduateThesisGuide;
    private Integer studentCount;
    private String studentNames;
}
