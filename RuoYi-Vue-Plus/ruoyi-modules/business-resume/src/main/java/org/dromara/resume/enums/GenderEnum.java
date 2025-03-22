package org.dromara.resume.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 性别枚举类
 * @author Xing
 */
@AllArgsConstructor
@Getter
public enum GenderEnum {

    /**
     * 女性
     */
    FEMALE(1, "女"),

    /**
     * 男性
     */
    MALE(0, "男");

    private final Integer value;
    private final String desc;

    private final static Map<Integer, String> MAP = new ConcurrentHashMap<>(GenderEnum.values().length);

    static {
        for (GenderEnum enums : GenderEnum.values()) {
            MAP.put(enums.getValue(), enums.getDesc());
        }
    }

    public static String getDescByValue(Integer value) {
        return MAP.get(value);
    }
}
