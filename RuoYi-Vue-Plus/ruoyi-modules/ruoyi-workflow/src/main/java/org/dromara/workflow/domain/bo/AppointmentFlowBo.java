package org.dromara.workflow.domain.bo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.workflow.domain.AppointmentFlow;

import java.util.Date;

/**
 * 请假业务对象 test_appointmentFlow
 *
 * @author may
 * @date 2023-07-21
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = AppointmentFlow.class, reverseConvertGenerate = false)
public class AppointmentFlowBo extends BaseEntity {

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAppointmentFlowType() {
        return appointmentFlowType;
    }

    public void setAppointmentFlowType(String appointmentFlowType) {
        this.appointmentFlowType = appointmentFlowType;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public Integer getAppointmentFlowDays() {
        return appointmentFlowDays;
    }

    public void setAppointmentFlowDays(Integer appointmentFlowDays) {
        this.appointmentFlowDays = appointmentFlowDays;
    }

    public Integer getStartAppointmentFlowDays() {
        return startAppointmentFlowDays;
    }

    public void setStartAppointmentFlowDays(Integer startAppointmentFlowDays) {
        this.startAppointmentFlowDays = startAppointmentFlowDays;
    }

    public Integer getEndAppointmentFlowDays() {
        return endAppointmentFlowDays;
    }

    public void setEndAppointmentFlowDays(Integer endAppointmentFlowDays) {
        this.endAppointmentFlowDays = endAppointmentFlowDays;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = {EditGroup.class})
    private Long id;

    /**
     * 请假类型
     */
    @NotBlank(message = "请假类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private String appointmentFlowType;

    /**
     * 开始时间
     */
    @NotNull(message = "开始时间不能为空", groups = {AddGroup.class, EditGroup.class})
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date startDate;

    /**
     * 结束时间
     */
    @NotNull(message = "结束时间不能为空", groups = {AddGroup.class, EditGroup.class})
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date endDate;

    /**
     * 请假天数
     */
    private Integer appointmentFlowDays;

    /**
     * 开始时间
     */
    private Integer startAppointmentFlowDays;

    /**
     * 结束时间
     */
    private Integer endAppointmentFlowDays;

    /**
     * 请假原因
     */
    private String remark;

    /**
     * 状态
     */
    private String status;


}
