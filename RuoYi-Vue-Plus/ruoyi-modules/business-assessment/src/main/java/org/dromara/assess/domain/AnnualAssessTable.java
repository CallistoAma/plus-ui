package org.dromara.assess.domain;

import com.alibaba.excel.annotation.ExcelProperty;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 考核对象 assess_table
 *
 * @author Lion Li
 * @date 2025-03-03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("annualassess_table")
public class AnnualAssessTable extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 序号
     */
    @TableId(value = "id",type = IdType.AUTO)
    private Long id;


    /**
     * 考核名称
     */
    private String assessName;

    /**
     * 考核描述
     */
    private String assessDescription;

    /**
     * 开始日期
     */
    private Date startDate;

    /**
     * 截止日期
     */
    private Date endDate;

    /**
     * 考核年份
     */
    private Long assessYear;

    /**
     * 考核状态
     */
    private Long assessState;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
