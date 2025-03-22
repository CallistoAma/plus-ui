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

/**
 * @author Xing
 */
@Data
@AutoMapper(target = AwardPo.class, reverseConvertGenerate = false)
public class AwardDto {

    @ExcelIgnore
    @NotNull(message = "id不能为空", groups = {EditGroup.class})
    private Long id;

    /**
     * 年份
     */
    @ExcelProperty("年份")
    @NotBlank(message = "年份不能为空", groups = {AddGroup.class, EditGroup.class})
    private String awardDate;

    /**
     * 奖项等级
     */
    @ExcelProperty("奖项等级")
    @NotBlank(message = "奖项等级不能为空", groups = {AddGroup.class, EditGroup.class})
    private String level;

    /**
     * 奖项类型
     */
    @ExcelProperty("奖项类型")
    @NotBlank(message = "奖项类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private String type;

    /**
     * 项目编号
     */
    @ExcelProperty("项目编号")
    private String projectCode;

    /**
     * 项目名称
     */
    @ExcelProperty("项目名称")
    private String projectName;

    /**
     * 主要完成人
     */
    @ExcelProperty("所有完成人")
    @NotBlank(message = "所有完成人不能为空", groups = {AddGroup.class, EditGroup.class})
    private String primaryContributors;


    @ExcelIgnore
    private String primaryContributorsJson;

    /**
     * 推荐单位
     */
    @ExcelProperty ("推荐单位")
    private String recommendOrganization;

    @ExcelIgnore
    private Integer claimState;

    @ExcelIgnore
    private Long file;

    @ExcelProperty ("颁奖机构")
    private String organization;

    @ExcelProperty ("完成单位")
    private String completionUnit;

    @ExcelProperty ("类别")
    private String category;

}
