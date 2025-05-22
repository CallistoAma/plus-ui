package org.dromara.achievement.domain.dto;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.dromara.achievement.domain.po.PatentPo;
import org.dromara.achievement.enums.PatentType;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;

/**
 * 专利 DTO 类
 *
 * @author Randy Yan
 */
@Data
@AutoMapper(target = PatentPo.class, reverseConvertGenerate = false)
public class PatentDto implements IClaimableDto{

    @ExcelIgnore
    @NotNull(message = "id不能为空", groups = {EditGroup.class})
    private Long id;


    /**
     * 专利标题
     */
    @ExcelProperty("专利名称")
    private String title;

    /**
     * 申请日期
     */
    @ExcelProperty("申请日期")
    private String applicationDate;

    /**
     * 专利类型
     */
    @ExcelProperty("专利类型")
    private String type;

    @ExcelProperty("专利授权日期")
    private String applyDate;
    /**
     * 专利号
     */
    @ExcelProperty("专利号")
    private String publishId;

    /**
     * 发明人
     */
    @ExcelProperty("发明人")
    private String authorFullNames;

    @ExcelIgnore
    private String authorFullNamesJson;


    @ExcelProperty("专利权人")
    private String patentOwner; // 专利权人



    @ExcelProperty("申请单位")
    private String applyUnit;


    @ExcelProperty("统计单位")
    private String staUnit;
    /**
     * 认领状态
     */
    @ExcelProperty(value="认领状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "ach_claim_status")
    private Integer claimState;

    @ExcelProperty(value ="是否转化", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "ach_patent_is_transformed")
    private Integer isTransformed; // 是否转化（0：否，1：是）

    @ExcelProperty("单位")
    private String unit; // 单位

    @ExcelProperty("项目名称")
    private String projectName; // 项目名称

    @ExcelProperty("项目负责人")
    private String projectLeader; // 项目负责人

    @ExcelProperty("签订时间")
    private String  signingDate; // 签订时间

    @ExcelProperty("转化方式")
    private String transformationMethod; // 转化方式

    @ExcelProperty("合同金额（万元）")
    private Double contractAmount; // 合同金额（万元）

    @ExcelProperty("合作单位/转化单位")
    private String cooperatingUnit; // 合作单位/转化单位

    @ExcelProperty("到账情况")
    private String paymentStatus; // 到账情况

    @ExcelProperty("学院分配（万元）")
    private Double collegeDistribution; // 学院分配（万元）

    @ExcelProperty("课题组分配（万元）")
    private Double groupDistribution; // 课题组分配（万元）

    @ExcelProperty("备注")
    private String remarks; // 备注

    @ExcelIgnore
    private Long file;

    /** ========== 新增授权信息字段 ========== */

    @ExcelProperty("国别")
    private String country;

    @ExcelProperty("授权日期")
    private String authorizationDate;

    @ExcelProperty("公开号")
    private String publicationNumber;

    @ExcelProperty("申请号")
    private String applicationNumber;

    /** ========== 新增软著字段 ========== */

    @ExcelProperty("著作权名称")
    private String copyrightName;

    @ExcelProperty("著作权名称（预申请）")
    private String preCopyrightName;

    @ExcelProperty("软件简称")
    private String softwareAbbreviation;

    @ExcelProperty("著作权状态")
    private String copyrightStatus;

    @ExcelProperty("预申请时间")
    private String preApplyDate;

    @ExcelProperty("著作权人")
    private String copyrightOwner;

    @ExcelProperty("是否代理")
    private Boolean hasProxy;

    @ExcelProperty("代理机构")
    private String proxyAgency;

    @ExcelProperty("代理联系人")
    private String proxyContact;

    @ExcelProperty("代理联系电话")
    private String proxyPhone;

    @ExcelProperty("版本号")
    private String versionNumber;

    @ExcelProperty("登记号")
    private String registerCode;

    @ExcelProperty("登记日期")
    private String registerDate;

    @ExcelProperty("学科门类")
    private String disciplineCategory;

    @ExcelProperty("一级学科")
    private String firstLevelSubject;

    @ExcelProperty("所属单位")
    private String softwareUnit;

    @ExcelProperty("证书号")
    private String certificateNumber;

    @ExcelProperty("学校署名")
    private String isFirstUnit;

    @ExcelProperty("开发形式")
    private String developmentForm;

    @ExcelProperty("课题组负责人")
    private String courseLeader;

    @ExcelProperty("联系人")
    private String contactName;

    @ExcelProperty("联系人电话")
    private String contactPhone;

    @Override
    public String getAllAuthors() {
        return authorFullNames;
    }
    @Override
    public String getAchTitle(){
        return PatentType.SOFTWARE_COPYRIGHT.getDescription().equals(type)?copyrightName:title;
    }
}
