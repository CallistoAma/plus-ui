package org.dromara.todolist.domain.vo;

import org.dromara.todolist.domain.ToDoListAnno;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 公告视图对象 todolist_announcement
 *
 * @author YangRong Lan
 * @date 2025-02-23
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ToDoListAnno.class)
public class ToDoListAnnoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 公告标题
     */
    @ExcelProperty(value = "公告标题")
    private String title;

    /**
     * 公告类型
     */
    @ExcelProperty(value = "公告类型")
    private String type;

    /**
     * 创建时间
     */
    @ExcelProperty(value = "创建时间")
    private Date createTime;


}
