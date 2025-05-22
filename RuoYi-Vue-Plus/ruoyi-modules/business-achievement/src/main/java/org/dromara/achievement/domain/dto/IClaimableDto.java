package org.dromara.achievement.domain.dto;

/**
 * @Author : Randy Yan
 * @create 2025/4/24 18:31
 * @Description:
 */
public interface IClaimableDto {
    /**
     * 成果标题，比如：书名、项目名、论文题目
     */
    String getAchTitle();

    /**
     * 所有作者
     */
    String getAllAuthors();
}

