package org.dromara.todolist.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.todolist.domain.TodolistProfessorDetail;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 教授聘任详细信息视图对象 todolist_professor_detail
 *
 * @author YangRong Lan
 * @date 2025-02-26
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = TodolistProfessorDetail.class)
public class TodolistProfessorDetailVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    private Long id;

    /**
     * 申请人名称
     */
    @ExcelProperty(value = "申请人名称")
    private String name;

    /**
     * 性别
     */
    @ExcelProperty(value = "性别")
    private String sex;

    /**
     * 国籍/地区
     */
    @ExcelProperty(value = "国籍/地区")
    private String region;

    /**
     * 出生日期
     */
    @ExcelProperty(value = "出生日期")
    private Date birthDay;

    /**
     * 民族
     */
    @ExcelProperty(value = "民族")
    private String nationality;

    /**
     * 籍贯
     */
    @ExcelProperty(value = "籍贯")
    private String nativePlace;

    /**
     * 联系电话
     */
    @ExcelProperty(value = "联系电话")
    private String phone;

    /**
     * 电子邮箱
     */
    @ExcelProperty(value = "电子邮箱")
    private String email;

    /**
     * 证件类型
     */
    @ExcelProperty(value = "证件类型")
    private String licenseType;

    /**
     * 婚姻状况
     */
    @ExcelProperty(value = "婚姻状况")
    private String maritalStatus;

    /**
     * 通讯地址
     */
    @ExcelProperty(value = "通讯地址")
    private String contactAddress;

    /**
     * 是否内部人员
     */
    @ExcelProperty(value = "是否内部人员")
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
    @ExcelProperty(value = "应聘学科")
    private String subject;

    /**
     * 应聘岗位
     */
    @ExcelProperty(value = "应聘岗位")
    private String position;

    /**
     * 申请方式
     */
    @ExcelProperty(value = "申请方式")
    private String applyMethod;

    /**
     * 研究方向或专业方向
     */
    @ExcelProperty(value = "研究方向或专业方向")
    private String researchDirection;

    /**
     * 最高学历
     */
    @ExcelProperty(value = "最高学历")
    private String highestEducation;

    /**
     * 主动对接国家或地方战略需求，承担科技攻关科研情况
     */
    @ExcelProperty(value = "主动对接国家或地方战略需求，承担科技攻关科研情况")
    private String researchPerformance1;

    /**
     * 阐述科研业绩中代表性成果的创新点和意义
     */
    @ExcelProperty(value = "阐述科研业绩中代表性成果的创新点和意义")
    private String researchPerformance2;

    /**
     * 校内担任社会工作及服务工作情况

     */
    @ExcelProperty(value = "校内担任社会工作及服务工作情况")
    private String socialPerformance1;

    /**
     * 校外担任社会工作及服务工作情况
     */
    @ExcelProperty(value = "校外担任社会工作及服务工作情况")
    private String socialPerformance2;

    /**
     * 从事科技开发、成果推广、科技扶贫等情况及证明材料
     */
    @ExcelProperty(value = "从事科技开发、成果推广、科技扶贫等情况及证明材料")
    private String socialPerformance3;

    /**
     * 重要学术组织任职及重要学术报告
     */
    @ExcelProperty(value = "重要学术组织任职及重要学术报告")
    private String socialPerformance4;

    /**
     * 外语掌握情况
     */
    @ExcelProperty(value = "外语掌握情况")
    private String selfIntroduction1;

    /**
     * 个人思想政治表现、立德树人情况
     */
    @ExcelProperty(value = "个人思想政治表现、立德树人情况")
    private String selfIntroduction2;

    /**
     * 教学科研、社会服务和继续教育等情况
     */
    @ExcelProperty(value = "教学科研、社会服务和继续教育等情况")
    private String selfIntroduction3;

    /**
     * 教学科研（专任教师）/技术支撑（实验技术人员）等工作计划
     */
    @ExcelProperty(value = "教学科研", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "专=任教师")
    private String selfIntroduction4;

    /**
     * 申报承诺
     */
    @ExcelProperty(value = "申报承诺")
    private String selfIntroduction5;

    /**
     * 教育背景（从本科/专科填起）
     */
    @ExcelProperty(value = "教育背景", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "从=本科/专科填起")
    private String educationBackgroundWorkExperience1;

    /**
     *
工作简历
     */
    @ExcelProperty(value = " 工作简历 ")
    private String educationBackgroundWorkExperience2;

    /**
     * 教学情况
     */
    @ExcelProperty(value = "教学情况")
    private String teachingSituation1;

    /**
     * 教学项目
     */
    @ExcelProperty(value = "教学项目")
    private String teachingSituation2;

    /**
     * 教学奖项
     */
    @ExcelProperty(value = "教学奖项")
    private String teachingSituation3;

    /**
     * 科研项目
     */
    @ExcelProperty(value = "科研项目")
    private String researchSituation1;

    /**
     * 论文情况
     */
    @ExcelProperty(value = "论文情况")
    private String researchSituation2;

    /**
     * 著作情况
     */
    @ExcelProperty(value = "著作情况")
    private String researchSituation3;

    /**
     * 科研奖项
     */
    @ExcelProperty(value = "科研奖项")
    private String researchSituation4;

    /**
     * 科研项目到校经费
     */
    @ExcelProperty(value = "科研项目到校经费")
    private String researchSituation5;

    /**
     *
咨询报告及采纳类成果
     */
    @ExcelProperty(value = " 咨询报告及采纳类成果")
    private String researchSituation6;

    /**
     * 各类专利及软件著作权
     */
    @ExcelProperty(value = "各类专利及软件著作权")
    private String researchSituation7;

    /**
     * 其他业绩
     */
    @ExcelProperty(value = "其他业绩")
    private String other1;

    /**
     * 班主任和辅导员任职经历
     */
    @ExcelProperty(value = "班主任和辅导员任职经历")
    private String other2;

    /**
     * 配偶信息
     */
    @ExcelProperty(value = "配偶信息")
    private String other3;


}
