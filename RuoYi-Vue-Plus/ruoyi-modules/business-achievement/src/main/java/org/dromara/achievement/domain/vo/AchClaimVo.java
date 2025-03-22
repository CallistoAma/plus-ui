package org.dromara.achievement.domain.vo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.achievement.domain.po.AchClaimPo;

/**
 * 收录论文详情表
 */
@Data
@AutoMapper(target = AchClaimPo.class)
public class AchClaimVo {
    private Long claimId;  // 认领唯一标识

    private Long originDataId;  // 原始数据ID

    private Long handleDataId;  // 处理数据ID，可以为空

    private Long userId;  // 认领用户的ID（个人认领或单位认领的操作人）

    private Long unitId;  // 认领单位的ID，可以为空

    private String achTitle;  // 成果标题

    private Integer achType; //成果类型

    private Integer claimType;  // 认领类型：个人1 或 单位2

    private String status;  // 认领状态，

    private String submittedAt;  // 认领提交时间

    private String approvedAt;  // 审批完成时间

    private String remark;  // 备注信息

}
