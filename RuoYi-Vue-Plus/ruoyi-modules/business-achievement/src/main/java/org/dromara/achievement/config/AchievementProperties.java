package org.dromara.achievement.config;


import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.Map;
/**
 * @Author : Randy Yan
 * @create 2025/4/25 13:45
 * @Description:
 */

@Data
@Configuration
@ConfigurationProperties(prefix = "achievement")
public class AchievementProperties {

    /**
     * flowCode 前缀 -> Po类名
     */
    private Map<String, String> flowPoMapping;
}

