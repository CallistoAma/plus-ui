package org.dromara.assess.domain.bo.teach;

import lombok.Data;

@Data
public class AccidentData1Bo {
    private Boolean hasAccident;
    private Integer levelOneAccident;
    private Integer levelTwoAccident;
    private Integer levelThreeAccident;
    private Integer submitCount;
}
