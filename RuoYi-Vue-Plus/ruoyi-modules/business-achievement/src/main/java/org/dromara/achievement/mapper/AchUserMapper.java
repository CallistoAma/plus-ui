package org.dromara.achievement.mapper;


import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.dromara.achievement.domain.dto.AchUserDto;
import org.dromara.achievement.domain.po.AchUserPo;
import org.dromara.achievement.domain.vo.AchUserVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.bo.SysUserBo;

import java.util.List;


@Mapper
public interface AchUserMapper extends BaseMapperPlus<AchUserPo,AchUserVo> {
    @Select("SELECT origin_data_id FROM ach_user WHERE FIND_IN_SET(#{userId}, user_ids) > 0 AND ach_type = #{achType}")
    List<Long> getPaperIdsByUserId(@Param("userId") Long userId, @Param("achType") Integer achType);

    @Select("SELECT origin_data_id FROM ach_user WHERE FIND_IN_SET(#{deptId}, dept_ids) > 0 AND ach_type = #{achType}")
    List<Long> getPaperIdsByDeptId(@Param("deptId") Long deptId, @Param("achType") Integer achType);



    /**
     * 自定义多表查询方法
     */
    IPage<AchUserVo> selectAchUserVoPage(IPage<AchUserVo> page, @Param("dto") AchUserDto dto);

    /**
     * 根据成果查询数据分配信息
     */
    AchUserVo getAchUserByDataIdAndAchType(@Param("originDataId") Long originDataId,@Param("achType") Integer achType);

    /**
     * 根据用户真实名称查询匹配的关联信息
     */
    List<AchUserVo> selectAchUserVoByUser(List<SysUserBo> users);
}
