package org.dromara.output.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 业务模块枚举类
 * @author Xing
 */
@Getter
@AllArgsConstructor
public enum BusinessModuleEnum {

    /**
     * 横向项目
     */
    H_PROJECT(0),

    /**
     * 纵向项目
     */
    V_PROJECT(1);

    private final int value;

}
