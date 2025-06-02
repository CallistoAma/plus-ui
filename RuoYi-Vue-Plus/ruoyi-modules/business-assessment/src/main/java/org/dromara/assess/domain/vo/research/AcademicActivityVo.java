package org.dromara.assess.domain.vo.research;

import lombok.Data;
import org.dromara.assess.domain.vo.WorkloadVo;

import java.util.Date;
@Data
public class AcademicActivityVo extends WorkloadVo {
    private String conferenceTitle;
    private String conferenceLevel;
    private String participationType;
    private String organizer;
    private Date date;
    private String location;
    private String reportType;
}
