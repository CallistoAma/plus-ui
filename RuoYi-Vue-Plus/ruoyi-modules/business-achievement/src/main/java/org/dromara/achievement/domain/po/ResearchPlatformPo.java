package org.dromara.achievement.domain.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Author : Randy Yan
 * @create 2024/11/16 15:28
 * @Description:
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("ach_research_platform")
public class ResearchPlatformPo {
    @TableId
    private Long id; // 主键

    private String name; // 机构名称

    private String affiliatedUnit; // 依托单位

    private String department; // 所在院系所

    private String approvalDepartment; // 批准部门

    private String leader; // 负责人

    private String approvalDate; // 批准时间

    private String assessment; // 考核情况

    private Integer claimState;

    private String remarks; // 备注
}
