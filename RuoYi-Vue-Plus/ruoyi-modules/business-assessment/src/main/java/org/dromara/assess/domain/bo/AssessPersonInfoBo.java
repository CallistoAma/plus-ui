package org.dromara.assess.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.assess.domain.AssessPersonInfo;
import org.dromara.assess.domain.AssessTable;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.BaseEntity;

import java.util.Date;

/**
 * 考核个人信息表业务对象 assess_person_info
 *
 * @author
 * @date 2025-03-03
 */
@Data
@AutoMapper(target = AssessPersonInfo.class, reverseConvertGenerate = false)
public class AssessPersonInfoBo  {

    /**
     * 序号
     */
    @NotNull(message = "序号不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 考核id
     */
    @NotNull(message = "考核id不能为空", groups = { EditGroup.class })
    private Long assessId;

    /**
     * 用户id
     */
    @NotNull(message = "用户id不能为空", groups = { EditGroup.class })
    private Long userId;

    /**
     * 教工号
     */
    @NotNull(message = "教工号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String staffId;

    /**
     * 单位
     */
    @NotNull(message = "单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String organization;

    /**
     * 科室
     */
    @NotNull(message = "科室不能为空", groups = { AddGroup.class, EditGroup.class })
    private String department;

    /**
     * 姓名
     */
    @NotNull(message = "姓名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String name;

    /**
     * 性别
     */
    @NotNull(message = "性别不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long Gender ;

    /**
     * 出生日期
     */
    @NotNull(message = "序号不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date birth;

    /**
     * 受聘临床教师职务
     */
    @NotNull(message = "受聘临床教师职务不能为空", groups = { AddGroup.class, EditGroup.class })
    private String teachingPosition ;

    /**
     * 医疗职称
     */
    @NotNull(message = "医疗职称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String medicalTitle ;

    /**
     * 党政职务
     */
    @NotNull(message = "党政职务不能为空", groups = { AddGroup.class, EditGroup.class })
    private String administrativePosition ;

    /**
     * 合同期限
     */
    @NotNull(message = "合同期限不能为空", groups = { AddGroup.class, EditGroup.class })
    private String contractTerm ;

    /**
     * 本聘期内是否受过各级各类处分
     */
    @NotNull(message = "本聘期内是否受过各级各类处分不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ifDisciplinaryAction ;

    /**
     * 出境或外派挂职等（六个月）
     */
    @NotNull(message = "出境或外派挂职等（六个月）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String overseasOrExternalSecondment ;
}
