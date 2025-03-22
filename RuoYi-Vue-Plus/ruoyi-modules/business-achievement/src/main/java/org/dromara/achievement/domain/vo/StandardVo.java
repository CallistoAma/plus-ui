package org.dromara.achievement.domain.vo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.achievement.domain.po.StandardPo;

/**
 * @author Xing
 */
@Data
@AutoMapper(target = StandardPo.class)
public class StandardVo {

    private Long id;

    /**
     * 序号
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


    private Integer claimState;


    private Long file;

}
