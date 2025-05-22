package org.dromara.achievement.domain.dto;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.dromara.achievement.domain.po.GuidelinePo;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;

/**
 * @author Xing
 */
@Data
@AutoMapper(target = GuidelinePo.class, reverseConvertGenerate = false)
public class GuidelineDto implements IClaimableDto{

    @NotNull(message = "id不能为空", groups = {EditGroup.class})
    @ExcelIgnore
    private Long id;

    @ExcelProperty("类型")
    private String type;

    /**
     * 指南论文名称
     */
//    @NotBlank(message = "指南论文名称不能为空", groups = {AddGroup.class, EditGroup.class})
    @ExcelProperty("指南名称")
    private String name;

    /**
     * 期刊
     */
//    @NotBlank(message = "期刊不能为空", groups = {AddGroup.class, EditGroup.class})
    @ExcelProperty("期刊")
    private String periodical;

    /**
     * 发表年份
     */
//    @NotBlank(message = "发表年份不能为空", groups = {AddGroup.class, EditGroup.class})
    @ExcelProperty("发表年份")
    private String year;



    /**
     * 学组
     */
    @ExcelProperty("学组")
    private String researchGroup;

    /**
     * 作者
     */
//    @NotBlank(message = "作者不能为空", groups = {AddGroup.class, EditGroup.class})
    @ExcelProperty("作者")
    private String author;


    @ExcelIgnore
    private String authorJson;

    /**
     * 机构
     */
//    @NotBlank(message = "机构不能为空", groups = {AddGroup.class, EditGroup.class})
    @ExcelProperty("机构")
    private String organization;

    /**
     * 网址
     */
    @ExcelProperty("网址")
    private String url;

    /**
     * 被替代指南名称
     */
    @ExcelProperty("被替代指南名称")
    private String replacedName;

    /**
     * 被替代年份
     */
    @ExcelProperty("被替代年份")
    private String replacedYear;



    /**
     * 署名作者
     */
//    @NotBlank(message = "署名作者不能为空", groups = {AddGroup.class, EditGroup.class})
    @ExcelProperty("署名作者")
    private String namedAuthor;

    /**
     * 一级学会
     */
    @ExcelProperty("一级学会")
    private String primarySociety;

    /**
     * 二级学会
     */
    @ExcelProperty("二级学会")
    private String secondarySociety;

    @ExcelIgnore
    private Long file;
    @ExcelProperty(value="认领状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "ach_claim_status")
    private Integer claimState;

    @Override
    public String getAchTitle() {
        return name;
    }

    @Override
    public String getAllAuthors() {
        return author;
    }
}
