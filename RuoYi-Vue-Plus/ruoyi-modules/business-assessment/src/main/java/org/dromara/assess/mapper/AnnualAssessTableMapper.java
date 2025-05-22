package org.dromara.assess.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import org.apache.ibatis.annotations.Param;
import org.dromara.assess.domain.AnnualAssessTable;
import org.dromara.assess.domain.AssessTable;
import org.dromara.assess.domain.vo.AnnualAssessTableVo;
import org.dromara.assess.domain.vo.AssessTableVo;
import org.dromara.common.mybatis.annotation.DataColumn;
import org.dromara.common.mybatis.annotation.DataPermission;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.SysDept;
import org.dromara.system.domain.vo.SysDeptVo;

import java.util.List;

/**
 * 年度考核Mapper接口
 *
 */
public interface AnnualAssessTableMapper extends BaseMapperPlus<AnnualAssessTable, AnnualAssessTableVo> {

    /**
     * 查询考核管理数据
     *
     * @param queryWrapper 查询条件
     * @return 考核信息集合
     */
    @DataPermission({
        @DataColumn(key = "assessName", value = "id")
    })
    List<AnnualAssessTable> selectAssessList(@Param(Constants.WRAPPER) Wrapper<AnnualAssessTable> queryWrapper);
}
