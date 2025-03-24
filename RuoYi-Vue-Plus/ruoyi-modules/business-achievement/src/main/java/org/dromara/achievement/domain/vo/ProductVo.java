package org.dromara.achievement.domain.vo;

import java.util.Date;

import org.dromara.achievement.domain.Product;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;


/**
 * 教学成果视图对象 worktime4
 *
 * @author Lion Li
 * @date 2025-02-24
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = Product.class)
public class ProductVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 序号
     */
    @ExcelProperty(value = "序号")
    private Long id;

    /**
     * 成果内容
     */
    @ExcelProperty(value = "成果内容")
    private String productContent;

    /**
     * 成果类型
     */
    @ExcelProperty(value = "成果类型")
    private String productType;

    /**
     * 具体描述
     */
    @ExcelProperty(value = "具体描述")
    private String productDecription;

    /**
     * 获得时间
     */
    @ExcelProperty(value = "获得时间")
    private Date productTime;

    /**
     * 认定等级
     */
    @ExcelProperty(value = "认定等级")
    private String productLevel;

    /**
     * 附件
     */
    private String attachment;

    /**
     * 附件名
     */
    @ExcelProperty(value = "附件")
    private String attachmentName;

    /**
     * 状态
     */
    @ExcelProperty(value = "状态")
    private Long state;
}
