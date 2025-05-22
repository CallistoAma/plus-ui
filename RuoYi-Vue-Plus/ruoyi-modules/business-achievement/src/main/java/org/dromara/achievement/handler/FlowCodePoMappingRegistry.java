package org.dromara.achievement.handler;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.dromara.achievement.config.AchievementProperties;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @Author : Randy Yan
 * @create 2025/4/24 20:13
 * @Description:
 */
@Component
@RequiredArgsConstructor
public class FlowCodePoMappingRegistry {

    private final AchievementProperties properties;

    private final Map<String, Class<?>> mappingCache = new ConcurrentHashMap<>();

    @PostConstruct
    public void init() {
        mappingCache.clear();
        Map<String, String> configMap = properties.getFlowPoMapping();
        if (configMap == null || configMap.isEmpty()) return;
        configMap.forEach((prefix, className) -> {
            try {
                Class<?> clazz = Class.forName(className);
                mappingCache.put(prefix.toLowerCase(), clazz);
            } catch (ClassNotFoundException e) {
                throw new RuntimeException("加载yml中配置的类失败: " + className, e);
            }
        });
    }

    public Optional<? extends Class<?>> getPoClassByFlowCode(String flowCode) {
        return mappingCache.entrySet()
            .stream()
            .filter(entry -> flowCode.startsWith(entry.getKey()))
            .map(Map.Entry::getValue) // 取出 Class<?>
            .findFirst();
    }




}

