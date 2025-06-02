package org.dromara.assess.domain.bo.teachingAch;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.dromara.assess.domain.bo.WorkloadBo;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class TeachingAchievementBo extends WorkloadBo {
    private String achievementTitle;
    private String applicationLevel;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @JSONField(format = "yyyy-MM-dd")
    private Date applicationDate;
    private BigDecimal applicationWorkload;
    private String awardedLevel;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @JSONField(format = "yyyy-MM-dd")
    private Date awardDate;
    private BigDecimal awardWorkload;
}
