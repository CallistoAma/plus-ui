package org.dromara.assess.domain.vo.teachingAch;

import jakarta.validation.Valid;
import lombok.Data;

import java.util.List;

@Data
public class ContestGuideVo {
    @Valid
    private List<AcademicContestVo> academicContest;
    @Valid
    private List<InnovationTrainingVo> innovationTraining;
    @Valid
    private List<CompetitionGuidanceVo> competitionGuidance;
    @Valid
    private GraduateAwardVo graduateAward;
}
