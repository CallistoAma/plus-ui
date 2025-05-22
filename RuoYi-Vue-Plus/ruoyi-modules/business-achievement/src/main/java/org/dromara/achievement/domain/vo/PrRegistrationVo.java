package org.dromara.achievement.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.achievement.domain.po.PrRegistrationPo;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @Author : Randy Yan
 * @create 2024/11/16 13:25
 * @Description:
 */
@Data
@AutoMapper(target = PrRegistrationPo.class)
public class PrRegistrationVo {
    @ExcelIgnore
    private Long id;

    @ExcelProperty("单位")
    private String unit;

    @ExcelProperty("所属系部")
    private String departmentName;

    @ExcelProperty("项目来源")
    private String projectSource;

    @ExcelProperty("项目类别")
    private String projectCategory;

    @ExcelProperty("项目编号")
    private String projectNumber;

    @ExcelProperty("负责人")
    private String leader;

    @ExcelProperty("项目名称")
    private String projectName;

    @ExcelProperty("资助经费（万元）")
    private Double funding;

    @ExcelProperty("开始时间")
    private String startDate;

    @ExcelProperty("结束时间")
    private String endDate;

    @ExcelProperty("牵头单位")
    private String leadingUnit;

    @ExcelProperty("合作单位")
    private String cooperatingUnit;

    @ExcelProperty("项目状态")
    private String projectStatus;

    @ExcelProperty("外拨经费")
    private BigDecimal externalFund;

    @ExcelProperty("备注")
    private String remarks;

    @ExcelProperty(value="认领状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "ach_claim_status")
    private Integer claimState;

}
