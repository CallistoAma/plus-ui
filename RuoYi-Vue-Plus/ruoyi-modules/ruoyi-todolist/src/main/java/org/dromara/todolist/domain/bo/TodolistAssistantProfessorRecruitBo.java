package org.dromara.todolist.domain.bo;

import org.dromara.todolist.domain.TodolistAssistantProfessorRecruit;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 助理教授聘任申请业务对象 todolist_assistant_professor_recruit
 *
 * @author YangRong Lan
 * @date 2025-02-26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = TodolistAssistantProfessorRecruit.class, reverseConvertGenerate = false)
public class TodolistAssistantProfessorRecruitBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 申请人名称
     */
    @NotBlank(message = "申请人名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String name;

    /**
     * 性别
     */
    @NotBlank(message = "性别不能为空", groups = { AddGroup.class, EditGroup.class })
    private String sex;

    /**
     * 聘任类型
     */
    @NotBlank(message = "聘任类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String recruitType;

    /**
     * 聘任部门
     */
    private String recruitDept;

    /**
     * 流程状态
     */
    @NotBlank(message = "流程状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private String flowStatus;


}
