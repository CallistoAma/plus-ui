package org.dromara.appointment.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import org.dromara.appointment.domain.Position;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 预约岗位业务对象
 *
 * @author YourName
 * @date 2025-02-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = Position.class, reverseConvertGenerate = false)
public class PositionBo extends BaseEntity {

    /**
     * 岗位id，自增主键
     */
    private Integer positionId;

    /**
     * 单位名称，最大长度 255，不允许为空
     */
    private String unitName;

    /**
     * 岗位类别，最大长度 255
     */
    private String jobCategory;

    /**
     * 岗位名称，最大长度 255，不允许为空
     */
    private String jobName;

    /**
     * 职位名称名称，最大长度 255，不允许为空
     */
    private Integer positionName;

    /**
     * 部门id
     */
    private Long deptId;

    /**
     * 依托的人才计划，最大长度 255
     */
    private String talentProgram;

    /**
     * 设岗学科，最大长度 255
     */
    private String discipline;

    /**
     * 联系人，最大长度 255
     */
    private String contactPerson;

    /**
     * 联系方式，最大长度 255
     */
    private String contactInfo;

    /**
     * 创建时间，默认为当前时间戳
     */
    private Date creationTime;

    /**
     * 截止时间
     */
    private Date deadline;

    /**
     * 岗位要求，使用 TEXT 类型存储较长的文本内容
     */
    private String jobRequirements;
}
