package org.dromara.assess.domain.bo;

import com.alibaba.excel.annotation.ExcelProperty;
import org.dromara.assess.domain.AssessTable;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 考核业务对象 assess_table
 *
 * @author
 * @date 2025-03-03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = AssessTable.class, reverseConvertGenerate = false)
public class AssessTableBo extends BaseEntity {

    /**
     * 序号
     */
    @NotNull(message = "序号不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 考核名称
     */
    @NotNull(message = "考核名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String assessName;

    /**
     * 考核描述
     */
    @NotNull(message = "考核描述不能为空", groups = { AddGroup.class, EditGroup.class })
    private String assessDescription;

    /**
     * 考核类型
     */
    @NotNull(message = "考核类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long assessType;

    /**
     * 开始日期
     */
    @NotNull(message = "开始日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date startDate;

    /**
     * 截止日期
     */
    @NotNull(message = "截止日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date endDate;

    /**
     * 考核状态
     */
    private Long assessState;
}
