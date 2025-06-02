package org.dromara.workflow.service;

import org.dromara.workflow.domain.bo.AnnualAssessFlowBo;
import org.dromara.workflow.domain.bo.TenureAssessFlowBo;
import org.dromara.workflow.domain.vo.AnnualAssessFlowVo;
import org.dromara.workflow.domain.vo.TenureAssessFlowVo;

import java.util.List;

public interface IAnnualAssessFlowService {
    AnnualAssessFlowVo queryById(Long id);
    AnnualAssessFlowVo queryByDetailId(Long detailId);

    AnnualAssessFlowVo insertByBo(AnnualAssessFlowBo bo);

    AnnualAssessFlowVo updateByBo(AnnualAssessFlowBo bo);

    Boolean deleteWithValidByIds(List<Long> ids);

    String getTaskIdByBusinessId(String businessId);
}
