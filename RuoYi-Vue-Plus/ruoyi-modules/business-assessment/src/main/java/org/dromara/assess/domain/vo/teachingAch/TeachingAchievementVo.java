package org.dromara.assess.domain.vo.teachingAch;

import lombok.Data;
import org.dromara.assess.domain.vo.WorkloadVo;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class TeachingAchievementVo extends WorkloadVo {
    private String achievementTitle;
    private String applicationLevel;
    private Date applicationDate;
    private BigDecimal applicationWorkload;
    private String awardedLevel;
    private Date awardDate;
    private BigDecimal awardWorkload;
}
