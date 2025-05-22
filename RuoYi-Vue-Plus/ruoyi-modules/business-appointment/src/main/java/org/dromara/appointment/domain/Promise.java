package org.dromara.appointment.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 申请承诺实体类
 *
 * @author
 * @date 2025-03-08
 */
@Data
@TableName("promise")
public class Promise {

    /**
     * 自增主键，用于唯一标识每条记录
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 用户id
     */
    private Integer userid;

    /**
     * 职位id
     */
    private Integer positionid;

    /**
     * 申请人姓名，最长 255 个字符
     */
    private String applicant;

    /**
     * 申请的职称，最长 255 个字符
     */
    @TableField("appliedTitle")
    private String appliedTitle;

    /**
     * 申请的学科，最长 255 个字符
     */
    @TableField("appliedSubject")
    private String appliedSubject;

    /**
     * 是否接受较低职称，使用布尔类型存储
     */
    @TableField("canAcceptLowerTitle")
    private Boolean canAcceptLowerTitle;

    /**
     * 申请人签名，最长 255 个字符
     */
    @TableField("applicantSignature")
    private String applicantSignature;

    /**
     * 申请日期，使用日期类型存储
     */
    @TableField("applicationDate")
    private Date applicationDate;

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
     * 备用字段1
     */
    private String standby1;

    /**
     * 备用字段2
     */
    private String standby2;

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
