package org.dromara.assess.domain.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import jakarta.validation.Valid;
import lombok.Data;
import org.dromara.assess.domain.bo.publicService.AdministrativeDutyBo;
import org.dromara.assess.domain.bo.publicService.InternalServiceBo;
import org.dromara.assess.domain.bo.publicService.PublicServiceBo;
import org.dromara.assess.domain.bo.publicService.ServiceAbsenceBo;
import org.dromara.assess.domain.vo.publicService.AdministrativeDutyVo;
import org.dromara.assess.domain.vo.publicService.InternalServiceVo;
import org.dromara.assess.domain.vo.publicService.PublicServiceVo;
import org.dromara.assess.domain.vo.publicService.ServiceAbsenceVo;

import java.io.Serial;
import java.util.List;

@Data
public class ServiceVo {
    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    private Long assessId;

    private Long userId;

    //兼任行政管理服务
    @Valid
    private List<AdministrativeDutyVo> adminDuty;

    //参加学校、学部及学院相关公共服务工作
    @Valid
    private List<PublicServiceVo> schoolService;

    //参加系部中心内部公共服务工作
    @Valid
    private List<InternalServiceVo> deptService;

    //无故缺席、推脱学院指定公共服务情况（由归口部门填写）
    @Valid
    private List<ServiceAbsenceVo> serviceMiss;
}
