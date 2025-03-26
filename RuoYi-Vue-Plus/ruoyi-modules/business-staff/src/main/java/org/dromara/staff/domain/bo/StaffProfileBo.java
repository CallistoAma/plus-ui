package org.dromara.staff.domain.bo;

import org.dromara.staff.domain.StaffProfile;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import org.dromara.common.translation.annotation.Translation;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.common.translation.constant.TransConstant;

/**
 * 教工卡信息业务对象 staff_profile
 *
 * @author YangRong Lan
 * @date 2025-03-17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = StaffProfile.class, reverseConvertGenerate = false)
public class StaffProfileBo extends BaseEntity {

    /**
     * 教工号
     */

    private String staffNumber;

    /**
     * 用户id
     */
    @NotNull(message = "用户id不能为空", groups = { EditGroup.class })
    private Long userId;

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
