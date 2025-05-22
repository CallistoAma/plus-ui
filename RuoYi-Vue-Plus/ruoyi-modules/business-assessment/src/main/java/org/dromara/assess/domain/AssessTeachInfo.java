package org.dromara.assess.domain;


import com.alibaba.fastjson.JSON;
import org.apache.xmlbeans.impl.store.Cur;
import org.dromara.achievement.domain.Curriculum;
import org.dromara.achievement.domain.Extra;
import org.dromara.achievement.domain.Other;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.util.List;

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
