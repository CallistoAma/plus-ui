package org.dromara.assess.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.dromara.assess.domain.entity.AnnualAssessDetail;
import org.dromara.assess.domain.vo.AnnualAssessDetailVo;
import org.dromara.assess.domain.vo.AnnualAssessTableVo;
import org.dromara.assess.domain.vo.AssessTableVo;
import org.dromara.assess.domain.vo.AssessUserInfoVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

/**
 * 考核填写Mapper接口
 *
 * @author
 * @date 2025-03-03
 */
public interface AnnualAssessDetailMapper extends BaseMapperPlus<AnnualAssessDetail, AnnualAssessDetailVo> {
    @Select("""
    SELECT a.*, b.user_id, b.id AS detail_id, b.assess_status AS detail_status
    FROM annualassess_table a
    JOIN annualassess_detail b ON a.id = b.assess_id
    WHERE b.user_id = #{userId}
""")
    IPage<AnnualAssessTableVo> selectDetailWithUserId(Page<AssessTableVo> page, @Param("userId") Long userId);

    @Select("""
    SELECT a.*, b.assess_id,b.assess_status, b.id AS detail_id
    FROM user_info a
    JOIN annualassess_detail b ON a.user_id = b.user_id
    WHERE b.assess_id = #{assess_id}
""")
    IPage<AssessUserInfoVo> selectDetailWithAssessId(Page<AssessUserInfoVo> page, @Param("assess_id") Long assess_id);
}
