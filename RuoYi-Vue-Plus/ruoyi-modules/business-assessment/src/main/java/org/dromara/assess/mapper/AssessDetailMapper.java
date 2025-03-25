package org.dromara.assess.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.dromara.assess.domain.AssessDetail;
import org.dromara.assess.domain.vo.AssessDetailVo;
import org.dromara.assess.domain.vo.AssessTableVo;
import org.dromara.assess.domain.vo.AssessUserInfoVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

/**
 * 考核填写Mapper接口
 *
 * @author
 * @date 2025-03-03
 */
public interface AssessDetailMapper  extends BaseMapperPlus<AssessDetail, AssessDetailVo> {
    @Select("""
    SELECT a.*, b.user_id, b.id AS detail_id
    FROM assess_table a
    JOIN assess_detail b ON a.id = b.assess_id
    WHERE b.user_id = #{userId}
""")
    IPage<AssessTableVo> selectDetailWithUserId(Page<AssessTableVo> page, @Param("userId") Long userId);

    @Select("""
    SELECT a.*, b.assess_id,b.assess_status, b.id AS detail_id
    FROM user_info a
    JOIN assess_detail b ON a.user_id = b.user_id
    WHERE b.assess_id = #{assess_id}
""")
    IPage<AssessUserInfoVo> selectDetailWithAssessId(Page<AssessUserInfoVo> page, @Param("assess_id") Long assess_id);
}
