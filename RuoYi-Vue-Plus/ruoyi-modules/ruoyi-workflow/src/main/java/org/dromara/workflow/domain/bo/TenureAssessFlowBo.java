package org.dromara.workflow.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.workflow.domain.TenureAssessFlow;

@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = TenureAssessFlow.class, reverseConvertGenerate = false)
public class TenureAssessFlowBo extends BaseEntity {
    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = {EditGroup.class})
    private Long id;

    /**
     * 考核详情id
     */
    private Long detailId;

    /**
     * 自评数据
     */
    private String selfReview;

    /**
     * 医院审批数据
     */
    private String hospitalReview;

    /**
     * 学院审批数据
     */
    private String collegeReview;

    /**
     * 学校审批数据
     */
    private String schoolReview;

    /**
     * 状态
     */
    private String status;
}
