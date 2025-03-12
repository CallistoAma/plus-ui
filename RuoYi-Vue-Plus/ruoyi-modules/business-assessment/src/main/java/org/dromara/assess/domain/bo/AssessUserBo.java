package org.dromara.assess.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.assess.domain.AssessUser;
import org.dromara.assess.domain.AssessTable;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.BaseEntity;

import java.util.Date;

/**
 * 考核业务对象 assess_user
 *
 * @author Lion Li
 * @date 2025-03-03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = AssessUser.class, reverseConvertGenerate = false)
public class AssessUserBo extends BaseEntity {

    /**
     * 序号
     */
    @NotNull(message = "序号不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 考核id号
     */
    private Long assessId;

    /**
     * 用户id号
     */
    private Long userId;

    /**
     * 考核状态
     */
    private Long assessState;
}
