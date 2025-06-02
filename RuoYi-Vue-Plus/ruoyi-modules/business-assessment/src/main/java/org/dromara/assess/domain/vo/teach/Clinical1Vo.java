package org.dromara.assess.domain.vo.teach;

import lombok.Data;
import org.dromara.assess.domain.vo.WorkloadVo;
@Data
public class Clinical1Vo extends WorkloadVo {
    private String content;
    private Integer studentCount;
    private String studentNames;
    private Integer teachingDurationWeeks;
    private String teachingLocation;
}
