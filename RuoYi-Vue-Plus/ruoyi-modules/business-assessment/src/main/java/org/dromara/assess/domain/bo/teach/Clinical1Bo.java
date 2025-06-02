package org.dromara.assess.domain.bo.teach;

import lombok.Data;
import org.dromara.assess.domain.bo.WorkloadBo;
@Data
public class Clinical1Bo extends WorkloadBo {
    private String content;
    private Integer studentCount;
    private String studentNames;
    private Integer teachingDurationWeeks;
    private String teachingLocation;
}
