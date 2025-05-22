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

    private String type;

    private String patentOwner; // 专利权人

    private String authorFullNames;

    private String authorFullNamesJson;

    private String staUnit;

    private String applyUnit;

    private String applyDate;

    private Integer claimState;

    // 新增字段
    private Integer isTransformed; // 是否转化（0：否，1：是）

    private String unit; // 单位

    private String projectName; // 项目名称

    private String projectLeader; // 项目负责人

    private String  signingDate; // 签订时间

    private String transformationMethod; // 转化方式

    private Double contractAmount; // 合同金额（万元）

    private String cooperatingUnit; // 合作单位/转化单位

    private String paymentStatus; // 到账情况

    private Double collegeDistribution; // 学院分配（万元）

    private Double groupDistribution; // 课题组分配（万元）

    private String remarks; // 备注


    private Long file;

    /** ========== 授权信息扩展字段 ========== */
    private String country;              // 国别
    private String authorizationDate;    // 授权日期
    private String publicationNumber;    // 公开号
    private String applicationNumber;    // 申请号

    /** ========== 软件著作权字段 ========== */
    private String copyrightName;          // 著作权名称
    private String preCopyrightName;       // 著作权名称（预申请）
    private String softwareAbbreviation;   // 软件简称
    private String copyrightStatus;        // 著作权状态（预申请/已登记）
    private String preApplyDate;           // 预申请时间
    private String copyrightOwner;         // 著作权人
    private Boolean hasProxy;              // 是否代理（0 否，1 是）
    private String proxyAgency;            // 代理机构
    private String proxyContact;           // 代理联系人
    private String proxyPhone;             // 代理联系电话
    private String versionNumber;          // 软件版本号
    private String registerCode;           // 登记号
    private String registerDate;           // 登记日期
    private String disciplineCategory;     // 学科门类
    private String firstLevelSubject;      // 一级学科
    private String softwareUnit;           // 所属单位
    private String certificateNumber;      // 证书编号
    private String isFirstUnit;            // 学校署名（第一单位/非第一单位）
    private String developmentForm;        // 开发形式
    private String courseLeader;           // 课题组负责人
    private String contactName;            // 联系人
    private String contactPhone;           // 联系人电话


}
