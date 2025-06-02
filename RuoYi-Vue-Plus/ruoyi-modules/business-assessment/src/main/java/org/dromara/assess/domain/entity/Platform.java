package org.dromara.assess.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;
@Data
@TableName("annualassess_platform_and_talent_subsidy_workload")
public class Platform {
    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    private Long assessId;

    private Long userId;

    //平台、基地类
    private String platformBase;

    //在职教师入选人才计划
    private String talentEntry;
}
