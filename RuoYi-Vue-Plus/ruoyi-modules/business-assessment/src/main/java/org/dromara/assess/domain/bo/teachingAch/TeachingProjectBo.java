package org.dromara.assess.domain.bo.teachingAch;

import jakarta.validation.Valid;
import lombok.Data;

import java.util.List;

@Data
public class TeachingProjectBo {
    @Valid
    private List<TeachingProject1Bo> project;
    @Valid
    private List<EliteCourseBo> eliteCourse;
    @Valid
    private List<TeachingGrantBo> teachingGrant;
    @Valid
    private List<TeachingPaperBo> teachingPaper;
    @Valid
    private List<TeachingAchievementBo> teachingAchievement;
    @Valid
    private List<TeachingCompetitionBo> teachingCompetition;
}
