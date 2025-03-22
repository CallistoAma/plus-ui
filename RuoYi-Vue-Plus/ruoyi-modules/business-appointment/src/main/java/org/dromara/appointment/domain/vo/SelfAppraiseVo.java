package org.dromara.appointment.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.appointment.domain.SelfAppraise;

import java.util.Date;

/**
 * 自我评估值对象
 *
 * @author
 * @date 2025-03-08
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SelfAppraise.class)
public class SelfAppraiseVo {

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

    /**
     * 创建者
     */
    private Long createBy;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新者
     */
    private Long updateBy;

    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 删除标志
     */
    private Integer delFlag;
}
