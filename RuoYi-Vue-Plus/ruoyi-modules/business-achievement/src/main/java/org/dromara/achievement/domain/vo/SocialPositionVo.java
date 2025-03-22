package org.dromara.achievement.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.achievement.domain.po.SocialPositionPo;

import java.util.Date;

/**
 * @Author : Randy Yan
 * @create 2024/11/16 14:54
 * @Description:
 */
@Data
@AutoMapper(target = SocialPositionPo.class)
public class SocialPositionVo {

    @ExcelIgnore
    private Long id;

    @ExcelProperty("单位")
    private String unit;

    @ExcelProperty("类型")
    private String type;

    @ExcelProperty("姓名（中文）")
    private String nameCn;

    @ExcelProperty("姓名（英文）")
    private String nameEn;

    @ExcelProperty("一级学会")
    private String primarySociety;

    @ExcelProperty("二级学会")
    private String secondarySociety;

    @ExcelProperty("所在系部/科室")
    private String department;

    @ExcelProperty("当选时间")
    private String electionTime;

    @ExcelProperty("当选届次")
    private String electionTerm;

    @ExcelProperty("学会职务")
    private String societyPosition;

    @ExcelProperty("期刊类型")
    private String journalType;

    @ExcelProperty("期刊英文名称")
    private String journalName;

    @ExcelProperty("ISSN")
    private String issn;

    @ExcelProperty("eISSN")
    private String eissn;

    @ExcelProperty("专家姓名（中文）")
    private String expertNameCn;

    @ExcelProperty("专家姓名（英文）")
    private String expertNameEn;

    @ExcelProperty("职位（英文）")
    private String positionEn;

    @ExcelProperty("研究方向")
    private String researchDirection;

    @ExcelProperty("期刊官网编委会任职链接")
    private String officialLink;

    @ExcelProperty("任职时间")
    private String termTime;

    @ExcelProperty("备注")
    private String remarks;
}

