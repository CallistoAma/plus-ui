package org.dromara.appointment.domain.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 预约岗位导入值对象
 *
 * @author YourName
 * @date 2025-02-15
 */
@Data
public class PositionImportVo {

    /**
     * 单位名称，最大长度 255，不允许为空
     */
    @ExcelProperty("单位名称")
    private String unitName;

    /**
     * 岗位类别，最大长度 255
     */
    @ExcelProperty("岗位类别")
    private String jobCategory;

    /**
     * 岗位名称，最大长度 255，不允许为空
     */
    @ExcelProperty("岗位名称")
    private String jobName;

    /**
     * 岗位名称，最大长度 255，不允许为空
     */
    @ExcelProperty("职位名称")
    private Integer positionName;

    /**
     * 部门id
     */
    @ExcelProperty("部门id")
    private Long deptId;

    /**
     * 依托的人才计划，最大长度 255
     */
    @ExcelProperty("依托的人才计划")
    private String talentProgram;

    /**
     * 设岗学科，最大长度 255
     */
    @ExcelProperty("设岗学科")
    private String discipline;

    /**
     * 联系人，最大长度 255
     */
    @ExcelProperty("联系人")
    private String contactPerson;

    /**
     * 联系方式，最大长度 255
     */
    @ExcelProperty("联系方式")
    private String contactInfo;

    /**
     * 创建时间，默认为当前时间戳
     */
    @ExcelProperty("创建时间")
    private Date creationTime;

    /**
     * 截止时间
     */
    @ExcelProperty("截止时间")
    private Date deadline;

    /**
     * 岗位要求，使用 TEXT 类型存储较长的文本内容
     */
    @ExcelProperty("岗位要求")
    private String jobRequirements;

    /**
     * 学历要求
     */
    private String educational_requirements;

    /**
     * 学位要求
     */
    private String degree_requirements;

    /**
     * 应聘方式
     */
    private String apply_way;

    /**
     * 备注
     */
    private String other;
}
