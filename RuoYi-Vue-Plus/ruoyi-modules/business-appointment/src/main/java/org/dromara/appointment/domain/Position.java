//package org.dromara.appointment.domain;
//
//import org.dromara.common.mybatis.core.domain.BaseEntity;
//import java.util.Date;
//
//public class Position extends BaseEntity {
//    private static final long serialVersionUID = 1L;
//
//    /** 职位 id */
//    private Integer positionId;
//
//    /** 单位名称 */
//    private String unitName;
//
//    /** 岗位类别 */
//    private String jobCategory;
//
//    /** 岗位名称 */
//    private String jobName;
//
//    /** 依托的人才计划 */
//    private String talentProgram;
//
//    /** 设岗学科 */
//    private String discipline;
//
//    /** 联系人 */
//    private String contactPerson;
//
//    /** 联系方式 */
//    private String contactInfo;
//
//    /** 创建时间 */
//    private Date creationTime;
//
//    /** 截止时间 */
//    private Date deadline;
//
//    /** 岗位要求 */
//    private String jobRequirements;
//
//    // Getters and Setters
//    public Integer getPositionId() {
//        return positionId;
//    }
//
//    public void setPositionId(Integer positionId) {
//        this.positionId = positionId;
//    }
//
//    public String getUnitName() {
//        return unitName;
//    }
//
//    public void setUnitName(String unitName) {
//        this.unitName = unitName;
//    }
//
//    public String getJobCategory() {
//        return jobCategory;
//    }
//
//    public void setJobCategory(String jobCategory) {
//        this.jobCategory = jobCategory;
//    }
//
//    public String getJobName() {
//        return jobName;
//    }
//
//    public void setJobName(String jobName) {
//        this.jobName = jobName;
//    }
//
//    public String getTalentProgram() {
//        return talentProgram;
//    }
//
//    public void setTalentProgram(String talentProgram) {
//        this.talentProgram = talentProgram;
//    }
//
//    public String getDiscipline() {
//        return discipline;
//    }
//
//    public void setDiscipline(String discipline) {
//        this.discipline = discipline;
//    }
//
//    public String getContactPerson() {
//        return contactPerson;
//    }
//
//    public void setContactPerson(String contactPerson) {
//        this.contactPerson = contactPerson;
//    }
//
//    public String getContactInfo() {
//        return contactInfo;
//    }
//
//    public void setContactInfo(String contactInfo) {
//        this.contactInfo = contactInfo;
//    }
//
//    public Date getCreationTime() {
//        return creationTime;
//    }
//
//    public void setCreationTime(Date creationTime) {
//        this.creationTime = creationTime;
//    }
//
//    public Date getDeadline() {
//        return deadline;
//    }
//
//    public void setDeadline(Date deadline) {
//        this.deadline = deadline;
//    }
//
//    public String getJobRequirements() {
//        return jobRequirements;
//    }
//
//    public void setJobRequirements(String jobRequirements) {
//        this.jobRequirements = jobRequirements;
//    }
//}
package org.dromara.appointment.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 预约岗位实体类
 *
 * @author YourName
 * @date 2025-02-15
 */
@Data
@TableName("appointment_positions")
public class Position {

    /**
     * 岗位id，自增主键
     */
    @TableId(type = IdType.AUTO)
    private Integer positionId;

    /**
     * 单位名称，最大长度 255，不允许为空
     */
    private String unitName;

    /**
     * 岗位类别，最大长度 255
     */
    private String jobCategory;

    /**
     * 岗位名称，最大长度 255，不允许为空
     */
    private String jobName;

    private Integer positionName;

    /**
     * 部门id
     */
    private Long deptId;

    /**
     * 依托的人才计划，最大长度 255
     */
    private String talentProgram;

    /**
     * 设岗学科，最大长度 255
     */
    private String discipline;

    /**
     * 联系人，最大长度 255
     */
    private String contactPerson;

    /**
     * 联系方式，最大长度 255
     */
    private String contactInfo;

    /**
     * 创建时间，默认为当前时间戳
     */
    private Date creationTime;

    /**
     * 截止时间
     */
    private Date deadline;

    /**
     * 岗位要求，使用 TEXT 类型存储较长的文本内容
     */
    private String jobRequirements;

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
}
