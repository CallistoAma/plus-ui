package org.dromara.achievement.domain.dto;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;
import jakarta.validation.constraints.NotNull;
import io.github.linpeilie.annotations.AutoMapper;
import org.dromara.achievement.domain.po.BookInfoPo;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;

@Data
//@Accessors(chain = true)
@AutoMapper(target = BookInfoPo.class, reverseConvertGenerate = false)
public class BookInfoDto implements IClaimableDto{

    @ExcelIgnore
    @NotNull(message = "id不能为空", groups = {EditGroup.class})
    private Long id; // 主键ID

    @ExcelProperty("单位")
    private String unit; // 单位

    @ExcelProperty("著作名称")
    private String bookName; // 著作名称

    @ExcelProperty("作者")
    private String author; // 作者

    @ExcelIgnore
    private String authorJson; // 作者


    @ExcelProperty("作者署名单位")
    private String authorAffiliation; // 作者署名单位

    @ExcelProperty("著作总字数")
    private Integer totalWords; // 著作总字数（千字）

    @ExcelProperty("著作类别")
    private String bookType; // 著作类别（专著、教科书、编著）

    @ExcelProperty("出版社")
    private String publisher; // 出版社

    @ExcelProperty("出版地")
    private String publishLocation; // 出版地

    @ExcelProperty("书号")
    private String isbn; // 书号

    @ExcelProperty("出版日期")
    private String publishDate; // 出版日期

    @ExcelProperty("备注")
    private String remarks; // 备注

    @ExcelProperty(value="认领状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "ach_claim_status")
    private Integer claimState; // 认领状态

    @ExcelIgnore
    private Long file;

    @Override
    public String getAchTitle() {
        return bookName;
    }

    @Override
    public String getAllAuthors() {
        return author;
    }
}
