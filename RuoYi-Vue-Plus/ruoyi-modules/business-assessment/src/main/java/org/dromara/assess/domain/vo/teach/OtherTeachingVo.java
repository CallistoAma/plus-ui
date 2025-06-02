package org.dromara.assess.domain.vo.teach;

import lombok.Data;
import org.dromara.assess.domain.vo.WorkloadVo;
@Data
public class OtherTeachingVo extends WorkloadVo {
    private String teachingPreparation;
    private String activityTime;
    private String participants;
}
