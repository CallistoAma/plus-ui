package org.dromara.assess.domain.vo.teach;

import jakarta.validation.Valid;
import lombok.Data;

import java.util.List;

@Data
public class ClinicalVo {
    @Valid
    private List<Clinical1Vo> clinical1;
    @Valid
    private List<Clinical2Vo> clinical2;
}
