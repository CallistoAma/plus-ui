package org.dromara.resume.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.resume.vo.*;

import java.util.List;

/**
 * @author Xing
 */
@Data
public class ResumeDTO {

    @NotNull(message = "id不能为空", groups = {EditGroup.class})
    private Long id;

    /**
     * 用户id
     */
    @NotNull(message = "用户id不能为空", groups = {AddGroup.class, EditGroup.class})
    private Long userId;

    /**
     * 姓名
     */
    @NotBlank(message = "姓名不能为空", groups = {AddGroup.class, EditGroup.class})
    private String name;

    /**
     * 性别
     * {@link org.dromara.resume.enums.GenderEnum}
     */
    @NotNull(message = "性别不能为空", groups = {AddGroup.class, EditGroup.class})
    private Integer gender;

    /**
     * 出生年月
     */
    private String birth;

    /**
     * 单位
     */
    @NotBlank(message = "单位不能为空", groups = {AddGroup.class, EditGroup.class})
    private String organization;

    /**
     * 科室
     */
    @NotBlank(message = "科室不能为空", groups = {AddGroup.class, EditGroup.class})
    private String department;

    /**
     * 职务
     */
    private String position;

    /**
     * 职称
     */
    private String title;

    /**
     * 电话
     */
    private String telephone;

    /**
     * 邮箱
     */
    @NotBlank(message = "邮箱不能为空", groups = {AddGroup.class, EditGroup.class})
    private String email;

    /**
     * 电子签名文件id
     */
    private Long signatureOssId;

    /**
     * 是否有gcp证书
     */
    @NotNull(message = "是否有gcp证书不能为空", groups = {AddGroup.class, EditGroup.class})
    private Integer isGcp;

    /**
     * GCP证书文件id
     */
    private Long gcpOssId;

    /**
     * 是否参加GCP知识培训
     */
    private Integer isGcpTrain;

    /**
     * gcp培训情况
     * {@link org.dromara.resume.enums.GcpTrainTypeEnum}
     */
    private Integer gcpTrainType;

    /**
     * 地址
     */
    private String address;

    /**
     * 邮编
     */
    private String postcode;

    /**
     * 研究方向
     */
    private String researchDirection;

    /**
     * 教育经历
     */
    @NotEmpty
    @Valid
    private List<EduExperienceVo> eduExperienceList;

    /**
     * 工作经历
     */
    @NotEmpty
    @Valid
    private List<WorkExperienceVo> workExperienceList;

    /**
     * 临床研究经历
     */
    private List<ClinicalExperienceVo> clinicalExperienceList;

    /**
     * 获奖
     */
    private List<ResumeAwardVo> awardList;

    /**
     * gcp证书
     */
    private List<GcpVo> gcpList;

    /**
     * 学术任职
     */
    private List<AcademicPositionVo> academicPositionList;

}
