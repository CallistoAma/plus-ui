package org.dromara.achievement.domain.po;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * @author Xing
 */
@Data
@TableName("ach_guideline")
public class GuidelinePo {

    @TableId(value = "id")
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

    /**
     * 类型（指南或共识）
     */
    private String type;

    private Integer claimState;


    private Long file;
}
