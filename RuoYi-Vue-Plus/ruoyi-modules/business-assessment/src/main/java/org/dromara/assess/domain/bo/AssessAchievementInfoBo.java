package org.dromara.assess.domain.bo;

import com.alibaba.fastjson.JSON;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.assess.domain.AssessAchievementInfo;
import org.dromara.assess.domain.AssessTable;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.BaseEntity;

import java.util.Date;

/**
 * 考核成果填写单业务对象 assess_achievement_info
 *
 * @author
 * @date 2025-03-03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = AssessAchievementInfo.class, reverseConvertGenerate = false)
public class AssessAchievementInfoBo extends BaseEntity {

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
     * 获奖成果
     */
    private JSON awardAchievements;

    /**
     * 项目课题
     */
    private JSON projectTopics;

    /**
     * 论文著作
     */
    private JSON papersWorks;

    /**
     * 平台建设
     */
   private JSON platformConstruction;

    /**
     * 知识产权
     */
    private JSON intellectualProperty;

    /**
     * 学会任职
     */
    private JSON societyPositions;

    /**
     * 重要科研成果
     */
    private JSON importantScientificAchievements;
}
