package org.dromara.appointment.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.appointment.domain.AchievementInfo;

import java.util.Date;

/**
 * 业绩成果值对象
 *
 * @author
 * @date 2025-03-08
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = AchievementInfo.class)
public class AchievementInfoVo {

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
     * 创建者
     */
    private Long createBy;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新者
     */
    private Long updateBy;

    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 删除标志
     */
    private Integer delFlag;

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
