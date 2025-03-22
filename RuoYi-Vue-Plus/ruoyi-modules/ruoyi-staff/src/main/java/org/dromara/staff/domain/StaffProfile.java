package org.dromara.staff.domain;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.translation.annotation.Translation;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.common.translation.constant.TransConstant;

import java.io.Serial;

/**
 * 教工卡信息对象 staff_profile
 *
 * @author YangRong Lan
 * @date 2025-03-17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("staff_profile")
public class StaffProfile extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 教工号
     */
    private String staffNumber;

    /**
     * 用户id
     */
    @TableId(value = "user_id")
    private Long userId;

    /**
     * 申请人名称
     */
    private String name;

    /**
     * 性别
     */
    private String sex;

    /**
     * 国籍/地区
     */
    private String region;

    /**
     * 出生日期
     */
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
    private String phone;

    /**
     * 电子邮箱
     */
    private String email;

    /**
     * 科室
     */
    private String department;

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
     * 照片
     */
    private String picture;

    /**
     * 流程状态
     */
    private String status;


}
