package org.dromara.assess.domain.bo.teachingAch;

import jakarta.validation.Valid;
import lombok.Data;

import java.util.List;

@Data
public class ContestGuideBo {
    @Valid
    private List<AcademicContestBo> academicContest;
    @Valid
    private List<InnovationTrainingBo> innovationTraining;
    @Valid
    private List<CompetitionGuidanceBo> competitionGuidance;
    @Valid
    private GraduateAwardBo graduateAward;
}
