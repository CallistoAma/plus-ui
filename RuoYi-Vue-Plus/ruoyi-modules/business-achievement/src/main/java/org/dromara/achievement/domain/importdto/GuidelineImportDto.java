package org.dromara.achievement.domain.importdto;

import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.achievement.domain.po.GuidelinePo;

@Data
@AutoMapper(target = GuidelinePo.class, reverseConvertGenerate = false)
public class GuidelineImportDto {

    /**
     * 类型
     */
    @ExcelProperty("类型")
    private String type;

    /**
     * 指南论文名称
     */
    @ExcelProperty("指南名称")
    private String name;

    /**
     * 期刊
     */
    @ExcelProperty("期刊")
    private String periodical;

    /**
     * 发表年份
     */
    @ExcelProperty("发表年份")
    private String year;



    /**
     * 学组
     */
    @ExcelProperty("学组")
    private String researchGroup;

    /**
     * 作者（以顿号分隔）
     */
    @ExcelProperty("作者")
    private String author;

    /**
     * 机构
     */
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
}

