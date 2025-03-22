package org.dromara.achievement.domain.dto;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.achievement.domain.po.DictTopJournalPo;


@Data
@AutoMapper(target = DictTopJournalPo.class)
public class DictJcrDto {
    @ExcelIgnore
    private Long id;

    @ExcelProperty("期刊名称")
    private String journal;

    @ExcelProperty("国家")
    private String country;

    @ExcelProperty("ISSN")
    private String issn;

    @ExcelProperty("EISSN")
    private String eissn;

    @ExcelProperty("期刊类型")
    private String webOfScience;

    @ExcelProperty("影响因子")
    private Float impactFactor;

    @ExcelProperty("类别")
    private String category;

    @ExcelProperty("JCR分区")
    private String ifQuartile;

    @ExcelProperty("类别排名")
    private String categoryRank;

}
