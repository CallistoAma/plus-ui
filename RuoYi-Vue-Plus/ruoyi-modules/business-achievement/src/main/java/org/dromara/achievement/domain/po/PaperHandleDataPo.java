package org.dromara.achievement.domain.po;


import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.OrderBy;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.dromara.achievement.config.BooleanYesNoConverter;
import org.dromara.common.mybatis.core.domain.BaseEntity;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 论文处理数据表
 * @Author Randy Yan
 * @date 2024-09-18
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("ach_paper_handle")
public class PaperHandleDataPo extends BaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    @OrderBy(asc = true, sort = 10)
    // 自增主键
    @ExcelIgnore()
    private Long id;
    // 原始论文 ID
    @ExcelIgnore
    private Long paperId;
    // 作者所在的机构或单位名称
    @ExcelProperty("单位名称")
    private String unit;
    // 作者所在的具体系部或中心名称
    @ExcelProperty("系部中心名称")
    private String departmentCenter;
    // 论文的标题或名称
    @ExcelProperty("论文标题")
    private String paperTitle;
    // 论文发表的期刊或刊物的名称
    @ExcelProperty("刊物名称")
    private String journalName;
    // 期刊的类型，如 SCI、EI、一类核心、二类核心、普通国外、普通国内、会议论文等
    @ExcelProperty("期刊类型")
    private String journalType;
    // 是否在顶级期刊或其子刊上发表
    @ExcelProperty(value = "是否顶刊", converter = BooleanYesNoConverter.class)
    private Boolean isTopJournal;
    // 期刊在 JCR 中的分类，分为 1、2、3、4 类或无分类
    @ExcelProperty("JCR分类")
    private String jcrCategory;
    // 期刊的影响因子
    @ExcelProperty("影响因子")
    private BigDecimal impactFactor;
    // 论文的类型，如论著（article）、综述（review）、会议摘要、病例等
    @ExcelProperty("论文类型")
    private String documentType;
    // 是否由研究生发表
    @ExcelProperty(value = "是否由研究生发表", converter = BooleanYesNoConverter.class)
    private Boolean isGraduatePublished;
    // 论文的第一单位是否为厦门大学
    @ExcelProperty(value = "第一单位是否为厦门大学", converter = BooleanYesNoConverter.class)
    private Boolean isFirstUnitXmu;
    // 第一单位是否包含厦门大学医学院
    @ExcelProperty(value = "第一单位是否包含厦门大学医学院", converter = BooleanYesNoConverter.class)
    private Boolean isFirstUnitXmuMedical;
    // 论文的第一单位内有几个校内共同通讯单位
    @ExcelProperty("第一单位内有几个校内共同通讯单位")
    private Integer firstUnitInternalCorrespondingCount;
    // 是否厦门大学为唯一通讯单位
    @ExcelProperty(value = "是否厦门大学为唯一通讯单位", converter = BooleanYesNoConverter.class)
    private Boolean isXmuOnlyCorrespondingUnit;
    // 是否与境外机构合作
    @ExcelProperty(value = "是否与境外机构合作", converter = BooleanYesNoConverter.class)
    private Boolean isInternationalCollaboration;
    // 论文的第一作者，多个作者用斜线分隔
    @ExcelProperty("第一作者")
    private String firstAuthors;
    // 第一作者的第一单位，多个作者的单位按顺序对应
    @ExcelProperty("第一作者的第一单位")
    private String firstAuthorsUnits;
    // 论文的通讯作者，格式为倒数第一/倒数第二等
    @ExcelProperty("通讯作者")
    private String correspondingAuthors;
    // 通讯作者的第一单位
    @ExcelProperty("通讯作者的第一单位")
    private String correspondingAuthorsUnits;
    // 所有作者的姓名，按文章中的顺序排列
    @ExcelProperty("所有作者")
    private String allAuthors;
    // 论文发表的年度
    @ExcelProperty("发表年度")
    private String publicationYear;
    // 论文发表的月份，用 1、2、3……12 表示
    @ExcelProperty("发表月份")
    private String publicationMonth;
    // 论文所在期刊的卷数
    @ExcelProperty("期刊卷数")
    private String volume;
    // 论文所在期刊的期数
    @ExcelProperty("期刊期数")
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

    @ExcelProperty("是否企业合作")
    private Boolean isEnterpriseCooperation;//是否企业合作

}
