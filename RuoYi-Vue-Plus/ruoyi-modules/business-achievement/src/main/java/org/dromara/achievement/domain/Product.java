package org.dromara.achievement.domain;

import com.alibaba.excel.annotation.ExcelProperty;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;

import java.io.Serial;

/**
 * 教学成果对象 worktime4
 *
 * @author Lion Li
 * @date 2025-02-24
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("achievement_product")
public class Product extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 序号
     */
    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    /**
     * 成果内容
     */
    private String productContent;

    /**
     * 成果类型
     */
    private String productType;

    /**
     * 具体描述
     */
    private String productDecription;

    /**
     * 获得时间
     */
    private Date productTime;

    /**
     * 认定等级
     */
    private String productLevel;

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
