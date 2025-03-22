package org.dromara.achievement.domain.dto;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import jakarta.validation.constraints.NotNull;
import org.dromara.achievement.domain.po.AchUserPo;

import java.util.List;

/**
 * 成就用户分配请求 DTO
 */
@Data
@AutoMapper(target = AchUserPo.class)
public class AchUserDto {

    @NotNull(message = "ID不能为空")
    private Long id;

    private Long userId;

    private Long deptId;

    @NotNull(message = "用户ID不能为空")
    private List<Long> userIds;

    @NotNull(message = "原始数据ID不能为空")
    private Long originDataId;

    @NotNull(message = "成果标题不能为空")
    private String achTitle;

    @NotNull(message = "部门ID不能为空")
    private List<Long> deptIds;

    @NotNull(message = "成果类型不能为空")
    private Integer achType;

    @NotNull(message = "数据来源不能为空")
    private Integer dataSource;

    private String allAuthors;
}
