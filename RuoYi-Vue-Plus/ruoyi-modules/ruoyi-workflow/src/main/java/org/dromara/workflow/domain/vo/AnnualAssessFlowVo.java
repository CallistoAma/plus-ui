package org.dromara.workflow.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.baomidou.mybatisplus.annotation.TableId;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.workflow.domain.AnnualAssessFlow;

import java.io.Serial;
import java.io.Serializable;

@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = AnnualAssessFlow.class)
public class AnnualAssessFlowVo implements Serializable {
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
