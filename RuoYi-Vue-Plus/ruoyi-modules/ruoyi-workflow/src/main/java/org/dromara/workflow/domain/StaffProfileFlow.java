package org.dromara.workflow.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.BaseEntity;

import java.io.Serial;
import java.util.Date;

/**
 * 请假对象 test_staffProfileFlow
 *
 * @author may
 * @date 2023-07-21
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("staff_profile_flow")
public class StaffProfileFlow extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;


    private String staffNumber;

    /**
     * 用户id
     */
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
     * 流程状态,0表示未完成,1表示已完成
     */
    private String status;

}
