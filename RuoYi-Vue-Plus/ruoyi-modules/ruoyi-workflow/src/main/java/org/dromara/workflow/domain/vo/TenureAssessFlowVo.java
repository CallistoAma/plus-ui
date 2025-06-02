package org.dromara.workflow.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.baomidou.mybatisplus.annotation.TableId;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.workflow.domain.TenureAssessFlow;

import java.io.Serial;
import java.io.Serializable;

@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = TenureAssessFlow.class)
public class TenureAssessFlowVo implements Serializable {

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
