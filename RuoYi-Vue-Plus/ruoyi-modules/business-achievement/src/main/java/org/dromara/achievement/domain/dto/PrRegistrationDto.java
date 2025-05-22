package org.dromara.achievement.domain.dto;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.achievement.domain.po.PrRegistrationPo;

import java.math.BigDecimal;


/**
 * @Author : Randy Yan
 * @create 2024/11/16 13:24
 * @Description:
 */
@Data
@AutoMapper(target = PrRegistrationPo.class, reverseConvertGenerate = false)
public class PrRegistrationDto implements IClaimableDto{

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

    @Override
    public String getAchTitle() {
        return projectName;
    }

    @Override
    public String getAllAuthors() {
        return leader;
    }
}
