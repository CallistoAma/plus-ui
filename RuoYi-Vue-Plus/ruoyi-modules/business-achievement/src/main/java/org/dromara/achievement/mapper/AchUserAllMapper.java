package org.dromara.achievement.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.dromara.achievement.domain.dto.AchUserQueryDto;
import org.dromara.achievement.domain.vo.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface AchUserAllMapper {
    /*个人的标准数据*/
    @Select(value ="SELECT a.* from ach_standard a, ach_user b LEFT JOIN sys_user sUser on FIND_IN_SET(sUser.user_id, b.user_ids) > 0 WHERE a.id = b.origin_data_id AND a.claim_state='2' AND sUser.user_id=#{userId}")
    public IPage<StandardVo> queryStandardListByUserId(IPage<StandardVo> page,  @Param("userId") long userId);
    /*个人的指南数据*/
    @Select(value ="SELECT a.* from ach_guideline a, ach_user b LEFT JOIN sys_user sUser on FIND_IN_SET(sUser.user_id, b.user_ids) > 0 WHERE a.id = b.origin_data_id AND a.claim_state='2' AND sUser.user_id=#{userId}")
    IPage<GuidelineVo> queryGuidelineListByUserId(IPage<GuidelineVo> page,  @Param("userId") long userId);
    /*个人的论文数据*/
    @Select(value ="SELECT a.* from ach_paper_origin a, ach_user b LEFT JOIN sys_user sUser on FIND_IN_SET(sUser.user_id, b.user_ids) > 0 WHERE a.id = b.origin_data_id AND a.claim_state='2' AND sUser.user_id=#{userId}")
    IPage<PaperOriginDataVo> queryPaperListByUserId(IPage<PaperOriginDataVo> page,  @Param("userId") long userId);
    /*个人的获奖数据*/
    @Select(value ="SELECT a.* from ach_award a, ach_user b LEFT JOIN sys_user sUser on FIND_IN_SET(sUser.user_id, b.user_ids) > 0 WHERE a.id = b.origin_data_id AND a.claim_state='2' AND sUser.user_id=#{userId}")
    IPage<AwardVo> queryAwardListByUserId(IPage<AwardVo> page,  @Param("userId") long userId);
    /*个人的专利数据*/
    @Select(value ="SELECT a.* from ach_patent a, ach_user b LEFT JOIN sys_user sUser on FIND_IN_SET(sUser.user_id, b.user_ids) > 0 WHERE a.id = b.origin_data_id AND a.claim_state='2' AND sUser.user_id=#{userId}")
    IPage<PatentVo> queryPatentListByUserId(IPage<PatentVo> page,  @Param("userId") long userId);

    /*个人的专著数据*/
    @Select(value ="SELECT a.* from ach_book_info a, ach_user b LEFT JOIN sys_user sUser on FIND_IN_SET(sUser.user_id, b.user_ids) > 0 WHERE a.id = b.origin_data_id AND a.claim_state='2' AND sUser.user_id=#{userId}")
    IPage<BookInfoVo> queryBookListByUserId(IPage<BookInfoVo> page,  @Param("userId") long userId);

    @Select("<script>" +
        "SELECT COUNT(1) FROM ach_user b LEFT JOIN sys_user u on FIND_IN_SET(u.user_id, b.user_ids) > 0 " +
        ",${tableName} a WHERE a.id = b.origin_data_id AND a.claim_state = #{claimState} " +
        "and u.user_id =#{userId} " +
        "</script>")
    Integer getAchCountMapByuserId(@Param("tableName") String tableName, @Param("claimState") int claimState, @Param("userId") long userId);

    @Select("SELECT dict_label,dict_value FROM sys_dict_data WHERE (dict_type = 'sys_ach_type') ORDER BY dict_sort ASC LIMIT 20")
    public List<Map<String, String>> getSysAchTypeDict();
}
