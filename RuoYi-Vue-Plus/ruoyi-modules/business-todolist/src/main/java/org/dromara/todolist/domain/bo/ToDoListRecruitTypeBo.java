package org.dromara.todolist.domain.bo;

import org.dromara.todolist.domain.ToDoListRecruitType;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 聘任类型业务对象 todolist_recruit_type
 *
 * @author YangRong Lan
 * @date 2025-02-24
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = ToDoListRecruitType.class, reverseConvertGenerate = false)
public class ToDoListRecruitTypeBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 聘任类别
     */
    @NotBlank(message = "聘任类别不能为空", groups = { AddGroup.class, EditGroup.class })
    private String recruitType;

    /**
     * 未处理数量
     */
    private Long pendingCount;


}
