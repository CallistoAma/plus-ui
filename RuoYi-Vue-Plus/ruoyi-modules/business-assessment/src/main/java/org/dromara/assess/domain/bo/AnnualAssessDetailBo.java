package org.dromara.assess.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.assess.domain.entity.*;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.BaseEntity;

/**
 * 考核详情业务对象 assess_detail
 *
 * @author
 * @date 2025-03-03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = AnnualAssessDetail.class, reverseConvertGenerate = false)
public class AnnualAssessDetailBo extends BaseEntity {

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
     * 教学工作量表
     */
    private TeachingBo teaching;

    /**
     * 教学成果表
     */
    private TeachingAchBo teachingAch;

    /**
     * 科研成果表
     */
    private ResearchBo research;

    /**
     * 平台建设及人才计划表
     */
    private PlatformBo platform;

    /**
     * 公共服务表
     */
    private ServiceBo service;

}
