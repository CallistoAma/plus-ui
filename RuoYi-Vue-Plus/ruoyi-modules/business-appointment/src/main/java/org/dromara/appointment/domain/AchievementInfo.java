package org.dromara.appointment.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 业绩成果实体类
 *
 * @author
 * @date 2025-03-08
 */
@Data
@TableName("achievement_info")
public class AchievementInfo {

    /**
     * id 字段，作为主键，自增整数类型
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 用户 ID
     */
    private Integer userid;

    /**
     * 职位 ID
     */
    private Integer positionid;

    /**
     * 获奖成果，使用 JSON 类型存储相关数据
     */
    @TableField("award_achievements")
    private String award_achievements;

    /**
     * 上面定义的查不到值，必须为驼峰才能查到
     */
    @TableField("award_achievements")
    private String awardAchievements;

    /**
     * 项目课题，使用 JSON 类型存储相关数据
     */
    @TableField("project_topics")
    private String project_topics;

    @TableField("project_topics")
    private String projectTopics;

    /**
     * 论文著作，使用 JSON 类型存储相关数据
     */
    @TableField("papers_works")
    private String papers_works;

    @TableField("papers_works")
    private String papersWorks;

    /**
     * 平台建设，使用 JSON 类型存储相关数据
     */
    @TableField("platform_construction")
    private String platform_construction;

    @TableField("platform_construction")
    private String platformConstruction;

    /**
     * 知识产权，使用 JSON 类型存储相关数据
     */
    @TableField("intellectual_property")
    private String intellectual_property;

    /**
     * 知识产权，使用 JSON 类型存储相关数据
     */
    @TableField("intellectual_property")
    private String intellectualProperty;

    /**
     * 学会任职，使用 JSON 类型存储相关数据
     */
    @TableField("society_positions")
    private String society_positions;

    @TableField("society_positions")
    private String societyPositions;

    /**
     * 重要科研成果，使用 JSON 类型存储相关数据
     */
    private String important_scientific_achievements;

    /**
     * 其他信息，使用 JSON 类型存储相关数据
     */
    private String other_info;

    /**
     * 创建者
     */
    private Long createBy;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新者
     */
    private Long updateBy;

    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 删除标志
     */
    private Integer delFlag;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 扩展 JSON 数据
     */
    @TableField("extJson")
    private String extJson;

    /**
     * 备用字段 1
     */
    private String standby1;

    /**
     * 备用字段 2
     */
    private String standby2;
}
