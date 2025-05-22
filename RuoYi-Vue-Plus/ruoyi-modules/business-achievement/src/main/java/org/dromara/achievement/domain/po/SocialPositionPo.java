package org.dromara.achievement.domain.po;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * @Author : Randy Yan
 * @create 2024/11/16 14:51
 * @Description:
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("ach_social_positions")
public class SocialPositionPo implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId
    private Long id;

    private String unit;

    private String type;

    private String nameCn;

    private String nameEn;

    private String primarySociety;

    private String secondarySociety;

    private String department;

    private String electionTime;

    private String electionTerm;

    private String societyPosition;

    private String journalType;

    private String journalName;

    private String issn;

    private String eissn;

    private String positionEn;

    private String researchDirection;

    private String officialLink;

    private String termStartTime;

    private String termEndTime;

    private Integer claimState;

    private String remarks;
}

