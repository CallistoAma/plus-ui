package org.dromara.assess.domain.bo.teach;

import lombok.Data;
import org.dromara.assess.domain.bo.WorkloadBo;
@Data
public class CourseAuditBo extends WorkloadBo {
    private String courseNameAttended;
    private String semesterWeeks;
    private Integer classHours;
    private String verifier;
}
