package org.dromara.appointment.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import org.dromara.appointment.domain.SelfAppraise;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 自我评估业务对象
 *
 * @author
 * @date 2025-03-08
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SelfAppraise.class, reverseConvertGenerate = false)
public class SelfAppraiseBo extends BaseEntity {

    /**
     * 自增主键，用于唯一标识每条记录
     */
    private Integer id;

    /**
     * 用户id
     */
    private Integer userid;

    /**
     * 职位id
     */
    private Integer positionid;

    /**
     * 思想政治与师德师风情况，使用 TEXT 类型可存储较长文本
     */
    private String politicalAndEducation;

    /**
     * 学术水平与业务能力情况，使用 TEXT 类型可存储较长文本
     */
    private String academicExpertise;

    /**
     * 研究计划情况，使用 TEXT 类型可存储较长文本
     */
    private String researchPlan;

    /**
     * 预期目标情况，使用 TEXT 类型可存储较长文本
     */
    private String expectedGoals;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 扩展 JSON 数据
     */
    private String extJson;

    /**
     * 备用字段1
     */
    private String standby1;
}
