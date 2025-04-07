package org.dromara.appointment.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 人员信息实体类
 *
 * @author
 * @date 2025-03-06
 */
@Data
@TableName("person_info")
public class PersonInfo {
    /**
     * 自增主键，用于唯一标识每条记录
     */
    @TableId(type = IdType.AUTO, value = "id")
    private Integer id;

    /**
     * 姓名，最长 255 个字符
     */
    @TableField("name")
    private String name;

    /**
     * 性别，最长 10 个字符
     */
    @TableField("gender")
    private String gender;

    /**
     * 国籍，最长 255 个字符
     */
    @TableField("nationality")
    private String nationality;

    /**
     * 出生日期
     */
    @TableField("birthDate")
    private Date birthDate;

    /**
     * 籍贯，最长 255 个字符
     */
    @TableField("nativePlace")
    private String nativePlace;

    /**
     * 身份证号，最长 255 个字符
     */
    @TableField("idNumber")
    private String idNumber;

    /**
     * 民族，最长 255 个字符
     */
    @TableField("ethnicity")
    private String ethnicity;

    /**
     * 政治面貌，最长 255 个字符
     */
    @TableField("politicalStatus")
    private String politicalStatus;

    /**
     * 毕业院校，最长 255 个字符
     */
    @TableField("graduatedSchool")
    private String graduatedSchool;

    /**
     * 最高学历，最长 255 个字符
     */
    @TableField("highestEducation")
    private String highestEducation;

    /**
     * 最高学位，最长 255 个字符
     */
    @TableField("highestDegree")
    private String highestDegree;

    /**
     * 专业，最长 255 个字符
     */
    @TableField("major")
    private String major;

    /**
     * 联系电话，最长 20 个字符
     */
    @TableField("contactPhone")
    private String contactPhone;

    /**
     * 邮箱，最长 255 个字符
     */
    @TableField("email")
    private String email;

    /**
     * 部门，最长 255 个字符
     */
    @TableField("department")
    private String department;

    /**
     * 地址，最长 255 个字符
     */
    @TableField("address")
    private String address;

    /**
     * 行政职务，最长 255 个字符
     */
    @TableField("administrativePosition")
    private String administrativePosition;

    /**
     * 专业技术职务，最长 255 个字符
     */
    @TableField("professionalPosition")
    private String professionalPosition;

    /**
     * 入职日期
     */
    @TableField("startDate")
    private Date startDate;

    /**
     * 是否有职称
     */
    @TableField("hasTeachingTitle")
    private Boolean hasTeachingTitle;

    /**
     * 职称，最长 255 个字符
     */
    @TableField("teachingTitle")
    private String teachingTitle;

    /**
     * 职称获取信息，最长 255 个字符
     */
    @TableField("titleObtainedInfo")
    private String titleObtainedInfo;

    /**
     * 是否有教师资格证
     */
    @TableField("hasTeacherCertificate")
    private Boolean hasTeacherCertificate;

    /**
     * 是否有培训证书
     */
    @TableField("hasTrainingCertificate")
    private Boolean hasTrainingCertificate;

    /**
     * 创建者
     */
    @TableField("createBy")
    private Long createBy;

    /**
     * 创建时间
     */
    @TableField("createTime")
    private Date createTime;

    /**
     * 更新者
     */
    @TableField("updateBy")
    private Long updateBy;

    /**
     * 更新时间
     */
    @TableField("updateTime")
    private Date updateTime;

    /**
     * 删除标志
     */
    @TableField("delFlag")
    private Integer delFlag;
}
