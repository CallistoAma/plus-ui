package org.dromara.assess.domain.vo.teach;

import lombok.Data;

@Data
public class AccidentData1Vo {
    private Boolean hasAccident;
    private Integer levelOneAccident;
    private Integer levelTwoAccident;
    private Integer levelThreeAccident;
    private Integer submitCount;
}
