package org.dromara.assess.domain.vo.teach;

import jakarta.validation.Valid;
import lombok.Data;

import java.util.List;

@Data
public class ClassroomVo {
    @Valid
    private List<ClassroomVo1> part1;

    @Valid
    private AccidentData1Vo part2;
}
