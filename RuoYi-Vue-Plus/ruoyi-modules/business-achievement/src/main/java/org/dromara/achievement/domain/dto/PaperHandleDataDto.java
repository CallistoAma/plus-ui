package org.dromara.achievement.domain.dto;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.achievement.domain.po.PaperHandleDataPo;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;

import java.math.BigDecimal;

/**
 * 收录论文详情表
 */
@Data
@AutoMapper(target = PaperHandleDataPo.class)
public class PaperHandleDataDto {

    // 自增主键
    @ExcelIgnore
    private Long id;

    // 论文原始数据ID
    @ExcelIgnore
    private Long paperId;
    // 作者所在的机构或单位名称
    @ExcelProperty("单位")
    private String unit;
    // 作者所在的具体系部或中心名称
    @ExcelProperty("系部中心")
    private String departmentCenter;
    // 论文的标题或名称
    @ExcelProperty("论文名称")
    private String paperTitle;

    // 论文发表的期刊或刊物的名称
    @ExcelProperty("期刊名称")
    private String journalName;
    // 期刊的类型，如 SCI、EI、一类核心、二类核心、普通国外、普通国内、会议论文等
    @ExcelProperty("期刊类型")
    private String journalType;
    // 是否在顶级期刊或其子刊上发表
    @ExcelProperty(value= "是否顶级期刊", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "ach_is_top_journal")
    private Boolean isTopJournal;
    // 期刊在 JCR 中的分类，分为 1、2、3、4 类或无分类
    @ExcelProperty("JCR分区")
    private String jcrCategory;
    // 期刊的影响因子
    @ExcelProperty("影响因子")
    private BigDecimal impactFactor;
    // 论文的类型，如论著（article）、综述（review）、会议摘要、病例等
    @ExcelProperty("论文类型")
    private String documentType;
    // 是否由研究生发表
    @ExcelProperty(value = "是否研究生发表", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "ach_is_graduate_published")
    private Boolean isGraduatePublished;
    // 论文的第一单位是否为本单位
    @ExcelProperty(value = "第一单位是否厦门大学", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "ach_is_xmu_first_unit")
    private Boolean isFirstUnitXmu;
    // 第一单位是否包含本单位医学院
    @ExcelProperty(value = "第一单位是否包含厦门大学医学院", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "ach_is_xmu_medical_first_unit")
    private Boolean isFirstUnitXmuMedical;
    // 论文的第一单位内有几个校内共同通讯单位
    @ExcelProperty("第一单位内校内共同通讯单位数")
    private Integer firstUnitInternalCorrespondingCount;
    // 是否本单位为唯一通讯单位
    @ExcelProperty(value = "是否厦门大学唯一通讯单位", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "ach_is_xmu_only_corresponding_unit")
    private Boolean isXmuOnlyCorrespondingUnit;

    // 是否与境外机构合作
    @ExcelProperty(value = "是否国际合作", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "ach_is_international_collaboration")
    private Boolean isInternationalCollaboration;

    @ExcelProperty(value = "是否企业合作", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "ach_is_enterprise_collaboration")
    private Boolean isEnterpriseCooperation;//是否企业合作

    // 论文的第一作者，多个作者用斜线分隔
    @ExcelProperty("第一作者")
    private String firstAuthors;
    // 第一作者的第一单位，多个作者的单位按顺序对应
    @ExcelProperty("第一作者第一单位")
    private String firstAuthorsUnits;
    // 论文的通讯作者，格式为倒数第一/倒数第二等
    @ExcelProperty("通讯作者")
    private String correspondingAuthors;
    // 通讯作者的第一单位
    @ExcelProperty("通讯作者第一单位")
    private String correspondingAuthorsUnits;
    // 所有作者的姓名，按文章中的顺序排列
    @ExcelProperty("所有作者")
    private String allAuthors;
    // 论文发表的年度
    @ExcelProperty("发表年份")
    private String publicationYear;
    // 论文发表的月份，用 1、2、3……12 表示
    @ExcelProperty("发表月份")
    private String publicationMonth;
    // 论文所在期刊的卷数
    @ExcelProperty("卷")
    private String volume;
    // 论文所在期刊的期数
    @ExcelProperty("期")
    private String issue;
    // 论文的起始页码
    @ExcelProperty("起始页码")
    private String startPage;
    // 论文的结束页码
    @ExcelProperty("结束页码")
    private String endPage;
    // 论文的唯一标识 DOI
    @ExcelProperty("DOI")
    private String doi;
    // Web of Science 的编号
    @ExcelProperty("WOS")
    private String wos;
    // 期刊的国际标准刊号
    @ExcelProperty("ISSN")
    private String issn;

    // 其他备注信息
    @ExcelProperty("备注")
    private String remarks;

    @ExcelIgnore
    private String authorsJson;

    @ExcelIgnore
    private Long file;


    //查询条件
    @ExcelIgnore
    private String[] authorCategory;
    @ExcelIgnore
    private String authorName;
    @ExcelIgnore
    private Double impactFactorMin;
    @ExcelIgnore
    private Double impactFactorMax;

}
