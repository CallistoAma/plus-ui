package org.dromara.todolist.domain.bo;

import org.dromara.todolist.domain.TodolistProfessorDetail;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 教授聘任详细信息业务对象 todolist_professor_detail
 *
 * @author YangRong Lan
 * @date 2025-02-26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = TodolistProfessorDetail.class, reverseConvertGenerate = false)
public class TodolistProfessorDetailBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 申请人名称
     */
    @NotBlank(message = "申请人名称不能为空", groups = { AddGroup.class, EditGroup.class })
    @Pattern(
        regexp = "^[\\u4e00-\\u9fa5a-zA-Z]+$", // 只允许中文和英文
        message = "姓名只能包含中英文字符" // 自定义错误消息
    )
    private String name;

    /**
     * 性别
     */
    @NotBlank(message = "性别不能为空", groups = { AddGroup.class, EditGroup.class })
    private String sex;

    /**
     * 国籍/地区
     */
    @NotBlank(message = "国籍/地区不能为空", groups = { AddGroup.class, EditGroup.class })
    private String region;

    /**
     * 出生日期
     */
    @NotNull(message = "出生日期不能为空", groups = { AddGroup.class, EditGroup.class })
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date birthDay;

    /**
     * 民族
     */
    private String nationality;

    /**
     * 籍贯
     */
    private String nativePlace;

    /**
     * 联系电话
     */
    @Pattern(
        regexp="^(1[3-9]\\d{9})|((\\(\\d{3,4}\\)|\\d{3,4}-)?\\d{7,8})$",
        message="电话格式有误，请重新输入"
    )
    private String phone;

    /**
     * 电子邮箱
     */
    @Pattern(
        regexp="^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$",
        message="邮箱格式有误，请重新输入"
    )
    private String email;

    /**
     * 证件类型
     */
    private String licenseType;

    /**
     * 婚姻状况
     */
    private String maritalStatus;

    /**
     * 通讯地址
     */
    private String contactAddress;

    /**
     * 是否内部人员
     */
    private String insider;

    /**
     * 聘任类型
     */
    private String recruitType;

    /**
     * 聘任部门
     */
    private String recruitDept;

    /**
     * 应聘学科
     */
    private String subject;

    /**
     * 应聘岗位
     */
    private String position;

    /**
     * 申请方式
     */
    private String applyMethod;

    /**
     * 研究方向或专业方向
     */
    private String researchDirection;

    /**
     * 最高学历
     */
    private String highestEducation;

    /**
     * 主动对接国家或地方战略需求，承担科技攻关科研情况
     */
    private String researchPerformance1;

    /**
     * 阐述科研业绩中代表性成果的创新点和意义
     */
    private String researchPerformance2;

    /**
     * 校内担任社会工作及服务工作情况

     */
    private String socialPerformance1;

    /**
     * 校外担任社会工作及服务工作情况
     */
    private String socialPerformance2;

    /**
     * 从事科技开发、成果推广、科技扶贫等情况及证明材料
     */
    private String socialPerformance3;

    /**
     * 重要学术组织任职及重要学术报告
     */
    private String socialPerformance4;

    /**
     * 外语掌握情况
     */
    private String selfIntroduction1;

    /**
     * 个人思想政治表现、立德树人情况
     */
    private String selfIntroduction2;

    /**
     * 教学科研、社会服务和继续教育等情况
     */
    private String selfIntroduction3;

    /**
     * 教学科研（专任教师）/技术支撑（实验技术人员）等工作计划
     */
    private String selfIntroduction4;

    /**
     * 申报承诺
     */
    private String selfIntroduction5;

    /**
     * 教育背景（从本科/专科填起）
     */
    private String educationBackgroundWorkExperience1;

    /**
     *
工作简历
     */
    private String educationBackgroundWorkExperience2;

    /**
     * 教学情况
     */
    private String teachingSituation1;

    /**
     * 教学项目
     */
    private String teachingSituation2;

    /**
     * 教学奖项
     */
    private String teachingSituation3;

    /**
     * 科研项目
     */
    private String researchSituation1;

    /**
     * 论文情况
     */
    private String researchSituation2;

    /**
     * 著作情况
     */
    private String researchSituation3;

    /**
     * 科研奖项
     */
    private String researchSituation4;

    /**
     * 科研项目到校经费
     */
    private String researchSituation5;

    /**
     *
咨询报告及采纳类成果
     */
    private String researchSituation6;

    /**
     * 各类专利及软件著作权
     */
    private String researchSituation7;

    /**
     * 其他业绩
     */
    private String other1;

    /**
     * 班主任和辅导员任职经历
     */
    private String other2;

    /**
     * 配偶信息
     */
    private String other3;


}
