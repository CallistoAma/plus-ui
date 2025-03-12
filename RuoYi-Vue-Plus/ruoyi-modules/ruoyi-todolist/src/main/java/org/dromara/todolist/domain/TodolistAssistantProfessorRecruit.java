package org.dromara.todolist.domain;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 助理教授聘任申请对象 todolist_assistant_professor_recruit
 *
 * @author YangRong Lan
 * @date 2025-02-26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("todolist_assistant_professor_recruit")
public class TodolistAssistantProfessorRecruit extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 申请人名称
     */
    private String name;

    /**
     * 性别
     */
    private String sex;

    /**
     * 聘任类型
     */
    private String recruitType;

    /**
     * 聘任部门
     */
    private String recruitDept;

    /**
     * 流程状态
     */
    private String flowStatus;


}
