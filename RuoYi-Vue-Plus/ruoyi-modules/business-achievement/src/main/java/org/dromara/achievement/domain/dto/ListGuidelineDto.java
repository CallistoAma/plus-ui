package org.dromara.achievement.domain.dto;

import lombok.Data;

/**
 * @author Xing
 */
@Data
public class ListGuidelineDto {

    /**
     * 指南论文名称
     */
    private String name;

    /**
     * 期刊
     */
    private String periodical;

    /**
     * 发表年份
     */
    private String year;

    /**
     * 署名作者
     */
    private String namedAuthor;

    /**
     * 作者
     */
    private String author;

    /**
     * 机构
     */
    private String organization;

    private String type;


    private Integer claimState;
}
