package org.dromara.achievement.domain.vo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.achievement.domain.po.PaperHandleDataPo;

import java.math.BigDecimal;

/**
 * 收录论文详情表
 */
@Data
@AutoMapper(target = PaperHandleDataPo.class)
public class PaperHandleDataVo {
    // 自增主键
    private Long id;
    // 论文原始数据ID
    private Long paperId;
    // 作者所在的机构或单位名称
    private String unit;
    // 作者所在的具体系部或中心名称
    private String departmentCenter;
    // 论文的标题或名称
    private String paperTitle;
    // 论文发表的期刊或刊物的名称
    private String journalName;
    // 期刊的类型，如 SCI、EI、一类核心、二类核心、普通国外、普通国内、会议论文等
    private String journalType;
    // 是否在顶级期刊或其子刊上发表
    private Boolean isTopJournal;
    // 期刊在 JCR 中的分类，分为 1、2、3、4 类或无分类
    private String jcrCategory;
    // 期刊的影响因子
    private BigDecimal impactFactor;
    // 论文的类型，如论著（article）、综述（review）、会议摘要、病例等
    private String documentType;
    // 是否由研究生发表
    private Boolean isGraduatePublished;
    // 论文的第一单位是否为厦门大学
    private Boolean isFirstUnitXmu;
    // 第一单位是否包含厦门大学医学院
    private Boolean isFirstUnitXmuMedical;
    // 论文的第一单位内有几个校内共同通讯单位
    private Integer firstUnitInternalCorrespondingCount;
    // 是否厦门大学为唯一通讯单位
    private Boolean isXmuOnlyCorrespondingUnit;
    // 是否与境外机构合作
    private Boolean isInternationalCollaboration;
    // 论文的第一作者，多个作者用斜线分隔
    private String firstAuthors;
    // 第一作者的第一单位，多个作者的单位按顺序对应
    private String firstAuthorsUnits;
    // 论文的通讯作者，格式为倒数第一/倒数第二等
    private String correspondingAuthors;
    // 通讯作者的第一单位
    private String correspondingAuthorsUnits;
    // 所有作者的姓名，按文章中的顺序排列
    private String allAuthors;
    // 论文发表的年度
    private String publicationYear;
    // 论文发表的月份，用 1、2、3……12 表示
    private String publicationMonth;
    // 论文所在期刊的卷数
    private String volume;
    // 论文所在期刊的期数
    private String issue;
    // 论文的起始页码
    private String startPage;
    // 论文的结束页码
    private String endPage;
    // 论文的唯一标识 DOI
    private String doi;
    // Web of Science 的编号
    private String wos;
    // 期刊的国际标准刊号
    private String issn;

    // 其他备注信息
    private String remarks;

    private String status;

    private String authorsJson;

    private Long file;

    private Boolean isEnterpriseCooperation;//是否企业合作



}
