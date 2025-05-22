package org.dromara.assess.domain;


import com.alibaba.fastjson.JSON;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.util.List;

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
