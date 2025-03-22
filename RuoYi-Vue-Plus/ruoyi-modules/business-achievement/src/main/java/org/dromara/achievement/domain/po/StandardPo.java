package org.dromara.achievement.domain.po;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author Xing
 */
@Data
@TableName("ach_standard")
@Accessors(chain = true)
public class StandardPo {

    @TableId(value = "id")
    private Long id;

    /**
     * 类型
     */
    private String type;

    /**
     * 标准号
     */
    private String code;

    /**
     * 标准名
     */
    private String name;

    /**
     * 发布日期
     */
    private String publishDate;

    /**
     * 实施日期
     */
    private String implementationDate;

    /**
     * 起草单位
     */
    private String organization;

    /**
     * 起草人
     */
    private String draftsman;

    private String draftsmanJson;

    /**
     * 参考链接
     */
    private String url;

    /**
     * 认领状态
     */
    private Integer claimState;


    private Long file;
}
