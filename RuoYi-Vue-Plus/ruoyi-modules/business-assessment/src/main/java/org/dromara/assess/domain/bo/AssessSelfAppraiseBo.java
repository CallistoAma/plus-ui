package org.dromara.assess.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.assess.domain.AssessSelfAppraise;
import org.dromara.assess.domain.AssessTable;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.BaseEntity;

import java.util.Date;

/**
 * 考核个人评价表业务对象 assess_self_appraise
 *
 * @author
 * @date 2025-03-03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = AssessSelfAppraise.class, reverseConvertGenerate = false)
public class AssessSelfAppraiseBo extends BaseEntity {

    /**
     * 序号
     */
    @NotNull(message = "序号不能为空", groups = { EditGroup.class })
    private Long id;


    /**
     * 考核id
     */
    @NotNull(message = "考核id不能为空", groups = { EditGroup.class })
    private Long assessId;

    /**
     * 用户id
     */
    @NotNull(message = "用户id不能为空", groups = { EditGroup.class })
    private Long userId;

    /**
     * 思想政治与师德师风情况
     */
    @NotNull(message = "思想政治与师德师风情况不能为空", groups = {AddGroup.class, EditGroup.class })
    private String politicalAndEducation;

    /**
     * 教学科研、社会服务和继续教育等情况
     */
    @NotNull(message = "教学科研、社会服务和继续教育等情况不能为空", groups = {AddGroup.class, EditGroup.class })
    private String researchAndVolutary;

    /**
     * 新一聘期教学科研工作计划
     */
    @NotNull(message = "新一聘期教学科研工作计划不能为空", groups = {AddGroup.class, EditGroup.class })
    private String newPlan;

    /**
     * 电子签名文件id
     */
    private Long signatureOssId;


}
