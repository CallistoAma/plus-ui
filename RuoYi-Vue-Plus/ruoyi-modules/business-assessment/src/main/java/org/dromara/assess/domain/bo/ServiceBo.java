package org.dromara.assess.domain.bo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import jakarta.validation.Valid;
import lombok.Data;
import org.dromara.assess.domain.bo.publicService.AdministrativeDutyBo;
import org.dromara.assess.domain.bo.publicService.InternalServiceBo;
import org.dromara.assess.domain.bo.publicService.PublicServiceBo;
import org.dromara.assess.domain.bo.publicService.ServiceAbsenceBo;

import java.io.Serial;
import java.util.List;

@Data
public class ServiceBo {
    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    private Long assessId;

    private Long userId;

    //兼任行政管理服务
    @Valid
    private List<AdministrativeDutyBo> adminDuty;

    //参加学校、学部及学院相关公共服务工作
    @Valid
    private List<PublicServiceBo> schoolService;

    //参加系部中心内部公共服务工作
    @Valid
    private List<InternalServiceBo> deptService;

    //无故缺席、推脱学院指定公共服务情况（由归口部门填写）
    @Valid
    private List<ServiceAbsenceBo> serviceMiss;
}
