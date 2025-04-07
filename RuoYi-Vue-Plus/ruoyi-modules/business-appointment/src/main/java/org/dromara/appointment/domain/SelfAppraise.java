package org.dromara.appointment.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 自我评估实体类
 *
 * @author
 * @date 2025-03-08
 */
@Data
@TableName("self_appraise")
public class SelfAppraise {
    /**
     * 自增主键，用于唯一标识每条记录
     */
    @TableId(type = IdType.AUTO, value = "id")
    private Integer id;

    /**
     * 用户id
     */
    @TableField("userid")
    private Integer userid;

    /**
     * 职位id
     */
    @TableField("positionid")
    private Integer positionid;

    /**
     * 思想政治与师德师风情况，使用 TEXT 类型可存储较长文本
     */
    @TableField("politicalAndEducation")
    private String politicalAndEducation;

    /**
     * 学术水平与业务能力情况，使用 TEXT 类型可存储较长文本
     */
    @TableField("academicExpertise")
    private String academicExpertise;

    /**
     * 研究计划情况，使用 TEXT 类型可存储较长文本
     */
    @TableField("researchPlan")
    private String researchPlan;

    /**
     * 预期目标情况，使用 TEXT 类型可存储较长文本
     */
    @TableField("expectedGoals")
    private String expectedGoals;

    /**
     * 状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 扩展 JSON 数据
     */
    @TableField("extJson")
    private String extJson;

    /**
     * 备用字段1
     */
    @TableField("standby1")
    private String standby1;

    /**
     * 创建者
     */
    @TableField("createBy")
    private Long createBy;

    /**
     * 创建时间
     */
    @TableField("createTime")
    private Date createTime;

    /**
     * 更新者
     */
    @TableField("updateBy")
    private Long updateBy;

    /**
     * 更新时间
     */
    @TableField("updateTime")
    private Date updateTime;

    /**
     * 删除标志
     */
    @TableField("delFlag")
    private Integer delFlag;
}
