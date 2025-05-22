package org.dromara.achievement.domain.po;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serial;


/**
 * 论文原始数据对象 ach_paper_origin
 * @Author Randy Yan
 * @date 2024-09-10
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("ach_paper_origin")
public class PaperOriginDataPo extends BaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 单位
     */
    private String unit;

    /**
     * 系部中心
     */
    private String departmentCenter;

    /**
     * 论文名称
     */
    private String paperTitle;

    /**
     * Publication Type
     */
    private String publicationType;

    /**
     * Authors
     */
    private String authors;

    /**
     * Author Full Names
     */
    private String authorFullNames;

    /**
     * Source Title
     */
    private String sourceTitle;

    /**
     * Document Type
     */
    private String documentType;

    /**
     * Addresses
     */
    private String addresses;

    /**
     * Affiliations
     */
    private String affiliations;

    /**
     * Reprint Addresses
     */
    private String reprintAddresses;

    /**
     * Funding Organizations
     */
    private String fundingOrgs;

    /**
     * Preferred Funding Name
     */
    private String fundingNamePreferred;

    /**
     * Funding Information
     */
    private String fundingText;

    /**
     * WOS核心引用次数
     */
    private Integer timesCitedWosCore;

    /**
     * 所有数据库引用次数
     */
    private Integer timesCitedAllDatabases;

    /**
     * 180日内使用次数
     */
    private Integer dayUsageCount;

    /**
     * 自2013年来使用次数
     */
    private Integer sinceUsageCount;

    /**
     * 国际标准刊号
     */
    private String issn;

    /**
     * 期刊缩写
     */
    private String journalAbbreviation;

    /**
     * 期刊ISO缩写
     */
    private String journalIsoAbbreviation;

    /**
     * 出版年份
     */
    private Integer publicationYear;

    /**
     * 出版日期
     */
    private String publicationDate;

    /**
     * 卷
     */
    private String volume;
    /**
     * 关键词
     */
    private String keywords;

    /**
     * 期
     */
    private String issue;

    /**
     * 开始页码
     */
    private String startPage;

    /**
     * 结束页码
     */
    private String endPage;

    /**
     * 页数
     */
    private Integer numberOfPages;

    /**
     * 文章编号
     */
    private String articleNumber;

    /**
     * 最早访问日期
     */
    private String earlyAccessDate;

    /**
     * 导出日期
     */
    private String dateOfExport;

    /**
     * 论文唯一标识
     */
    private String doi;

    /**
     * 唯一WOD ID
     */
    private String uniqueWosId;

    /**
     * 备注
     */
    private String remarks;


    private Long file;

     // 认领状态
    private Integer claimState;


    private String authorsJson;

    private Boolean isEnterpriseCooperation;//是否企业合作

}
