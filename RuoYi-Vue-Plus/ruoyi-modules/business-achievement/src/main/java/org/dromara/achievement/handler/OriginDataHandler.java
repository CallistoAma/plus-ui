package org.dromara.achievement.handler;

/**
 * @Author : Randy Yan
 * @create 2025/4/20 14:33
 * @Description:
 */
public interface OriginDataHandler<T> {
    Class<T> supportType();

    T getById(Long id);

    void updateClaimState(T data, String status);

    String extractTitle(T data);

    Integer getAchTypeCode();
}

