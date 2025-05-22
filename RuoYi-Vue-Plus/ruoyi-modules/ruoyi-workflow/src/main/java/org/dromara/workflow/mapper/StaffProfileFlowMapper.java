package org.dromara.workflow.mapper;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.workflow.domain.StaffProfileFlow;
import org.dromara.workflow.domain.vo.StaffProfileFlowVo;

/**
 * 请假Mapper接口
 *
 * @author may
 * @date 2023-07-21
 */
public interface StaffProfileFlowMapper extends BaseMapperPlus<StaffProfileFlow, StaffProfileFlowVo> {
    @Select("select * from staff_profile_flow where user_id=#{userId} and status='0' ")
    StaffProfileFlowVo selectVoByUserId(@Param("userId") Long userId);

    @Select("SELECT MAX(staff_number) FROM staff_profile WHERE staff_number LIKE #{prefix}")
    String selectMaxStaffNumberLike(@Param("prefix") String prefix);

    @Select("select id from flow_task where instance_id in (SELECT id from flow_instance where business_id = #{businessId}) order by create_time desc limit 1")
    String getTaskIdByBusinessId(@Param("businessId") String businessId);

}
