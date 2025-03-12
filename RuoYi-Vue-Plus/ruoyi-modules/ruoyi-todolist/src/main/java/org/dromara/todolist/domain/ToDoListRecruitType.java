package org.dromara.todolist.domain;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 聘任类型对象 todolist_recruit_type
 *
 * @author YangRong Lan
 * @date 2025-02-24
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("todolist_recruit_type")
public class ToDoListRecruitType extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 聘任类别
     */
    private String recruitType;

    /**
     * 未处理数量
     */
    private Long pendingCount;


}
