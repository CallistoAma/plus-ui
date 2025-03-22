package org.dromara.resume.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum YesOrNoEnum {

    NO(0),

    YES(1);

    private final Integer value;

}
