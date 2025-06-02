package org.dromara.assess.domain.bo.research;

import io.swagger.v3.oas.models.security.SecurityScheme;
import jakarta.validation.Valid;
import lombok.Data;

import java.util.List;

@Data
public class ResearchOutputBo {
    @Valid
    private List<ResearchPaperBo> researchPaper;
    @Valid
    private List<IntellectualPropertyBo> intellectualProperty;
    @Valid
    private List<AchievementTransferBo> achievementTransfer;
    @Valid
    private List<PublicationBo> publication;
    @Valid
    private List<ResearchAwardBo> researchAward;
    @Valid
    private List<AcademicActivityBo> academicActivity;

}
