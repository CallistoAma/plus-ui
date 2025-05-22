package org.dromara.achievement.domain.dto;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.dromara.achievement.domain.po.AwardPo;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;

/**
 * @author Xing
 */
@Data
@AutoMapper(target = AwardPo.class, reverseConvertGenerate = false)
public class AwardDto implements IClaimableDto{

    @ExcelIgnore
    @NotNull(message = "id不能为空", groups = {EditGroup.class})
    private Long id;
    /**
     * 项目名称
     */
    @ExcelProperty("项目名称")
    private String projectName;
    /**
     * 项目编号
     */
    @ExcelProperty("项目编号")
    private String projectCode;

    /**
     * 年份
     */
    @ExcelProperty("颁奖日期")
    private String awardDate;

    /**
     * 奖项类型
     */
    @ExcelProperty("奖项类型")
    private String type;


    @ExcelProperty ("奖项类别")
    private String category;
    /**
     * 奖项等级
     */
    @ExcelProperty("奖项等级")
    private String level;
    /**
     * 主要完成人
     */
    @ExcelProperty("所有完成人")
    private String primaryContributors;

    @ExcelIgnore
    private String primaryContributorsJson;
    /**
     * 推荐单位
     */
    @ExcelProperty ("推荐单位")
    private String recommendOrganization;

    @ExcelProperty ("颁奖机构")
    private String organization;

    @ExcelProperty ("完成单位")
    private String completionUnit;


    @ExcelProperty ("申请年度")
    private String applyYear;


    @ExcelProperty(value="认领状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "ach_claim_status")
    private Integer claimState;

    @ExcelIgnore
    private Long file;


    @Override
    public String getAchTitle() {
        return projectName;
    }

    @Override
    public String getAllAuthors() {
        return primaryContributors;
    }
}
