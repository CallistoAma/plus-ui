package org.dromara.appointment.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import org.dromara.appointment.domain.AchievementInfo;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 业绩成果业务对象
 *
 * @author
 * @date 2025-03-08
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = AchievementInfo.class, reverseConvertGenerate = false)
public class AchievementInfoBo extends BaseEntity {

    /**
     * id 字段，作为主键，自增整数类型
     */
    private Integer id;

    /**
     * 用户 ID
     */
    private Integer userid;

    /**
     * 职位 ID
     */
    private Integer positionid;

    /**
     * 获奖成果，使用 JSON 类型存储相关数据
     */
    private String award_achievements;

    /**
     * 项目课题，使用 JSON 类型存储相关数据
     */
    private String project_topics;

    /**
     * 论文著作，使用 JSON 类型存储相关数据
     */
    private String papers_works;

    /**
     * 平台建设，使用 JSON 类型存储相关数据
     */
    private String platform_construction;

    /**
     * 知识产权，使用 JSON 类型存储相关数据
     */
    private String intellectual_property;

    /**
     * 学会任职，使用 JSON 类型存储相关数据
     */
    private String society_positions;

    /**
     * 重要科研成果，使用 JSON 类型存储相关数据
     */
    private String important_scientific_achievements;

    /**
     * 其他信息，使用 JSON 类型存储相关数据
     */
    private String other_info;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 扩展 JSON 数据
     */
    private String extJson;

    /**
     * 备用字段 1
     */
    private String standby1;

    /**
     * 备用字段 2
     */
    private String standby2;
}
