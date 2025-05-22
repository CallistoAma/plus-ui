package org.dromara.appointment.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.Getter;

import java.util.Date;

/**
 * 聘任表实体类
 *
 * @author
 * @date 2025-03-24
 */
@Data
@TableName("appointment_table")
public class AppointmentTable {

    public void setAppointmentId(Integer appointmentId) {
        this.appointmentId = appointmentId;
    }

    public void setPositionId(Integer positionId) {
        this.positionId = positionId;
    }

    /**
     * 聘任表id，主键，自增
     */
    @Getter
    @TableId(type = IdType.AUTO)
    private Integer appointmentId;
    /**
     * 申请的职位id
     */
    private Integer positionId;
    private String positionName;
    /**
     * 聘任类型
     */
    private String appointmentType;
    private String positionmentType;
    /**
     * 用户id
     */
    private Long userId;
    private String userName;
    /**
     * 教学工作量id
     */
    private Integer teachingWorkloadId;
    /**
     * 成果表id
     */
    private Integer achievementId;
    /**
     * 自我评价表id
     */
    private Integer selfEvaluationId;
    /**
     * 申请人承诺表id
     */
    private Integer applicantCommitmentId;
    /**
     * 医院资格审核表id
     */
    private Integer hospitalQualificationReviewId;
    /**
     * 教务审核表id
     */
    private Integer teachingAffairsReviewId;
    /**
     * 医院推荐表id
     */
    private Integer hospitalRecommendationId;
    private Integer status;
    private Integer standby1;
    private String standby2;
    /**
     * 预留字段，使用 JSON 类型
     */
    private String reservedField;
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
