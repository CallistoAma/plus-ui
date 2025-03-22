package org.dromara.achievement.domain.dto;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.dromara.achievement.domain.po.PatentPo;
import org.dromara.common.core.validate.AddGroup;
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
public class PatentDto {

    @ExcelIgnore
    @NotNull(message = "id不能为空", groups = {EditGroup.class})
    private Long id;

    /**
     * 专利号
     */
    @ExcelProperty("专利号")
    @NotBlank(message = "专利号不能为空", groups = {AddGroup.class, EditGroup.class})
    private String publishId;

    /**
     * 专利标题
     */
    @ExcelProperty("专利标题")
    @NotBlank(message = "专利标题不能为空", groups = {AddGroup.class, EditGroup.class})
    private String title;

    /**
     * 申请日期
     */
    @ExcelProperty("申请日期")
    @NotBlank(message = "申请日期不能为空", groups = {AddGroup.class, EditGroup.class})
    private String applicationDate;

    /**
     * 公布日期
     */
    @ExcelProperty("公布日期")
    @NotBlank(message = "公布日期不能为空", groups = {AddGroup.class, EditGroup.class})
    private String pubDate;

    /**
     * 当前申请人
     */
    @ExcelProperty("当前申请人")
    private String tCurrentProposer;

    /**
     * 原申请人
     */
    @ExcelProperty("原申请人")
    private String origProposer;

    /**
     * 发明人
     */
    @ExcelProperty("发明人")
    @NotBlank(message = "发明人不能为空", groups = {AddGroup.class, EditGroup.class})
    private String authorFullNames;

    @ExcelIgnore
    private String authorFullNamesJson;

    /**
     * 首次公开日期
     */
    @ExcelProperty("首次公开日期")
    @NotBlank(message = "首次公开日期不能为空", groups = {AddGroup.class, EditGroup.class})
    private String firstPubDate;

    /**
     * 申请号
     */
    @ExcelProperty("申请号")
    @NotBlank(message = "申请号不能为空", groups = {AddGroup.class, EditGroup.class})
    private String applicationId;

    /**
     * 专利摘要
     */
    @ExcelProperty("专利摘要")
    @NotBlank(message = "专利摘要不能为空", groups = {AddGroup.class, EditGroup.class})
    private String summary;

    /**
     * 专利码
     */
    @ExcelProperty("专利码")
    @NotBlank(message = "专利码不能为空", groups = {AddGroup.class, EditGroup.class})
    private String code;

    /**
     * 专利类型
     */
    @ExcelProperty("专利类型")
    @NotBlank(message = "专利类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private String type;

    /**
     * 专利说明书
     */
    @ExcelProperty("专利说明书")
    private String tutorial;

    /**
     * 当前第一申请人
     */
    @ExcelProperty("当前第一申请人")
    private String curFirstProposer;

    /**
     * 当前第一申请人地址
     */
    @ExcelProperty("当前第一申请人地址")
    private String curFirstProposerAddress;

    /**
     * IPC
     */
    @ExcelProperty("IPC")
    private String ipc;

    /**
     * 非专利引用文献
     */
    @ExcelProperty("非专利引用文献")
    private String nonPatentReference;

    /**
     * 非专利引用文献数量
     */
    @ExcelProperty("非专利引用文献数量")
    private Integer nNonPatentReference;

    /**
     * 被引用的专利列表
     */
    @ExcelProperty("被引用的专利列表")
    private String patentCited;

    /**
     * 被引用的专利数量
     */
    @ExcelProperty("被引用的专利数量")
    private Integer nPatentCited;

    /**
     * 引用的专利列表
     */
    @ExcelProperty("引用专利")
    private String patentCite;

    /**
     * 引用的专利数量
     */
    @ExcelProperty("引用的专利数量")
    private Integer nPatentCite;

    /**
     * 3年内被引用数量
     */
    @ExcelProperty("3年内被引用数量")
    private Integer nCited3year;

    /**
     * 5年内被引用数量
     */
    @ExcelProperty("5年内被引用数量")
    private Integer nCited5year;

    /**
     * 法律状态
     */
    @ExcelProperty("法律状态")
    private String legalStatus;

    /**
     * 价值估算
     */
    @ExcelProperty("价值估算")
    private String worth;

    /**
     * 原申请人的文本描述
     */
    @ExcelProperty("原申请人的文本描述")
    private String tOrigProposer;

    /**
     * 原申请人所属国家
     */
    @ExcelProperty("原申请人所属国家")
    private String origProposerNation;

    /**
     * 当前申请人所属国家
     */
    @ExcelProperty("当前申请人所属国家")
    private String currentProposerNation;

    /**
     * 受理机构
     */
    @ExcelProperty("受理机构")
    @NotBlank(message = "受理机构不能为空", groups = {AddGroup.class, EditGroup.class})
    private String office;

    @ExcelProperty("专利权人")
    private String patentOwner; // 专利权人

    @ExcelProperty("授予国家或地区")
    private String grantCountryOrRegion; // 授予国家或地区

    /**
     * 认领状态
     */
    @ExcelIgnore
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
    private String signingDate; // 签订时间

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

}
