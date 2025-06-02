package org.dromara.assess.domain.bo.teachingAch;

import jakarta.validation.Valid;
import lombok.Data;

import java.util.List;

@Data
public class GraduateAwardBo {
    @Valid
    private List<GraduateAward1Bo> part1;
    @Valid
    private AccidentData2Bo part2;
}
