package org.dromara.appointment.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.appointment.domain.PersonInfo;

import java.util.Date;

/**
 * 人员信息值对象
 *
 * @author
 * @date 2025-03-06
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PersonInfo.class)
public class PersonInfoVo {

    /**
     * 自增主键，用于唯一标识每条记录
     */
    private Integer id;

    /**
     * 姓名，最长 255 个字符
     */
    private String name;

    /**
     * 性别，最长 10 个字符
     */
    private String gender;

    /**
     * 国籍，最长 255 个字符
     */
    private String nationality;

    /**
     * 出生日期
     */
    private Date birthDate;

    /**
     * 籍贯，最长 255 个字符
     */
    private String nativePlace;

    /**
     * 身份证号，最长 255 个字符
     */
    private String idNumber;

    /**
     * 民族，最长 255 个字符
     */
    private String ethnicity;

    /**
     * 政治面貌，最长 255 个字符
     */
    private String politicalStatus;

    /**
     * 毕业院校，最长 255 个字符
     */
    private String graduatedSchool;

    /**
     * 最高学历，最长 255 个字符
     */
    private String highestEducation;

    /**
     * 最高学位，最长 255 个字符
     */
    private String highestDegree;

    /**
     * 专业，最长 255 个字符
     */
    private String major;

    /**
     * 联系电话，最长 20 个字符
     */
    private String contactPhone;

    /**
     * 邮箱，最长 255 个字符
     */
    private String email;

    /**
     * 部门，最长 255 个字符
     */
    private String department;

    /**
     * 地址，最长 255 个字符
     */
    private String address;

    /**
     * 行政职务，最长 255 个字符
     */
    private String administrativePosition;

    /**
     * 专业技术职务，最长 255 个字符
     */
    private String professionalPosition;

    /**
     * 入职日期
     */
    private Date startDate;

    /**
     * 是否有职称
     */
    private Boolean hasTeachingTitle;

    /**
     * 职称，最长 255 个字符
     */
    private String teachingTitle;

    /**
     * 职称获取信息，最长 255 个字符
     */
    private String titleObtainedInfo;

    /**
     * 是否有教师资格证
     */
    private Boolean hasTeacherCertificate;

    /**
     * 是否有培训证书
     */
    private Boolean hasTrainingCertificate;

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
}
