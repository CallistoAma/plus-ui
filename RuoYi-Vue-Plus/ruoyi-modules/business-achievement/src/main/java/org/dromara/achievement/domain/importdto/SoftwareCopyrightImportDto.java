package org.dromara.achievement.domain.importdto;


import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.dromara.achievement.domain.po.PatentPo;

/**
 * 软件著作权导入 DTO
 * 仅用于 Excel 导入模板生成，不含数据库主键、认领状态等字段
 */
@Data
@AutoMapper(target = PatentPo.class, reverseConvertGenerate = false)
public class SoftwareCopyrightImportDto {

    @ExcelProperty("著作权名称")
    private String copyrightName;

    @ExcelProperty("著作权名称（预申请）")
    private String preCopyrightName;

    @ExcelProperty("申请人")
    private String authorFullNames;

    @ExcelProperty("软件简称")
    private String softwareAbbreviation;

    @ExcelProperty("著作权状态")
    private String copyrightStatus;

    @ExcelProperty("预申请时间")
    private String preApplyDate;

    @ExcelProperty("著作权人")
    private String copyrightOwner;

    @ExcelProperty("是否代理")
    private String hasProxy;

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

    @ExcelProperty("备注")
    private String remarks;

}
