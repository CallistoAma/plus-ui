package org.dromara.achievement.mapper;


import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.dromara.achievement.domain.dto.AchUserDto;
import org.dromara.achievement.domain.po.AchUserPo;
import org.dromara.achievement.domain.vo.*;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.bo.SysUserBo;

import java.util.List;
import java.util.Map;


@Mapper
public interface AchUserMapper extends BaseMapperPlus<AchUserPo,AchUserVo> {
    @Select("SELECT origin_data_id FROM ach_user WHERE FIND_IN_SET(#{userId}, user_ids) > 0 AND ach_type = #{achType}")
    List<Long> getAchIdsByUserId(@Param("userId") Long userId, @Param("achType") Integer achType);

    @Select("SELECT origin_data_id FROM ach_user WHERE FIND_IN_SET(#{deptId}, dept_ids) > 0 AND ach_type = #{achType}")
    List<Long> getAchIdsByDeptId(@Param("deptId") Long deptId, @Param("achType") Integer achType);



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

    /**
     * 个人的标准数据
     * @param page
     * @param userId
     * @return
     */
    IPage<StandardVo> queryStandardListByUserId(IPage<StandardVo> page, @Param("userId") long userId);

    /**
     * 个人的指南数据
     * @param page
     * @param userId
     * @return
     */
    IPage<GuidelineVo> queryGuidelineListByUserId(IPage<GuidelineVo> page, @Param("userId") long userId);

    /**
     * 个人的论文数据
     * @param page
     * @param userId
     * @return
     */
    IPage<PaperHandleDataVo> queryPaperListByUserId(IPage<PaperOriginDataVo> page, @Param("userId") long userId);

    /**
     * 个人的获奖数据
     * @param page
     * @param userId
     * @return
     */
    IPage<AwardVo> queryAwardListByUserId(IPage<AwardVo> page, @Param("userId") long userId);

    /**
     * 个人的专利数据
     * @param page
     * @param userId
     * @return
     */
    IPage<PatentVo> queryPatentListByUserId(IPage<PatentVo> page, @Param("userId") long userId);

    /**
     * 个人的专著数据
     * @param page
     * @param userId
     * @return
     */
    IPage<BookInfoVo> queryBookListByUserId(IPage<BookInfoVo> page, @Param("userId") long userId);

    /**
     * 获取个人的成果统计数
     * @param tableName
     * @param userId
     * @return
     */
    Integer getAchCountMapByUserId(@Param("tableName") String tableName, @Param("userId") long userId);

    /**
     * 获取所有成果表名
     * @return
     */
    List<Map<String, String>> getSysAchTypeDict();
}
