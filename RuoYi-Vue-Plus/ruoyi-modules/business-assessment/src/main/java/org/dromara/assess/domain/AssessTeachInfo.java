package org.dromara.assess.domain;


import com.alibaba.fastjson.JSON;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 教学工作量填写单 assess_teach_info
 *
 * @author
 * @date 2025-03-03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("assess_teach_info")
public class AssessTeachInfo extends BaseEntity {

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
    private JSON info1;

    /**
     * 课外教学
     */
    private JSON info2;

    /**
     * 其他教学
     */
    private JSON info3;

    /**
     * 平台建设
     */
    private JSON platformConstruction;

    /**
     * 知识产权
     */
    private JSON intellectualProperty;

    /**
     * 学会任职
     */
    private JSON societyPositions;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
