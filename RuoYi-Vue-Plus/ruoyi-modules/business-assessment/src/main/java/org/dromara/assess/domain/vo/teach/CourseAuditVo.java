package org.dromara.assess.domain.vo.teach;

import lombok.Data;
import org.dromara.assess.domain.vo.WorkloadVo;
@Data
public class CourseAuditVo extends WorkloadVo {
    private String courseNameAttended;
    private Integer semesterWeeks;
    private Integer classHours;
    private String verifier;
}
