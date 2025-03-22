package org.dromara.achievement.domain.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.dromara.common.mybatis.core.domain.BaseEntity;

import java.io.Serial;


@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ach_claim")
@Accessors(chain = true)
public class AchClaimPo extends BaseEntity {
    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(value = "claim_id",type = IdType.AUTO)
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
