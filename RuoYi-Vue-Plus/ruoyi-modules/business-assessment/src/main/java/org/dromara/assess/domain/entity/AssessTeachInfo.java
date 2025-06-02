package org.dromara.assess.domain.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;

/**
 * 教学工作量填写单 assess_teach_info
 *
 * @author
 * @date 2025-03-03
 */
@Data
@TableName("assess_teach_info")
public class AssessTeachInfo {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 序号
     */
    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    /**
     * 考核id
     */
    private Long assessId;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 课堂教学
     */
    private String curriculum;

    /**
     * 课外教学
     */
    private String extra;

    /**
     * 其他教学
     */
    private String other;

    /**
     * 删除标志
     */
    private Long delFlag;


}
