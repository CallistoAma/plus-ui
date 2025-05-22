package org.dromara.achievement.domain.importdto;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.achievement.domain.po.AwardPo;
import com.alibaba.excel.annotation.ExcelProperty;

/**
 * @Author : Randy Yan
 * @create 2025/4/18 16:06
 * @Description:
 */
@Data
@AutoMapper(target = AwardPo.class, reverseConvertGenerate = false)
public class AwardImportDto {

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
     * 颁奖日期
     */
    @ExcelProperty("颁奖日期")
    private String awardDate;

    /**
     * 奖项类型
     */
    @ExcelProperty("奖项类型")
    private String type;

    /**
     * 奖项类别
     */
    @ExcelProperty("奖项类别")
    private String category;

    /**
     * 奖项等级
     */
    @ExcelProperty("奖项等级")
    private String level;

    /**
     * 所有完成人（用中文顿号隔开）
     */
    @ExcelProperty("所有完成人")
    private String primaryContributors;

    /**
     * 推荐单位
     */
    @ExcelProperty("推荐单位")
    private String recommendOrganization;

    /**
     * 颁奖机构
     */
    @ExcelProperty("颁奖机构")
    private String organization;

    /**
     * 完成单位
     */
    @ExcelProperty("完成单位")
    private String completionUnit;

    /**
     * 申请年度
     */
    @ExcelProperty("申请年度")
    private String applyYear;
}
