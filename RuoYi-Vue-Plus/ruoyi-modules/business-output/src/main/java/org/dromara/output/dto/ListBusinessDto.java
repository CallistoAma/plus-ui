package org.dromara.output.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.dromara.common.core.validate.AddGroup;

/**
 * @author Xing
 */
@Data
public class ListBusinessDto {

    /**
     * 成果类型
     * {@link org.dromara.output.enums.AchievementTypeEnum}
     */
    @NotNull(message = "成果类型不能为空", groups = {AddGroup.class})
    private Integer achType;

    /**
     * 成果id
     */
    @NotNull(message = "成果id不能为空", groups = {AddGroup.class})
    private Long originalId;
}
