package org.dromara.todolist.domain.bo;

import org.dromara.todolist.domain.ToDoListAnno;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 公告业务对象 todolist_announcement
 *
 * @author YangRong Lan
 * @date 2025-02-23
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = ToDoListAnno.class, reverseConvertGenerate = false)
public class ToDoListAnnoBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long id;

    /**
     * 公告标题
     */
    @NotBlank(message = "公告标题不能为空", groups = { AddGroup.class, EditGroup.class })
    private String title;

    /**
     * 公告类型
     */
    @NotBlank(message = "公告类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String type;


}
