package org.dromara.achievement.domain.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * @author Xing
 */
@Data
public class AwardVo {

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
     * 起草人
     */
    private String recommendOrganization;

    private String applyYear;



    private Integer claimState;


    private Long file;

    private String organization;

    private String completionUnit;

    private String category;

}
