package org.dromara.assess.domain.bo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import jakarta.validation.Valid;
import lombok.Data;
import org.dromara.assess.domain.bo.research.ResearchOutputBo;
import org.dromara.assess.domain.bo.research.ResearchProjectBo;

import java.io.Serial;
import java.util.List;

@Data
public class ResearchBo {
    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    private Long assessId;

    private Long userId;

    //新增科研项目及在研研究经费补贴工作量
    @Valid
    private List<ResearchProjectBo> researchFund;

    //科研成果补贴工作量
    @Valid
    private ResearchOutputBo researchOutput;
}
