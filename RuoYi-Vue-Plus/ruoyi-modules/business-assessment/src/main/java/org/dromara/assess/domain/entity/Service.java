package org.dromara.assess.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;
@Data
@TableName("annualassess_public_service_workload")
public class Service {
    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    private Long assessId;

    private Long userId;

    //兼任行政管理服务
    private String adminDuty;

    //参加学校、学部及学院相关公共服务工作
    private String schoolService;

    //参加系部中心内部公共服务工作
    private String deptService;

    //无故缺席、推脱学院指定公共服务情况（由归口部门填写）
    private String serviceMiss;
}
