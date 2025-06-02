package org.dromara.assess.domain.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import jakarta.validation.Valid;
import lombok.Data;
import org.dromara.assess.domain.bo.teachingAch.ContestGuideBo;
import org.dromara.assess.domain.bo.teachingAch.HonorsBo;
import org.dromara.assess.domain.bo.teachingAch.TeachingProjectBo;
import org.dromara.assess.domain.bo.teachingAch.TextbookWritingBo;
import org.dromara.assess.domain.vo.teachingAch.ContestGuideVo;
import org.dromara.assess.domain.vo.teachingAch.HonorsVo;
import org.dromara.assess.domain.vo.teachingAch.TeachingProjectVo;
import org.dromara.assess.domain.vo.teachingAch.TextbookWritingVo;

import java.io.Serial;
import java.util.List;

@Data
public class TeachingAchVo {
    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    private Long assessId;

    private Long userId;

    //教学项目和成果申报及奖励补贴工作量
    @Valid
    private TeachingProjectVo teachProject;

    //组织竞赛或指导大创、学业竞赛补贴工作量
    @Valid
    private ContestGuideVo contestGuide;

    //获得荣誉称号及评优类补贴工作量
    @Valid
    private List<HonorsVo> honorAward;

    //编著出版教材类补贴工作量
    @Valid
    private List<TextbookWritingVo> textbook;
}
