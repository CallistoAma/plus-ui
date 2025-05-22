package org.dromara.achievement.domain.dto;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.achievement.domain.po.DictTopJournalPo;


@Data
@AutoMapper(target = DictTopJournalPo.class)
public class DictTopJournalDto {

    @ExcelIgnore
    private Long id;

    @ExcelProperty("期刊名称")
    private String journalName;

    @ExcelProperty("出版社")
    private String  publisher;

    @ExcelProperty("ISSN")
    private String issn;

    @ExcelProperty("年份")
    private String year;

}
