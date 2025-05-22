package org.dromara.output.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.dromara.common.core.validate.AddGroup;

/**
 * @author Xing
 */
@Data
public class ListAchDto {

    /**
     * 用户id
     */
    @NotNull(message = "用户id不能为空", groups = {AddGroup.class})
    private Long userId;

    /**
     * 业务模块
     * {@link org.dromara.output.enums.BusinessModuleEnum}
     */
    @NotNull(message = "业务模块不能为空", groups = {AddGroup.class})
    private Integer businessModule;

    /**
     * 业务id
     */
    @NotNull(message = "业务id不能为空", groups = {AddGroup.class})
    private Long businessId;

    /**
     * 成果类型
     * {@link org.dromara.output.enums.AchievementTypeEnum}
     */
    @NotNull(message = "成果类型不能为空", groups = {AddGroup.class})
    private Integer achType;

    /**
     * 成果标题
     */
    private String achTitle;

}
