package org.dromara.assess.domain.vo.research;

import jakarta.validation.Valid;
import lombok.Data;

import java.util.List;

@Data
public class ResearchOutputVo {
    @Valid
    private List<ResearchPaperVo> researchPaper;
    @Valid
    private List<IntellectualPropertyVo> intellectualProperty;
    @Valid
    private List<AchievementTransferVo> achievementTransfer;
    @Valid
    private List<PublicationVo> publication;
    @Valid
    private List<ResearchAwardVo> researchAward;
    @Valid
    private List<AcademicActivityVo> academicActivity;

}
