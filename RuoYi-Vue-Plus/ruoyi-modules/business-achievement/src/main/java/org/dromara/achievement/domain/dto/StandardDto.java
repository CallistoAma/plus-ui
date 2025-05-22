package org.dromara.achievement.domain.dto;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.dromara.achievement.domain.po.StandardPo;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;

/**
 * @author Xing
 */
@Data
@AutoMapper(target = StandardPo.class, reverseConvertGenerate = false)
public class StandardDto implements IClaimableDto{

    @ExcelIgnore
    @NotNull(message = "id不能为空", groups = {EditGroup.class})
    private Long id;

    /**
     * 类型
     */
    @ExcelProperty("类型")
//    @NotBlank(message = "类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private String type;

    /**
     * 标准号
     */
    @ExcelProperty("标准号")
//    @NotBlank(message = "标准号不能为空", groups = {AddGroup.class, EditGroup.class})
    private String code;

    /**
     * 标准名
     */
    @ExcelProperty("标准名")
//    @NotBlank(message = "标准名不能为空", groups = {AddGroup.class, EditGroup.class})
    private String name;

    /**
     * 发布日期
     */
    @ExcelProperty("发布日期")
//    @NotBlank(message = "发布日期不能为空", groups = {AddGroup.class, EditGroup.class})
    private String publishDate;

    /**
     * 实施日期
     */
    @ExcelProperty("实施日期")
//    @NotBlank(message = "实施日期不能为空", groups = {AddGroup.class, EditGroup.class})
    private String implementationDate;

    /**
     * 起草单位
     */
    @ExcelProperty("起草单位")
//    @NotBlank(message = "起草单位不能为空", groups = {AddGroup.class, EditGroup.class})
    private String organization;

    /**
     * 起草人
     */
    @ExcelProperty("起草人")
//    @NotBlank(message = "起草人不能为空", groups = {AddGroup.class, EditGroup.class})
    private String draftsman;

    @ExcelIgnore
    private String draftsmanJson;

    /**
     * 参考链接
     */
    @ExcelProperty("参考链接")
    private String url;

    @ExcelProperty(value="认领状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "ach_claim_status")
    private Integer claimState;


    @ExcelIgnore
    private Long file;

    @Override
    public String getAchTitle() {
        return name;
    }

    @Override
    public String getAllAuthors() {
        return draftsman;
    }
}
