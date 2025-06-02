package org.dromara.assess.domain.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.BaseEntity;

import java.io.Serial;

/**
 * 年度考核填写单 annualassess_detail
 *
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("annualassess_detail")
public class AnnualAssessDetail extends BaseEntity {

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
     * 考核状态
     */
    private Long assessStatus;

    /**
     * 教学工作量id
     */
    private Long teachingWorkloadId;

    /**
     * 教学成果补贴工作量id
     */
    private Long teachingSubsidyWorkloadId;

    /**
     * 科研工作量id
     */
    private Long researchWorkloadId;

    /**
     * 教学和科研相关平台建设及入选人才计划补贴工作量id
     */
    private Long platformAndTalentSubsidyWorkloadId;

    /**
     * 公共服务工作量id
     */
    private Long publicServiceWorkloadId;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
