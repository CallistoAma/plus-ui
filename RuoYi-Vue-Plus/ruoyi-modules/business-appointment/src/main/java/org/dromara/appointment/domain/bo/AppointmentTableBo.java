package org.dromara.appointment.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Getter;
import org.dromara.appointment.domain.AppointmentTable;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 聘任表业务对象
 *
 * @author
 * @date 2025-03-24
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = AppointmentTable.class, reverseConvertGenerate = false)
public class AppointmentTableBo extends BaseEntity {

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Integer getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(Integer appointmentId) {
        this.appointmentId = appointmentId;
    }

    /**
     * 聘任表id，主键，自增
     */
    private Integer appointmentId;

    public void setPositionId(Integer positionId) {
        this.positionId = positionId;
    }

    /**
     * 申请的职位id
     */
    @Getter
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
    @Getter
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
}
