package org.dromara.achievement.domain.po;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

/**
 * @Author : Randy Yan
 * @create 2024/11/16 13:22
 * @Description: 项目登记信息Po
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("ach_pr_registration")
public class PrRegistrationPo {
    private Long id;
    private String unit;
    private String departmentName;
    private String projectSource;
    private String projectCategory;
    private String projectNumber;
    private String leader;
    private String projectName;
    private Double funding;
    private String startDate;
    private String endDate;
    private String leadingUnit;
    private String cooperatingUnit;
    private String projectStatus;
    private BigDecimal externalFund;
    private Integer claimState;
    private String remarks;
}
