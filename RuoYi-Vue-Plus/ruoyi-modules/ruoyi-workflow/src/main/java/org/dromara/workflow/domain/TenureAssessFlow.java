package org.dromara.workflow.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.BaseEntity;

import java.io.Serial;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("tenure_assess_flow")
public class TenureAssessFlow extends BaseEntity {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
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
