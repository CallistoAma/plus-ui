package org.dromara.achievement.domain.dto;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.dromara.achievement.domain.po.ResearchPlatformPo;

/**
 * 科研平台 DTO 类
 */
@Data
@AutoMapper(target = ResearchPlatformPo.class, reverseConvertGenerate = false)
public class ResearchPlatformDto implements IClaimableDto{

    private Long id; // 主键

    @NotBlank(message = "机构名称不能为空")
    private String name; // 机构名称

    @NotBlank(message = "依托单位不能为空")
    private String affiliatedUnit; // 依托单位

    @NotBlank(message = "所在院系所不能为空")
    private String department; // 所在院系所

    @NotBlank(message = "批准部门不能为空")
    private String approvalDepartment; // 批准部门

    @NotBlank(message = "负责人不能为空")
    private String leader; // 负责人

    @NotNull(message = "批准时间不能为空")
    private String approvalDate; // 批准时间

    private String assessment; // 考核情况

    private Integer claimState;

    private String remarks; // 备注

    @Override
    public String getAchTitle() {
        return name;
    }

    @Override
    public String getAllAuthors() {
        return leader;
    }
}
