package org.dromara.assess.domain.bo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import jakarta.validation.Valid;
import lombok.Data;
import org.dromara.assess.domain.bo.platformAndProgram.ResearchPlatformBo;
import org.dromara.assess.domain.bo.platformAndProgram.TalentProgramBo;

import java.io.Serial;
import java.util.List;

@Data
public class PlatformBo {
    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    private Long assessId;

    private Long userId;

    //平台、基地类
    @Valid
    private List<ResearchPlatformBo> platformBase;

    //在职教师入选人才计划
    @Valid
    private List<TalentProgramBo> talentEntry;
}
