package org.dromara.appointment.domain.bo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import org.dromara.appointment.domain.PersonInfo;
import org.dromara.appointment.domain.vo.ClinicalExperienceVo;
import org.dromara.appointment.domain.vo.EduExperienceVo;
import org.dromara.appointment.domain.vo.ResumeAwardVo;
import org.dromara.appointment.domain.vo.WorkExperienceVo;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;
import java.util.List;

/**
 * 人员信息业务对象
 *
 * @author
 * @date 2025-03-06
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PersonInfo.class, reverseConvertGenerate = false)
public class PersonInfoBo extends BaseEntity {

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
    @NotBlank(message = "申请人名称不能为空", groups = { AddGroup.class, EditGroup.class })
    @Pattern(
            regexp = "^[\\u4e00-\\u9fa5a-zA-Z]+$", // 只允许中文和英文
            message = "姓名只能包含中英文字符" // 自定义错误消息
    )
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
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date birthDate;

    /**
     * 出生年月
     */
    private String birth;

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
    @Pattern(
            regexp="^(1[3-9]\\d{9})|((\\(\\d{3,4}\\)|\\d{3,4}-)?\\d{7,8})$",
            message="电话格式有误，请重新输入"
    )
    private String contactPhone;

    /**
     * 联系电话（新增）
     */
    private String telephone;

    /**
     * 邮箱，最长 255 个字符
     */
    @Email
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
    private String administrativePosition;

    /**
     * 专业技术职务，最长 255 个字符
     */
    private String professionalPosition;

    /**
     * 专业技术职务（新增）
     */
    private String position;

    /**
     * 入职日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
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
     * 职称（新增）
     */
    private String title;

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
     * 状态
     */
    private Integer status;

    /**
     * 扩展 JSON 信息
     */
    private String extJson;

    /**
     * 备用字段 1
     */
    private String standby1;

    /**
     * 创建者
     */
    private Long createBy;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 创建用户
     */
    private String createUser;

    /**
     * 更新者
     */
    private Long updateBy;

    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 修改时间
     */
    private Date modifyTime;

    /**
     * 修改用户
     */
    private String modifyUser;

    /**
     * 删除标志
     */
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
    private List<EduExperienceVo> eduExperienceList;

    /**
     * 工作经历
     */
    private List<WorkExperienceVo> workExperienceList;

    /**
     * 临床研究经历
     */
    private List<ClinicalExperienceVo> clinicalExperienceList;

    /**
     * 获奖
     */
    private List<ResumeAwardVo> awardList;
}
