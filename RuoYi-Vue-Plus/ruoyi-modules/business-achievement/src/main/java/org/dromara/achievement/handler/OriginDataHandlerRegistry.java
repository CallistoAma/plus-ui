package org.dromara.achievement.handler;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author : Randy Yan
 * @create 2025/4/21 14:50
 * @Description:
 */
@Component
public class OriginDataHandlerRegistry {

    private final Map<Class<?>, OriginDataHandler<?>> handlerMap = new HashMap<>();

    public OriginDataHandlerRegistry(List<OriginDataHandler<?>> handlers) {
        for (OriginDataHandler<?> handler : handlers) {
            handlerMap.put(handler.supportType(), handler);
        }
    }

    @SuppressWarnings("unchecked")
    public <T> OriginDataHandler<T> getHandler(Class<T> clazz) {
        OriginDataHandler<?> handler = handlerMap.get(clazz);
        if (handler == null) {
            throw new IllegalArgumentException("No handler found for type: " + clazz.getName());
        }
        return (OriginDataHandler<T>) handler;
    }
}

