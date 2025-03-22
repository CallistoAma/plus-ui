package org.dromara.resume.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 学位枚举类
 * @author Xing
 */
@Getter
@AllArgsConstructor
public enum DegeeEnum {

    OTHER("0", "其他"),
    BACHELOR("1", "学士"),
    MASTER("2", "硕士"),
    DOCTOR("3", "博士");

    private final String value;
    private final String desc;

    private final static Map<String, String> MAP = new ConcurrentHashMap<>(DegeeEnum.values().length);

    static {
        for (DegeeEnum enums : DegeeEnum.values()) {
            MAP.put(enums.getValue(), enums.getDesc());
        }
    }

    public static String getDescByValue(String value) {
        return MAP.get(value);
    }
}
