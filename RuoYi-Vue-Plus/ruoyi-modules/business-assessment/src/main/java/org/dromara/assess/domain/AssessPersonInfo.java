package org.dromara.assess.domain;


import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.util.Date;

/**
 * 考核个人信息填写单 assess_person_info
 *
 * @author
 * @date 2025-03-03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("assess_person_info")
public class AssessPersonInfo extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 序号
     */
    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    /**
     * 考核id
     */
    private Long assessId;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 教工号
     */
    private String staffId;

    /**
     * 单位
     */
    private String organization;

    /**
     * 科室
     */
    private String department;

    /**
     * 姓名
     */
    private String name;

    /**
     * 性别
     */
    private Long Gender ;

    /**
     * 出生日期
     */
    private Date birth;

    /**
     * 受聘临床教师职务
     */
    private String teachingPosition ;

    /**
     * 医疗职称
     */
    private String medicalTitle ;

    /**
     * 党政职务
     */
    private String administrativePosition ;

    /**
     * 合同期限
     */
    private String contractTerm ;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
