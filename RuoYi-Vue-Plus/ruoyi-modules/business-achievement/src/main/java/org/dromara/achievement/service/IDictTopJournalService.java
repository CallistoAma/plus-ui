package org.dromara.achievement.service;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.achievement.domain.dto.DictTopJournalDto;
import org.dromara.achievement.domain.po.DictTopJournalPo;
import org.dromara.achievement.domain.vo.DictTopJournalVo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author Liu Yang
 * @since 2024-07-11
 */
public interface IDictTopJournalService extends IService<DictTopJournalPo> {
    TableDataInfo<DictTopJournalVo> queryList(DictTopJournalDto dto, PageQuery pageQuery);

    DictTopJournalDto selectJournalName(String journalName);
}
