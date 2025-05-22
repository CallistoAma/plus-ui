package org.dromara.output.domain;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.dromara.common.mybatis.core.domain.BaseField;

/**
 * @author Xing
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("ach_output")
public class OutputPo extends BaseField {

    /**
     * 业务模块
     * {@link org.dromara.output.enums.BusinessModuleEnum}
     */
    private Integer businessModule;

    /**
     * 业务id
     */
    private Long businessId;

    /**
     * 成果类型
     * {@link org.dromara.output.enums.AchievementTypeEnum}
     */
    private Integer achType;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 成果id
     */
    private Long originalId;

}
