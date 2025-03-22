package org.dromara.common.mybatis.history.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.common.mybatis.history.domain.AchEditHistoryPo;
import org.dromara.common.mybatis.history.domain.AchEditHistoryVo;


/**
 * <p>
 * Mapper 接口
 * </p>
 *
 * @author Liu Yang
 * @since 2024-08-16
 */
@Mapper
@InterceptorIgnore(tenantLine = "1", dataPermission = "0")
public interface AchEditHistoryMapper extends BaseMapperPlus<AchEditHistoryPo, AchEditHistoryVo> {
}
