package org.dromara.assess.domain.bo.teach;

import jakarta.validation.Valid;
import lombok.Data;

import java.util.List;

@Data
public class ClassroomBo {
    @Valid
    private List<ClassroomBo1> part1;

    @Valid
    private AccidentData1Bo part2;
}
