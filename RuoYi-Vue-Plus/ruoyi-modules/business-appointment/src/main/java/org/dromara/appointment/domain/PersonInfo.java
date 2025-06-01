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
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    public String getBirth() {
        return birth;
    }

    public void setBirth(String birth) {
        this.birth = birth;
    }

    public String getNativePlace() {
        return nativePlace;
    }

    public void setNativePlace(String nativePlace) {
        this.nativePlace = nativePlace;
    }

    public String getIdNumber() {
        return idNumber;
    }

    public void setIdNumber(String idNumber) {
        this.idNumber = idNumber;
    }

    public String getEthnicity() {
        return ethnicity;
    }

    public void setEthnicity(String ethnicity) {
        this.ethnicity = ethnicity;
    }

    public String getPoliticalStatus() {
        return politicalStatus;
    }

    public void setPoliticalStatus(String politicalStatus) {
        this.politicalStatus = politicalStatus;
    }

    public String getGraduatedSchool() {
        return graduatedSchool;
    }

    public void setGraduatedSchool(String graduatedSchool) {
        this.graduatedSchool = graduatedSchool;
    }

    public String getHighestEducation() {
        return highestEducation;
    }

    public void setHighestEducation(String highestEducation) {
        this.highestEducation = highestEducation;
    }

    public String getHighestDegree() {
        return highestDegree;
    }

    public void setHighestDegree(String highestDegree) {
        this.highestDegree = highestDegree;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public String getContactPhone() {
        return contactPhone;
    }

    public void setContactPhone(String contactPhone) {
        this.contactPhone = contactPhone;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getOrganization() {
        return organization;
    }

    public void setOrganization(String organization) {
        this.organization = organization;
    }

    public String getDepartmentNew() {
        return departmentNew;
    }

    public void setDepartmentNew(String departmentNew) {
        this.departmentNew = departmentNew;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPostcode() {
        return postcode;
    }

    public void setPostcode(String postcode) {
        this.postcode = postcode;
    }

    public String getAdministrativePosition() {
        return administrativePosition;
    }

    public void setAdministrativePosition(String administrativePosition) {
        this.administrativePosition = administrativePosition;
    }

    public String getProfessionalPosition() {
        return professionalPosition;
    }

    public void setProfessionalPosition(String professionalPosition) {
        this.professionalPosition = professionalPosition;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Boolean getHasTeachingTitle() {
        return hasTeachingTitle;
    }

    public void setHasTeachingTitle(Boolean hasTeachingTitle) {
        this.hasTeachingTitle = hasTeachingTitle;
    }

    public String getTeachingTitle() {
        return teachingTitle;
    }

    public void setTeachingTitle(String teachingTitle) {
        this.teachingTitle = teachingTitle;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTitleObtainedInfo() {
        return titleObtainedInfo;
    }

    public void setTitleObtainedInfo(String titleObtainedInfo) {
        this.titleObtainedInfo = titleObtainedInfo;
    }

    public Boolean getHasTeacherCertificate() {
        return hasTeacherCertificate;
    }

    public void setHasTeacherCertificate(Boolean hasTeacherCertificate) {
        this.hasTeacherCertificate = hasTeacherCertificate;
    }

    public Boolean getHasTrainingCertificate() {
        return hasTrainingCertificate;
    }

    public void setHasTrainingCertificate(Boolean hasTrainingCertificate) {
        this.hasTrainingCertificate = hasTrainingCertificate;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getExtJson() {
        return extJson;
    }

    public void setExtJson(String extJson) {
        this.extJson = extJson;
    }

    public String getStandby1() {
        return standby1;
    }

    public void setStandby1(String standby1) {
        this.standby1 = standby1;
    }

    public Long getCreateBy() {
        return createBy;
    }

    public void setCreateBy(Long createBy) {
        this.createBy = createBy;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getCreateUser() {
        return createUser;
    }

    public void setCreateUser(String createUser) {
        this.createUser = createUser;
    }

    public Long getUpdateBy() {
        return updateBy;
    }

    public void setUpdateBy(Long updateBy) {
        this.updateBy = updateBy;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public Date getModifyTime() {
        return modifyTime;
    }

    public void setModifyTime(Date modifyTime) {
        this.modifyTime = modifyTime;
    }

    public String getModifyUser() {
        return modifyUser;
    }

    public void setModifyUser(String modifyUser) {
        this.modifyUser = modifyUser;
    }

    public Integer getDelFlag() {
        return delFlag;
    }

    public void setDelFlag(Integer delFlag) {
        this.delFlag = delFlag;
    }

    public Long getSignatureOssId() {
        return signatureOssId;
    }

    public void setSignatureOssId(Long signatureOssId) {
        this.signatureOssId = signatureOssId;
    }

    public Integer getIsGcp() {
        return isGcp;
    }

    public void setIsGcp(Integer isGcp) {
        this.isGcp = isGcp;
    }

    public Long getGcpOssId() {
        return gcpOssId;
    }

    public void setGcpOssId(Long gcpOssId) {
        this.gcpOssId = gcpOssId;
    }

    public Integer getIsGcpTrain() {
        return isGcpTrain;
    }

    public void setIsGcpTrain(Integer isGcpTrain) {
        this.isGcpTrain = isGcpTrain;
    }

    public Integer getGcpTrainType() {
        return gcpTrainType;
    }

    public void setGcpTrainType(Integer gcpTrainType) {
        this.gcpTrainType = gcpTrainType;
    }

    public String getResearchDirection() {
        return researchDirection;
    }

    public void setResearchDirection(String researchDirection) {
        this.researchDirection = researchDirection;
    }

    public String getEduExperience() {
        return eduExperience;
    }

    public void setEduExperience(String eduExperience) {
        this.eduExperience = eduExperience;
    }

    public String getWorkExperience() {
        return workExperience;
    }

    public void setWorkExperience(String workExperience) {
        this.workExperience = workExperience;
    }

    public String getClinicalExperience() {
        return clinicalExperience;
    }

    public void setClinicalExperience(String clinicalExperience) {
        this.clinicalExperience = clinicalExperience;
    }

    public String getAward() {
        return award;
    }

    public void setAward(String award) {
        this.award = award;
    }

    public String getAcademicPosition() {
        return academicPosition;
    }

    public void setAcademicPosition(String academicPosition) {
        this.academicPosition = academicPosition;
    }

    /**
     * 自增主键，用于唯一标识每条记录
     */
    @TableId(type = IdType.AUTO, value = "id")
    private Integer id;

    /**
     * 用户id
     */
    @TableField("user_id")
    private Long userId;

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
     * 出生年月
     */
    @TableField("birth")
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
     * 联系电话（新增）
     */
    @TableField("telephone")
    private String telephone;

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
     * 所在单位
     */
    @TableField("organization")
    private String organization;

    /**
     * 所在科室
     */
    @TableField("department")
    private String departmentNew;

    /**
     * 地址，最长 255 个字符
     */
    @TableField("address")
    private String address;

    /**
     * 邮编
     */
    @TableField("postcode")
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
    @TableField("position")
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
    @TableField("title")
    private String title;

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
     * 状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 扩展 JSON 信息
     */
    @TableField("extJson")
    private String extJson;

    /**
     * 备用字段 1
     */
    @TableField("standby1")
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
    @TableField("signature_oss_id")
    private Long signatureOssId;

    /**
     * 是否获取GCP证书
     */
    @TableField("is_gcp")
    private Integer isGcp;

    /**
     * GCP证书文件id
     */
    @TableField("gcp_oss_id")
    private Long gcpOssId;

    /**
     * 参加GCP知识培训
     */
    @TableField("is_gcp_train")
    private Integer isGcpTrain;

    /**
     * gcp培训情况
     */
    @TableField("gcp_train_type")
    private Integer gcpTrainType;

    /**
     * 研究方向
     */
    @TableField("research_direction")
    private String researchDirection;

    /**
     * 教育经历
     */
    @TableField("edu_experience")
    private String eduExperience;

    /**
     * 工作经历
     */
    @TableField("work_experience")
    private String workExperience;

    /**
     * 临床研究经历
     */
    @TableField("clinical_experience")
    private String clinicalExperience;

    /**
     * 获奖
     */
    @TableField("award")
    private String award;

    /**
     * 学术任职
     */
    @TableField("academic_position")
    private String academicPosition;
}
