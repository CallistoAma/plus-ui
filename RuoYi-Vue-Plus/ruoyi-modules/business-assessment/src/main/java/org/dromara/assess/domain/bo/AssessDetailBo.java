package org.dromara.assess.domain.bo;

import jakarta.validation.Valid;
import org.dromara.assess.domain.AssessDetail;
import org.dromara.assess.domain.AssessPersonInfo;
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
 * 考核详情业务对象 assess_detail
 *
 * @author
 * @date 2025-03-03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = AssessDetail.class, reverseConvertGenerate = false)
public class AssessDetailBo extends BaseEntity {

    /**
     * 序号
     */
    @NotNull(message = "序号不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 考核id
     */
    @NotNull(message = "考核id不能为空", groups = { EditGroup.class })
    private Long assessId;

    /**
     * 用户id
     */
    @NotNull(message = "用户id不能为空", groups = { EditGroup.class })
    private Long userId;

    /**
     * 考核状态
     */
    private Long assessStatus;

    /**
     * 个人信息表
     */
    @Valid
    @NotNull(message = "个人信息表不能为空", groups = {AddGroup.class, EditGroup.class})
    private AssessPersonInfoBo personInfoBo;

    /**
     * 教学工作量表
     */
    @Valid
    @NotNull(message = "教学工作量表不能为空", groups = {AddGroup.class, EditGroup.class})
    private AssessTeachInfoBo teachBo;

    /**
     * 成果表
     */
    @Valid
    @NotNull(message = "成果表不能为空", groups = {AddGroup.class, EditGroup.class})
    private AssessAchievementInfoBo achievementBo;

    /**
     * 自我评价表
     */
    @Valid
    @NotNull(message = "自我评价表不能为空", groups = {AddGroup.class, EditGroup.class})
    private AssessSelfAppraiseBo assessSelfAppraiseBo;

}
