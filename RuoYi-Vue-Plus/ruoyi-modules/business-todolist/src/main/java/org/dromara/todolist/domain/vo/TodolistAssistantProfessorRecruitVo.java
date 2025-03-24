package org.dromara.todolist.domain.vo;

import org.dromara.todolist.domain.TodolistAssistantProfessorRecruit;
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
 * 助理教授聘任申请视图对象 todolist_assistant_professor_recruit
 *
 * @author YangRong Lan
 * @date 2025-02-26
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = TodolistAssistantProfessorRecruit.class)
public class TodolistAssistantProfessorRecruitVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    private Long id;

    /**
     * 申请人名称
     */
    @ExcelProperty(value = "申请人名称")
    private String name;

    /**
     * 性别
     */
    @ExcelProperty(value = "性别")
    private String sex;

    /**
     * 聘任类型
     */
    @ExcelProperty(value = "聘任类型")
    private String recruitType;

    /**
     * 聘任部门
     */
    @ExcelProperty(value = "聘任部门")
    private String recruitDept;

    /**
     * 流程状态
     */
    @ExcelProperty(value = "流程状态")
    private String flowStatus;

    /**
     * 创建时间
     */
    @ExcelProperty(value = "创建时间")
    private Date createTime;


}
