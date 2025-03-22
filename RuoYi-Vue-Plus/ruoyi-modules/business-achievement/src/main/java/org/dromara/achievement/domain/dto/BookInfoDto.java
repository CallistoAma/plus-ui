package org.dromara.achievement.domain.dto;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import io.github.linpeilie.annotations.AutoMapper;
import org.dromara.achievement.domain.po.BookInfoPo;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;

@Data
//@Accessors(chain = true)
@AutoMapper(target = BookInfoPo.class, reverseConvertGenerate = false)
public class BookInfoDto {

    @ExcelIgnore
    @NotNull(message = "id不能为空", groups = {EditGroup.class})
    private Long id; // 主键ID

    @ExcelProperty("单位")
    @NotBlank(message = "单位不能为空", groups = {AddGroup.class, EditGroup.class})
    private String unit; // 单位

    @ExcelProperty("著作名称")
    @NotBlank(message = "著作名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String bookName; // 著作名称

    @ExcelProperty("作者")
    @NotBlank(message = "作者不能为空", groups = {AddGroup.class, EditGroup.class})
    private String author; // 作者

    @ExcelIgnore
    private String authorJson; // 作者


    @ExcelProperty("作者署名单位")
    @NotBlank(message = "作者署名单位不能为空", groups = {AddGroup.class, EditGroup.class})
    private String authorAffiliation; // 作者署名单位

    @ExcelProperty("类别")
    @NotBlank(message = "类别不能为空", groups = {AddGroup.class, EditGroup.class})
    private String category; // 类别（主编、副主编、编委、编写等）

    @ExcelProperty("著作总字数")
    @NotNull(message = "著作总字数不能为空", groups = {AddGroup.class, EditGroup.class})
    private Integer totalWords; // 著作总字数（千字）

    @ExcelProperty("本人撰写字数")
//    @NotNull(message = "本人撰写字数不能为空", groups = {AddGroup.class, EditGroup.class})
    private Integer personalWords; // 本人撰写字数（千字）

    @ExcelProperty("著作类别")
    @NotBlank(message = "著作类别不能为空", groups = {AddGroup.class, EditGroup.class})
    private String bookType; // 著作类别（专著、教科书、编著）

    @ExcelProperty("出版社")
    @NotBlank(message = "出版社不能为空", groups = {AddGroup.class, EditGroup.class})
    private String publisher; // 出版社

    @ExcelProperty("出版地")
    @NotBlank(message = "出版地不能为空", groups = {AddGroup.class, EditGroup.class})
    private String publishLocation; // 出版地

    @ExcelProperty("书号")
    @NotBlank(message = "书号不能为空", groups = {AddGroup.class, EditGroup.class})
    private String isbn; // 书号

    @ExcelProperty("出版日期")
    @NotBlank(message = "出版日期不能为空", groups = {AddGroup.class, EditGroup.class})
    private String publishDate; // 出版日期

    @ExcelProperty("备注")
    private String remarks; // 备注

    @ExcelIgnore
    private Integer claimState; // 认领状态

    @ExcelIgnore
    private Long file;
}
