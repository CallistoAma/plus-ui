package org.dromara.assess.domain.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;

/**
 * 考核个人评价表 assess_self_appraise
 *
 * @author
 * @date 2025-03-03
 */
@Data
@TableName("assess_self_appraise")
public class AssessSelfAppraise {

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


}
