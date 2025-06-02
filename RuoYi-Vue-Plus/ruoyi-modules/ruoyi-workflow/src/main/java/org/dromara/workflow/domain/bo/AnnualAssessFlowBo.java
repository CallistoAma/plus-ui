package org.dromara.workflow.domain.bo;


import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.workflow.domain.AnnualAssessFlow;

@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = AnnualAssessFlow.class, reverseConvertGenerate = false)
public class AnnualAssessFlowBo extends BaseEntity {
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
     * 系部审批数据
     */
    private String facultyReview;

    /**
     * 学院审批数据
     */
    private String collegeReview;

    /**
     * 状态
     */
    private String status;
}
