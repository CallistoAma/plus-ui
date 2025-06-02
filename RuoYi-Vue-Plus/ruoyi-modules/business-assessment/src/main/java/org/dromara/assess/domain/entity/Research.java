package org.dromara.assess.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;

@Data
@TableName("annualassess_research_workload")
public class Research {
    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    private Long assessId;

    private Long userId;

    //新增科研项目及在研研究经费补贴工作量
    private String researchFund;

    //科研成果补贴工作量
    private String researchOutput;
}
