package org.dromara.achievement.service.impl;

import cn.hutool.core.util.ObjUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.achievement.domain.dto.AchEditHistoryDto;
import org.dromara.achievement.service.IAchEditHistoryService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.history.domain.AchEditHistoryPo;
import org.dromara.common.mybatis.history.domain.AchEditHistoryVo;
import org.dromara.common.mybatis.history.mapper.AchEditHistoryMapper;
import org.dromara.common.satoken.utils.LoginHelper;
import org.springframework.stereotype.Service;

/**
 * @author Liu Yang
 * @since 2024-08-15
 */
@Service
@RequiredArgsConstructor
public class AchEditHistoryServiceImpl extends ServiceImpl<AchEditHistoryMapper, AchEditHistoryPo> implements IAchEditHistoryService {

    private final AchEditHistoryMapper achEditHistoryMapper;

    @Override
    public AchEditHistoryVo getLastOne(Long id, String  tableName) {
        AchEditHistoryPo achEditHistoryPo = achEditHistoryMapper.selectOne(new LambdaQueryWrapper<AchEditHistoryPo>()
            .eq(StringUtils.isNotEmpty(tableName),AchEditHistoryPo::getTableName, tableName)
            .eq(AchEditHistoryPo::getRowId, id)
            .orderByDesc(AchEditHistoryPo::getId)
            .last("limit 1"));
        return MapstructUtils.convert(achEditHistoryPo, AchEditHistoryVo.class);
    }

    @Override
    public TableDataInfo<AchEditHistoryVo> retrievalSelf(PageQuery query, AchEditHistoryDto achEditHistoryDto) {
        Long userId = LoginHelper.getUserId();
        LambdaQueryWrapper<AchEditHistoryPo> wrapper = new LambdaQueryWrapper<AchEditHistoryPo>()
                .eq(ObjUtil.isNotEmpty(userId), AchEditHistoryPo::getEditorId, userId);
        IPage<AchEditHistoryVo> selectedVoPage = achEditHistoryMapper.selectVoPage(query.build(), wrapper);
        return TableDataInfo.build(selectedVoPage);
    }

    @Override
    public TableDataInfo<AchEditHistoryVo> retrievalList(PageQuery query, AchEditHistoryDto achEditHistoryDto) {
        LambdaQueryWrapper<AchEditHistoryPo> lqw = new LambdaQueryWrapper<>();
        lqw.eq(ObjUtil.isNotEmpty(achEditHistoryDto.getTableName()), AchEditHistoryPo::getTableName, achEditHistoryDto.getTableName())
            .eq(StringUtils.isNotEmpty(achEditHistoryDto.getOperation()), AchEditHistoryPo::getOperation, achEditHistoryDto.getOperation())
            .like(StringUtils.isNotEmpty(achEditHistoryDto.getChangedData()), AchEditHistoryPo::getChangedData, achEditHistoryDto.getChangedData())
            .orderByDesc(AchEditHistoryPo::getEditTime);
        Page<AchEditHistoryVo> achEditHistoryPoPage = achEditHistoryMapper.selectVoPage(query.build(), lqw);
        return TableDataInfo.build(achEditHistoryPoPage);
    }
}
