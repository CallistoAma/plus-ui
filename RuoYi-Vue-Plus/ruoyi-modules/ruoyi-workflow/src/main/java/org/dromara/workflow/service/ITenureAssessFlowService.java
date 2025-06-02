package org.dromara.workflow.service;

import org.dromara.workflow.domain.bo.TenureAssessFlowBo;
import org.dromara.workflow.domain.vo.TenureAssessFlowVo;

import java.util.List;

public interface ITenureAssessFlowService {


    TenureAssessFlowVo queryById(Long id);
    TenureAssessFlowVo queryByDetailId(Long detailId);

    TenureAssessFlowVo insertByBo(TenureAssessFlowBo bo);


    TenureAssessFlowVo updateByBo(TenureAssessFlowBo bo);


    Boolean deleteWithValidByIds(List<Long> ids);

    String getTaskIdByBusinessId(String businessId);

}
