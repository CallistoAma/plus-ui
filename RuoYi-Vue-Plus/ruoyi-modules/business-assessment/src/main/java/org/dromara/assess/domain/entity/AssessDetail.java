package org.dromara.assess.domain.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.BaseEntity;

import java.io.Serial;

/**
 * 考核填写单 assess_detail
 *
 * @author
 * @date 2025-03-03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("assess_detail")
public class AssessDetail extends BaseEntity {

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
     * 考核状态
     */
    private Long assessStatus;

    /**
     * 个人信息表id
     */
    private Long personInfoId;

    /**
     * 教学工作量表id
     */
    private Long teachId;

    /**
     * 成果表id
     */
    private Long achievementId;

    /**
     * 自我评价表id
     */
    private Long assessSelfAppraiseId;


    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
