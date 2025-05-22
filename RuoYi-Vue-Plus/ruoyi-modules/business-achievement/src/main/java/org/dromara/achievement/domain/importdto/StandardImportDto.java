package org.dromara.achievement.domain.importdto;

import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.achievement.domain.po.StandardPo;

@Data
@AutoMapper(target = StandardPo.class, reverseConvertGenerate = false)
public class StandardImportDto {

    /**
     * 类型
     */
    @ExcelProperty("类型")
    private String type;

    /**
     * 标准号
     */
    @ExcelProperty("标准号")
    private String code;

    /**
     * 标准名
     */
    @ExcelProperty("标准名")
    private String name;

    /**
     * 发布日期
     */
    @ExcelProperty("发布日期")
    private String publishDate;

    /**
     * 实施日期
     */
    @ExcelProperty("实施日期")
    private String implementationDate;

    /**
     * 起草单位
     */
    @ExcelProperty("起草单位")
    private String organization;

    /**
     * 起草人（用中文顿号隔开）
     */
    @ExcelProperty("起草人")
    private String draftsman;

    /**
     * 参考链接
     */
    @ExcelProperty("参考链接")
    private String url;
}
