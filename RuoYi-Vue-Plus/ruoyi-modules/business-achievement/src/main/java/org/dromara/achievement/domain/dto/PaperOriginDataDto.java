package org.dromara.achievement.domain.dto;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.achievement.domain.po.PaperOriginDataPo;

/**
 * 论文原始数据 DTO 对象 PaperOriginDataDto
 * <p>
 * 通过 Excel 文件中对应的属性名注解，与 Excel 数据进行映射。
 *
 * @author Randy Yan
 * @date 2024-09-10
 */
@Data
@AutoMapper(target = PaperOriginDataPo.class, reverseConvertGenerate = false)
public class PaperOriginDataDto implements IClaimableDto{

    @ExcelIgnore
    private Long id;

    @ExcelProperty("单位")
    private String unit;

    @ExcelProperty("系部中心")
    private String departmentCenter;

    @ExcelProperty("论文名称")
    private String paperTitle;

    @ExcelProperty("期刊类型")
    private String publicationType;

    @ExcelProperty("所有作者")
    private String authors;

    @ExcelProperty("作者全名")
    private String authorFullNames;

    @ExcelProperty("来源标题") // Source Title
    private String sourceTitle;

    @ExcelProperty("文档类型") // Document Type
    private String documentType;

    @ExcelProperty("地址") // Addresses
    private String addresses;

    @ExcelProperty("所属机构") // Affiliations
    private String affiliations;

    @ExcelProperty("重印地址") // Reprint Addresses
    private String reprintAddresses;

    @ExcelProperty("资助机构") // Funding Orgs
    private String fundingOrgs;

    @ExcelProperty("首选资助名称") // Funding Name Preferred
    private String fundingNamePreferred;

    @ExcelProperty("资助说明") // Funding Text
    private String fundingText;

    @ExcelProperty("WoS核心被引次数") // Times Cited, WoS Core
    private String timesCitedWosCore;

    @ExcelProperty("所有数据库被引次数") // Times Cited, All Databases
    private String timesCitedAllDatabases;

    @ExcelProperty("最近180天使用次数") // 180 Day Usage Count
    private String dayUsageCount;

    @ExcelProperty("自2013年以来使用次数") // Since 2013 Usage Count
    private String sinceUsageCount;

    @ExcelProperty("期刊缩写") // Journal Abbreviation
    private String journalAbbreviation;

    @ExcelProperty("期刊ISO缩写") // Journal ISO Abbreviation
    private String journalIsoAbbreviation;

    @ExcelProperty("出版日期") // Publication Date
    private String publicationDate;

    @ExcelProperty("出版年份") // Publication Year
    private String publicationYear;

    @ExcelProperty("卷号") // Volume
    private String volume;

    @ExcelProperty("关键词") // Keywords
    private String keywords;

    @ExcelProperty("期号") // Issue
    private String issue;

    @ExcelProperty("起始页码") // Start Page
    private String startPage;

    @ExcelProperty("结束页码") // End Page
    private String endPage;

    @ExcelProperty("文章编号") // Article Number
    private String articleNumber;

    @ExcelProperty("数字对象标识符（DOI）") // DOI
    private String doi;

    @ExcelProperty("提前发布日期") // Early Access Date
    private String earlyAccessDate;

    @ExcelProperty("页数") // Number of Pages
    private String numberOfPages;

    @ExcelProperty("导出日期") // Date of Export
    private String dateOfExport;

    @ExcelProperty("唯一WOS标识") // UT (Unique WOS ID)
    private String uniqueWosId;

    @ExcelIgnore
    private String remarks;

    @ExcelIgnore
    private Long file;

    @ExcelIgnore
    private Boolean isEnterpriseCooperation;//是否企业合作

    @ExcelIgnore
    private String authorsJson;

    @ExcelIgnore
    private Integer claimState;

    @Override
    public String getAchTitle() {
        return paperTitle;
    }

    @Override
    public String getAllAuthors() {
        return authors;
    }
}
