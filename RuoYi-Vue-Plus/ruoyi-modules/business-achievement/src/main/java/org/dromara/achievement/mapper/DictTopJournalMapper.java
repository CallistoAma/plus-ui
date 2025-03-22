package org.dromara.achievement.mapper;


import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.dromara.achievement.domain.po.DictTopJournalPo;
import org.dromara.achievement.domain.vo.DictTopJournalVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

/**
 * <p>
 * Mapper 接口
 * </p>
 *
 * @author Liu Yang
 * @since 2024-07-11
 */
@Mapper
@InterceptorIgnore(dataPermission = "false", tenantLine = "true")
public interface DictTopJournalMapper extends BaseMapperPlus<DictTopJournalPo, DictTopJournalVo> {

    @Select("SELECT 1 from dict_top_journal where journal_name = #{journalName}")
    Integer isTopJournal(String journalName);

}
