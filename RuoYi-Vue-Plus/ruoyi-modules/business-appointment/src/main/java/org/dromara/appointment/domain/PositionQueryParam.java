package org.dromara.appointment.domain;


import org.dromara.common.mybatis.core.domain.BaseEntity;
import java.util.Date;

public class PositionQueryParam extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /** 岗位名称 */
    private String jobName;

    /** 岗位类型 */
    private String type;

    /** 单位名称 */
    private String department;

    /** 筛选起始日期 */
    private Date startDate;

    /** 筛选截止日期 */
    private Date endDate;

    // Getters and Setters
    public String getJobName() {
        return jobName;
    }

    public void setJobName(String jobName) {
        this.jobName = jobName;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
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
}
