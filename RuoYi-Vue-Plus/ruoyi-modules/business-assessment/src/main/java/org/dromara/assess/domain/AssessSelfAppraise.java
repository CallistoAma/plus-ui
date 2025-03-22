package org.dromara.assess.domain;


import com.alibaba.fastjson.JSON;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 考核个人评价表 assess_self_appraise
 *
 * @author
 * @date 2025-03-03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("assess_self_appraise")
public class AssessSelfAppraise extends BaseEntity {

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
     * 思想政治与师德师风情况
     */
    private String politicalAndEducation;

    /**
     * 教学科研、社会服务和继续教育等情况
     */
    private String researchAndVolutary;

    /**
     * 新一聘期教学科研工作计划
     */
    private String newPlan;

    /**
     * 电子签名文件id
     */
    private Long signatureOssId;


    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
