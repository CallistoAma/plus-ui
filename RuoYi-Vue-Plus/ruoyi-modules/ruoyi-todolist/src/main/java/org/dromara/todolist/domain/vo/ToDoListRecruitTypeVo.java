package org.dromara.todolist.domain.vo;

import org.dromara.todolist.domain.ToDoListRecruitType;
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
 * 聘任类型视图对象 todolist_recruit_type
 *
 * @author YangRong Lan
 * @date 2025-02-24
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ToDoListRecruitType.class)
public class ToDoListRecruitTypeVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    private Long id;

    /**
     * 聘任类别
     */
    @ExcelProperty(value = "聘任类别")
    private String recruitType;

    /**
     * 未处理数量
     */
    @ExcelProperty(value = "未处理数量")
    private Long pendingCount;

    /**
     * 更新时间
     */
    @ExcelProperty(value = "更新时间")
    private Date updateTime;


}
