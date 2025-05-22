package org.dromara.achievement.domain.dto;

/**
 * @Author : Randy Yan
 * @create 2025/4/26 15:17
 * @Description:
 */

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.achievement.domain.po.AuthorRolePo;

@Data
@AutoMapper(target = AuthorRolePo.class, reverseConvertGenerate = false)
public class AuthorRoleDto {

    private Long id;
    private Long achId;
    private String achType;
    private Long userId;
    private Long deptId;
    private String name;
    private String address;
    private Integer location;
    private Integer dataSource;
    private String identityJson;
    private String authorCategoryJson;
    private String extraInfo;
}

