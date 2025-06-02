package org.dromara.achievement.domain;

import com.alibaba.excel.annotation.ExcelProperty;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;

import java.io.Serial;

/**
 * 其他教学工作对象 worktime3
 *
 * @author Lion Li
 * @date 2025-02-24
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("achievement_other")
public class   Other extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 序号
     */
    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    /**
     * 工作类型
     */
    private String jobType;

    /**
     * 具体内容
     */
    private String jobContent;

    /**
     * 起止时间
     */
    private Date jobTime;

    /**
     * 履职情况
     */
    private String jobContition;

    /**
     * 折算学时
     */
    private Long jobHour;

    /**
     * 附件
     */
    private String attachment;

    /**
     * 附件名
     */
    private String attachmentName;

    /**
     * 状态
     */
    private Long state;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
