package org.dromara.assess.domain.vo.teachingAch;

import jakarta.validation.Valid;
import lombok.Data;

import java.util.List;

@Data
public class GraduateAwardVo {
    @Valid
    private List<GraduateAward1Vo> part1;
    @Valid
    private AccidentData2Vo part2;
}
