package org.dromara.todolist.domain;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 公告对象 todolist_announcement
 *
 * @author YangRong Lan
 * @date 2025-02-23
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("todolist_announcement")
public class ToDoListAnno extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 公告标题
     */
    private String title;

    /**
     * 公告类型
     */
    private String type;


}
