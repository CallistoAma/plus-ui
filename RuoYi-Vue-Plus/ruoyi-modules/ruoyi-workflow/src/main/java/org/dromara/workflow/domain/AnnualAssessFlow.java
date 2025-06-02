package org.dromara.workflow.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.BaseEntity;

import java.io.Serial;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("annual_assess_flow")
public class AnnualAssessFlow extends BaseEntity {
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
