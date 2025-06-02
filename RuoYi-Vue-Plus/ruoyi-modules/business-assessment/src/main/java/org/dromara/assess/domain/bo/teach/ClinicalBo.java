package org.dromara.assess.domain.bo.teach;

import jakarta.validation.Valid;
import lombok.Data;

import java.util.List;

@Data
public class ClinicalBo {
    @Valid
    private List<Clinical1Bo> clinical1;
    @Valid
    private List<Clinical2Bo> clinical2;
}
