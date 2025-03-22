package org.dromara.resume.dto;

import lombok.Data;

/**
 * @author Xing
 */
@Data
public class ListResumeDto {

    /**
     * 姓名
     */
    private String name;

    /**
     * 科室
     */
    private String department;

    /**
     * 职务
     */
    private String position;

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
     * 获奖
     */
    private String award;

    /**
     * 学术任职
     */
    private String academicPosition;

}
