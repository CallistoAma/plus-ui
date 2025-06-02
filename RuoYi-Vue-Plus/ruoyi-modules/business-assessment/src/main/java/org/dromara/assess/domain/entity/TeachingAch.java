package org.dromara.assess.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;
@Data
@TableName("annualassess_teaching_subsidy_workload")
public class TeachingAch {
    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    private Long assessId;

    private Long userId;

    //教学项目和成果申报及奖励补贴工作量
    private String teachProject;

    //组织竞赛或指导大创、学业竞赛补贴工作量
    private String contestGuide;

    //获得荣誉称号及评优类补贴工作量
    private String honorAward;

    //编著出版教材类补贴工作量
    private String textbook;
}
