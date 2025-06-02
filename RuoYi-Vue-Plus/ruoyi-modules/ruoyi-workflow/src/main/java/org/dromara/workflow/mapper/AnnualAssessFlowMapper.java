package org.dromara.workflow.mapper;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.workflow.domain.AnnualAssessFlow;
import org.dromara.workflow.domain.vo.AnnualAssessFlowVo;


public interface AnnualAssessFlowMapper extends BaseMapperPlus<AnnualAssessFlow, AnnualAssessFlowVo> {
    @Select("select * from annual_assess_flow where detail_id=#{detailId}")
    AnnualAssessFlowVo selectVoByDetailId(@Param("detailId") Long detailId);

    @Select("""
        SELECT t.id
        FROM flow_task t
        JOIN flow_instance i ON t.instance_id = i.id AND i.business_id = #{businessId}
        ORDER BY t.create_time DESC
        LIMIT 1
        """)
    String getTaskIdByBusinessId(@Param("businessId") String businessId);
}
