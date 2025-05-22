package org.dromara.achievement.domain.vo;

import lombok.Data;

/**
 * @author Xing
 */
@Data
public class GuidelineVo {

    private Long id;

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
     * 一级学会
     */
    private String  primarySociety;

    /**
     * 二级学会
     */
    private String secondarySociety;

    /**
     * 学组
     */
    private String researchGroup;

    /**
     * 作者
     */
    private String author;

    /**
     * 作者类型
     */
    private String authorJson;

    /**
     * 机构
     */
    private String organization;

    /**
     * 网址
     */
    private String url;

    /**
     * 被替代指南名称
     */
    private String replacedName;

    /**
     * 被替代年份
     */
    private String replacedYear;

    private String type;


    private Integer claimState;


    private Long file;
}
