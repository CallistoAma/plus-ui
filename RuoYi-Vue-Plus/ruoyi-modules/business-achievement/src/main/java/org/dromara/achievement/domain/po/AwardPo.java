package org.dromara.achievement.domain.po;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * @author Xing
 */
@Data
@TableName("ach_award")
public class AwardPo {

    @TableId(value = "id")
    private Long id;

    /**
     * 年份
     */
    private String awardDate;

    /**
     * 奖项等级
     */
    private String level;

    /**
     * 奖项类型
     */
    private String type;

    /**
     * 项目编号
     */
    private String projectCode;

    /**
     * 项目名称
     */
    private String projectName;

    /**
     * 主要完成人
     */
    private String primaryContributors;

    private String primaryContributorsJson;

    /**
     * 项目负责人
     */
    private String recommendOrganization;

    private String applyYear;

    private Integer claimState;


    private Long file;

    private String organization;

    private String completionUnit;

    private String category;

}
