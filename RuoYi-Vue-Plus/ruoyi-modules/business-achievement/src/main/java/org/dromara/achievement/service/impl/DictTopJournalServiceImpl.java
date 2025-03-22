package org.dromara.achievement.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.achievement.domain.dto.DictTopJournalDto;
import org.dromara.achievement.domain.po.DictTopJournalPo;
import org.dromara.achievement.domain.vo.DictTopJournalVo;
import org.dromara.achievement.mapper.DictTopJournalMapper;
import org.dromara.achievement.service.IDictTopJournalService;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author Liu Yang
 * @since 2024-07-11
 */
@Service
@RequiredArgsConstructor
public class DictTopJournalServiceImpl extends ServiceImpl<DictTopJournalMapper, DictTopJournalPo> implements IDictTopJournalService {

    private final DictTopJournalMapper topJournalMapper;
    @Override
    public TableDataInfo<DictTopJournalVo> queryList(DictTopJournalDto dto, PageQuery pageQuery) {
        LambdaQueryWrapper<DictTopJournalPo> lqw = new LambdaQueryWrapper<>();
        lqw.like(dto.getJournalName() != null, DictTopJournalPo::getJournalName, dto.getJournalName())
            .like(dto.getPublisher() != null, DictTopJournalPo::getPublisher, dto.getPublisher())
            .like(dto.getIssn() != null, DictTopJournalPo::getIssn, dto.getIssn())
            .orderByDesc(DictTopJournalPo::getId);
        IPage<DictTopJournalVo> result = topJournalMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public DictTopJournalDto selectJournalName(String journalName) {
        DictTopJournalVo dictTopJournalVo = topJournalMapper.selectVoOne(new LambdaQueryWrapper<DictTopJournalPo>().eq(DictTopJournalPo::getJournalName, journalName));
        DictTopJournalDto dto = new DictTopJournalDto();
        if(dictTopJournalVo != null){
            BeanUtils.copyProperties(dictTopJournalVo, dto);
            return dto;
        }
        return null;
    }
}
