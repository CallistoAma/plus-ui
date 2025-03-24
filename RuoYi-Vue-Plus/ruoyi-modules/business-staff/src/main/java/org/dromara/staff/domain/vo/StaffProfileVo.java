package org.dromara.staff.domain.vo;

import org.dromara.common.translation.annotation.Translation;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.common.translation.constant.TransConstant;
import org.dromara.staff.domain.StaffProfile;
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
 * 教工卡信息视图对象 staff_profile
 *
 * @author YangRong Lan
 * @date 2025-03-17
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = StaffProfile.class)
public class StaffProfileVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 教工号
     */
    @ExcelProperty(value = "教工号")
    private String staffNumber;

    /**
     * 用户id
     */
    @ExcelProperty(value = "用户id")
    private Long userId;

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
     * 科室
     */
    @ExcelProperty(value = "科室")
    private String department;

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
     * 照片
     */
    @ExcelProperty(value = "照片")
    private String picture;

    /**
     * 照片Url
     */
    @Translation(type = TransConstant.OSS_ID_TO_URL, mapper = "picture")
    private String pictureUrl;
    /**
     * 流程状态
     */
    @ExcelProperty(value = "流程状态")
    private String status;


}
