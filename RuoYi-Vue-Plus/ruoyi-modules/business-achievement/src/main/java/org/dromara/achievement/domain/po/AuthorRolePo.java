package org.dromara.achievement.domain.po;

/**
 * @Author : Randy Yan
 * @create 2025/4/26 15:15
 * @Description:
 */

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import java.sql.Timestamp;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("ach_author_role")
public class AuthorRolePo {

    @TableId(value = "id")
    private Long id;

    private Long achId;            // 成果ID
    private String achType;        // 成果类型（如 paper、patent 等）
    private Long userId;           // 系统用户ID
    private Long deptId;           // 部门ID
    private String name;           // 姓名
    private String address;        // 地址
    private Integer location;      // 是否系统内用户（0-否，1-是）
    private Integer dataSource;    // 数据来源（0-系统匹配，1-用户新增）
    private String identityJson;   // 身份信息（JSON数组）
    private String authorCategoryJson; // 作者类别信息（JSON数组）
    private String extraInfo;      // 扩展信息

    private Timestamp createTime;  // 创建时间
    private Timestamp updateTime;  // 更新时间
}

