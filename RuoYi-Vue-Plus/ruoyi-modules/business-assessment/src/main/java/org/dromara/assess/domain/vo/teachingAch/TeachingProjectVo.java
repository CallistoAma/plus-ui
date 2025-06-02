package org.dromara.assess.domain.vo.teachingAch;

import jakarta.validation.Valid;
import lombok.Data;

import java.util.List;

@Data
public class TeachingProjectVo {
    @Valid
    private List<TeachingProject1Vo> project;
    @Valid
    private List<EliteCourseVo> eliteCourse;
    @Valid
    private List<TeachingGrantVo> teachingGrant;
    @Valid
    private List<TeachingPaperVo> teachingPaper;
    @Valid
    private List<TeachingAchievementVo> teachingAchievement;
    @Valid
    private List<TeachingCompetitionVo> teachingCompetition;
}
