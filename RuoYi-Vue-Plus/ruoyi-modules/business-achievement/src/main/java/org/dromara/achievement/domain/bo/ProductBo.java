package org.dromara.achievement.domain.bo;

import com.alibaba.excel.annotation.ExcelProperty;
import org.dromara.achievement.domain.Product;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 教学成果业务对象 worktime4
 *
 * @author Lion Li
 * @date 2025-02-24
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = Product.class, reverseConvertGenerate = false)
public class ProductBo extends BaseEntity {

    /**
     * 序号
     */
    @NotNull(message = "序号不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 成果内容
     */
    @NotBlank(message = "成果内容不能为空", groups = { AddGroup.class, EditGroup.class })
    private String productContent;

    /**
     * 成果类型
     */
    @NotBlank(message = "成果类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String productType;

    /**
     * 具体描述
     */
    @NotBlank(message = "具体描述不能为空", groups = { AddGroup.class, EditGroup.class })
    private String productDecription;

    /**
     * 获得时间
     */
    @NotNull(message = "获得时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date productTime;

    /**
     * 认定等级
     */
    @NotBlank(message = "认定等级不能为空", groups = { AddGroup.class, EditGroup.class })
    private String productLevel;

    /**
     * 附件
     */
    @NotBlank(message = "附件不能为空", groups = { AddGroup.class, EditGroup.class })
    private String attachment;

    /**
     * 附件名
     */
    private String attachmentName;

    /**
     * 状态
     */
    private Long state;
}
