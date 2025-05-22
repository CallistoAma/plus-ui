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
     * 系（所、平台、流动站）
     */
    private Integer positionName;

    /**
     * 部门id
     */
    private Long deptId;

    /**
     * 岗位编码，最大长度 255
     */
    private String talentProgram;

    /**
     * 研究方向，最大长度 255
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

    /**
     * 学历要求，最大长度 255
     */
    private String educationalRequirements;

    /**
     * 学位要求，最大长度 255
     */
    private String degreeRequirements;

    /**
     * 应聘方式，最大长度 255
     */
    private String applyWay;

    /**
     * 备注，最大长度 255
     */
    private String other;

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

    private String ext1;

    private String ext2;
}
