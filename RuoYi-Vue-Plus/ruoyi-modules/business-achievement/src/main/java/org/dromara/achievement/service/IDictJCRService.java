package org.dromara.achievement.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.achievement.domain.dto.DictJcrDto;
import org.dromara.achievement.domain.po.DictJcrPo;
import org.dromara.achievement.domain.vo.DictJcrVo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;

import java.math.BigDecimal;


public interface IDictJCRService extends IService<DictJcrPo> {

    BigDecimal getImpactFactorBySourceTitle(String sourceTitle);

    BigDecimal getImpactFactorByIssn(String issn);

    String getJCRBySourceTitle(String journal);

    String getJCRBySourceIssn(String issn);

    TableDataInfo<DictJcrVo> queryList(DictJcrDto dto, PageQuery pageQuery);

    DictJcrDto selectJournalName(String journal);
}
