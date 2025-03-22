package org.dromara.resume.domain;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.dromara.common.mybatis.core.domain.BaseEntity;

/**
 * @author Xing
 */
@Data
@TableName("resume")
public class ResumePo extends BaseEntity {

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 姓名
     */
    private String name;

    /**
     * 性别
     * {@link org.dromara.resume.enums.GenderEnum}
     */
    private Integer gender;

    /**
     * 出生年月
     */
    private String birth;

    /**
     * 单位
     */
    private String organization;

    /**
     * 科室
     */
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
    private String email;

    /**
     * 电子签名文件id
     */
    private Long signatureOssId;

    /**
     * 是否有gcp证书
     */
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

    /**
     * gcp证书
     */
    private String gcp;

    /**
     * 学术任职
     */
    private String academicPosition;

}
