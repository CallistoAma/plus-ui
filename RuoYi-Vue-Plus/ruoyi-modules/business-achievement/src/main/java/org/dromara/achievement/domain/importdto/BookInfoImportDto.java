package org.dromara.achievement.domain.importdto;

import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.achievement.domain.po.BookInfoPo;

/**
 * @Author : Randy Yan
 * @create 2025/4/18 16:28
 * @Description:
 */
@Data
@AutoMapper(target = BookInfoPo.class, reverseConvertGenerate = false)
public class BookInfoImportDto {

    /**
     * 单位
     */
    @ExcelProperty("单位")
    private String unit;

    /**
     * 著作名称
     */
    @ExcelProperty("著作名称")
    private String bookName;

    /**
     * 作者（以顿号分隔）
     */
    @ExcelProperty("作者")
    private String author;

    /**
     * 作者署名单位
     */
    @ExcelProperty("作者署名单位")
    private String authorAffiliation;

    @ExcelProperty("作者类别")
    private String category;


    @ExcelProperty("本人撰写字数（千字）")
    private Integer personalWords;

    /**
     * 著作总字数（千字）
     */
    @ExcelProperty("著作总字数")
    private Integer totalWords;

    /**
     * 著作类别（专著、教科书、编著）
     */
    @ExcelProperty("著作类别")
    private String bookType;

    /**
     * 出版社
     */
    @ExcelProperty("出版社")
    private String publisher;

    /**
     * 出版地
     */
    @ExcelProperty("出版地")
    private String publishLocation;

    /**
     * 书号
     */
    @ExcelProperty("书号")
    private String isbn;

    /**
     * 出版日期
     */
    @ExcelProperty("出版日期")
    private String publishDate;

    /**
     * 备注
     */
    @ExcelProperty("备注")
    private String remarks;
}

