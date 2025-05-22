package org.dromara.achievement.domain.importdto;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.achievement.domain.po.PatentPo;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;

/**
 * @Author : Randy Yan
 * @create 2025/4/18 17:09
 * @Description:
 */
@Data
@AutoMapper(target = PatentPo.class, reverseConvertGenerate = false)
public class PatentImportDto {

    @ExcelProperty("专利名称")
    private String title;

    @ExcelProperty("专利号")
    private String publishId;

    @ExcelProperty("申请日期")
    private String applicationDate;

    @ExcelProperty("专利类型")
    private String type;

    @ExcelProperty("专利授权日期")
    private String applyDate;

    @ExcelProperty("发明人")
    private String authorFullNames;

    @ExcelProperty("专利权人")
    private String patentOwner;

    @ExcelProperty("申请单位")
    private String applyUnit;

    @ExcelProperty("统计单位")
    private String staUnit;

    @ExcelProperty(value ="是否转化", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "ach_patent_is_transformed")
    private String isTransformed;

    @ExcelProperty("单位")
    private String unit;

    @ExcelProperty("项目名称")
    private String projectName;

    @ExcelProperty("项目负责人")
    private String projectLeader;

    @ExcelProperty("签订时间")
    private String signingDate;

    @ExcelProperty("转化方式")
    private String transformationMethod;

    @ExcelProperty("合同金额（万元）")
    private Double contractAmount;

    @ExcelProperty("合作单位/转化单位")
    private String cooperatingUnit;

    @ExcelProperty("到账情况")
    private String paymentStatus;

    @ExcelProperty("学院分配（万元）")
    private Double collegeDistribution;

    @ExcelProperty("课题组分配（万元）")
    private Double groupDistribution;

    @ExcelProperty("国别")
    private String country;

    @ExcelProperty("授权日期")
    private String authorizationDate;

    @ExcelProperty("公开号")
    private String publicationNumber;

    @ExcelProperty("申请号")
    private String applicationNumber;

    @ExcelProperty("备注")
    private String remarks;
}
