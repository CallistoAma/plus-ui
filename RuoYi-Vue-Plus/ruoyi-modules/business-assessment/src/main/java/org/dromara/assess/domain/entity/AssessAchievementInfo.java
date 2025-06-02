package org.dromara.assess.domain.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;

/**
 * 考核成果填写单 assess_achievement_info
 *
 * @author
 * @date 2025-03-03
 */
@Data
@TableName("assess_achievement_info")
public class AssessAchievementInfo {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 序号
     */
    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    /**
     * 考核id
     */
    private Long assessId;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 获奖成果
     */
    private String awardAchievements;

    /**
     * 项目课题
     */
    private String projectTopics;

    /**
     * 论文著作
     */
    private String papersWorks;

    /**
     * 平台建设
     */
    private String platformConstruction;

    /**
     * 知识产权
     */
    private String intellectualProperty;

    /**
     * 学会任职
     */
    private String societyPositions;

    /**
     * 重要科研成果
     */
    private String importantScientificAchievements;



    /**
     * 删除标志
     */
    private Long delFlag;


}
