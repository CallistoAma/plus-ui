package org.dromara.achievement.domain.dto;

import lombok.Data;

import java.util.List;

/**
 * @author Xing
 */
@Data
public class ListAwardDto {

    /**
     * 年份
     */
    private String AwardDate;

    /**
     * 奖项等级
     */
    private String level;

    /**
     * 奖项类型
     */
    private String type;

    /**
     * 项目名称
     */
    private String projectName;

    /**
     * 主要完成人
     */
    private String primaryContributors;

    /**
     * 推荐单位
     */
    private String recommendOrganization;

    private Integer claimState;

}
