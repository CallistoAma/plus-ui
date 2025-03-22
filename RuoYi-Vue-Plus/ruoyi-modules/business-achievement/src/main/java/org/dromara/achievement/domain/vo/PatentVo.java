package org.dromara.achievement.domain.vo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.achievement.domain.po.PatentPo;


@Data
@AutoMapper(target = PatentPo.class)
public class PatentVo{

    private Long id;

    private String publishId;

    private String title;

    private String applicationDate;

    private String pubDate;

    private String tCurrentProposer;

    private String origProposer;

    private String authorFullNames;

    private String authorFullNamesJson;

    private String firstPubDate;

    private String applicationId;

    private String summary;

    private String code;

    private String type;

    private String tutorial;

    private String curFirstProposer;

    private String curFirstProposerAddress;

    private String ipc;

    private String nonPatentReference;

    private Integer nNonPatentReference;

    private String patentCited;

    private Integer nPatentCited;

    private String patentCite;

    private Integer nPatentCite;

    private Integer nCited3year;

    private Integer nCited5year;

    private String legalStatus;

    private String worth;

    private String tOrigProposer;

    private String origProposerNation;

    private String currentProposerNation;

    private String office;

    private String patentOwner; // 专利权人

    private String grantCountryOrRegion; // 授予国家或地区

    private Integer claimState;

    // 新增字段
    private Integer isTransformed; // 是否转化（0：否，1：是）

    private String unit; // 单位

    private String projectName; // 项目名称

    private String projectLeader; // 项目负责人

    private String signingDate; // 签订时间

    private String transformationMethod; // 转化方式

    private Double contractAmount; // 合同金额（万元）

    private String cooperatingUnit; // 合作单位/转化单位

    private String paymentStatus; // 到账情况

    private Double collegeDistribution; // 学院分配（万元）

    private Double groupDistribution; // 课题组分配（万元）

    private String remarks; // 备注


    private Long file;

}
