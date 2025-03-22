package org.dromara.achievement.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.achievement.domain.dto.AchEditHistoryDto;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.history.domain.AchEditHistoryPo;
import org.dromara.common.mybatis.history.domain.AchEditHistoryVo;


/**
 * <p>
 * 服务类
 * </p>
 *
 * @author Liu Yang
 * @since 2024-08-15
 */
public interface IAchEditHistoryService extends IService<AchEditHistoryPo> {

    AchEditHistoryVo getLastOne(Long id,  String  tableName);

    TableDataInfo<AchEditHistoryVo> retrievalSelf(PageQuery query, AchEditHistoryDto achEditHistoryDto);

    TableDataInfo<AchEditHistoryVo> retrievalList(PageQuery query, AchEditHistoryDto achEditHistoryDto);
}
