package org.dromara.assess.domain.bo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import jakarta.validation.Valid;
import lombok.Data;
import org.dromara.assess.domain.bo.teachingAch.*;

import java.io.Serial;
import java.util.List;

@Data
public class TeachingAchBo {
    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    private Long assessId;

    private Long userId;

    //教学项目和成果申报及奖励补贴工作量
    @Valid
    private TeachingProjectBo teachProject;

    //组织竞赛或指导大创、学业竞赛补贴工作量
    @Valid
    private ContestGuideBo contestGuide;

    //获得荣誉称号及评优类补贴工作量
    @Valid
    private List<HonorsBo> honorAward;

    //编著出版教材类补贴工作量
    @Valid
    private List<TextbookWritingBo> textbook;
}
