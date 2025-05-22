package org.dromara.resume.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.dromara.common.mybatis.core.domain.BaseEntity;

import java.util.Date;

/**
 * @author Xing
 */
@Data
@TableName("resume")
public class ResumePo extends BaseEntity {

    /**
     * 自增主键，用于唯一标识每条记录
     */
    private Integer id;

    /**
     * 用户id
     */
    private Long userId;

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
    @TableField("birthDate")
    private Date birthDate;

    /**
     * 出生年月
     */
    private String birth;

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
    @TableField("position")
    private String major;

    /**
     * 联系电话，最长 20 个字符
     */
    @TableField("position")
    private String contactPhone;

    /**
     * 联系电话（新增）
     */
    private String telephone;

    /**
     * 邮箱，最长 255 个字符
     */
    private String email;

    /**
     * 部门，最长 255 个字符
     */
    private String department;

    /**
     * 所在单位
     */
    private String organization;

    /**
     * 所在科室
     */
    @TableField("position")
    private String departmentNew;

    /**
     * 地址，最长 255 个字符
     */
    private String address;

    /**
     * 邮编
     */
    private String postcode;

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
     * 专业技术职务（新增）
     */
    private String position;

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
     * 职称（新增）
     */
    private String title;

    /**
     * 职称获取信息，最长 255 个字符
     */
    @TableField("titleObtainedInfo")
    private String titleObtainedInfo;

    /**
     * 是否有教师资格证
     */
    @TableField(" hasTeacherCertificate")
    private Boolean hasTeacherCertificate;

    /**
     * 是否有培训证书
     */
    @TableField("hasTrainingCertificate")
    private Boolean hasTrainingCertificate;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 扩展 JSON 信息
     */
    @TableField("extJson")
    private String extJson;

    /**
     * 备用字段 1
     */
    private String standby1;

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
     * 创建用户
     */
    @TableField("createUser")
    private String createUser;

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
     * 修改时间
     */
    @TableField("modifyTime")
    private Date modifyTime;

    /**
     * 修改用户
     */
    @TableField("modifyUser")
    private String modifyUser;

    /**
     * 删除标志
     */
    @TableField("delFlag")
    private Integer delFlag;

    /**
     * 电子签名文件id
     */
    private Long signatureOssId;

    /**
     * 是否获取GCP证书
     */
    private Integer isGcp;

    /**
     * GCP证书文件id
     */
    private Long gcpOssId;

    /**
     * 参加GCP知识培训
     */
    private Integer isGcpTrain;

    /**
     * gcp培训情况
     */
    private Integer gcpTrainType;

    /**
     * 研究方向
     */
    private String researchDirection;

    /**
     * 教育经历
     */
    private String eduExperience;

    /**
     * 工作经历
     */
    private String workExperience;

    /**
     * 临床研究经历
     */
    private String clinicalExperience;

    /**
     * 获奖
     */
    private String award;

//    /**
//     * gcp证书
//     */
//    private String gcp;

    /**
     * 学术任职
     */
    private String academicPosition;

}
