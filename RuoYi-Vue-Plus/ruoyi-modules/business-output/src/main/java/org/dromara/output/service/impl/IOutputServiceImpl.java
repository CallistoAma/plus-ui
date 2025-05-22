package org.dromara.output.service.impl;

import cn.hutool.core.map.MapUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.compress.utils.Lists;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.output.domain.OutputPo;
import org.dromara.output.dto.ListAchDto;
import org.dromara.output.dto.ListBusinessAchDto;
import org.dromara.output.dto.ListBusinessDto;
import org.dromara.output.enums.AchievementTypeEnum;
import org.dromara.output.mapper.OutputMapper;
import org.dromara.output.service.IOutputService;
import org.dromara.output.vo.AchBusinessVo;
import org.dromara.output.vo.AchCountVo;
import org.dromara.output.vo.AchVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author Xing
 */
@Service
@Slf4j
public class IOutputServiceImpl extends ServiceImpl<OutputMapper, OutputPo> implements IOutputService {

    @Override
    public List<AchVo> listAch(ListAchDto listAchDto) {
        return this.baseMapper.listAch(listAchDto);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long bind(Integer businessModule, Long businessId, Long userId, Integer achType, Long originalId) {
        OutputPo outputPo = this.getOne(Wrappers.<OutputPo>lambdaQuery()
            .eq(OutputPo::getBusinessModule, businessModule)
            .eq(OutputPo::getBusinessId, businessId)
            .eq(OutputPo::getAchType, achType)
            .eq(OutputPo::getOriginalId, originalId));
        if (null != outputPo) {
            return outputPo.getId();
        }
        outputPo = new OutputPo(businessModule, businessId, achType, userId, originalId);
        this.save(outputPo);
        return outputPo.getId();
    }

    @Override
    public List<AchBusinessVo> listBusiness(ListBusinessDto listBusinessDto) {
        List<AchBusinessVo> result = Lists.newArrayList();
        List<OutputPo> list = this.list(Wrappers.<OutputPo>lambdaQuery()
            .select(OutputPo::getBusinessModule)
            .eq(OutputPo::getAchType, listBusinessDto.getAchType())
            .eq(OutputPo::getOriginalId, listBusinessDto.getOriginalId()));
        if (CollectionUtils.isEmpty(list)) {
            return result;
        }
        list.stream()
            .map(OutputPo::getBusinessModule)
            .distinct()
            .forEach(businessModule -> {
                result.addAll(this.baseMapper.listBusiness(listBusinessDto.getAchType(), listBusinessDto.getOriginalId(), businessModule));
            });
        return result;
    }

    @Override
    public Map<String, Integer> getOutputCountMapByUserId(Long userId, Integer businessModule, Long businessId) {
        List<AchCountVo> list = this.baseMapper.getOutputCountMapByUserId(userId, businessModule, businessId);
        Map<Integer, Integer> countMap = Map.of();
        if (CollectionUtils.isNotEmpty(list)) {
            countMap = list.stream().collect(Collectors.toMap(AchCountVo::getAchType, AchCountVo::getCount));
        }
        Map<String, Integer> resultMap = MapUtil.newHashMap();
        for (AchievementTypeEnum value : AchievementTypeEnum.values()) {
            Integer count = countMap.get(value.getCode());
            if (null == count) {
                count = 0;
            }
            resultMap.put(value.getComponentName(), count);
        }
        return resultMap;
    }

    @Override
    public IPage listBusinessAch(ListBusinessAchDto listBusinessAchDto, PageQuery pageQuery) {
        AchievementTypeEnum typeEnum = AchievementTypeEnum.getByCode(listBusinessAchDto.getAchType());
        if (AchievementTypeEnum.PAPER.getCode() == typeEnum.getCode()) {
            return this.baseMapper.listBusinessAchPaper(pageQuery.build(), listBusinessAchDto);
        }
        return this.baseMapper.listBusinessAch(pageQuery.build(), listBusinessAchDto, typeEnum.getTableName());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long userId, Integer businessModule, Long businessId, Integer achType, Long originalId) {
        this.remove(Wrappers.<OutputPo>lambdaQuery()
            .eq(OutputPo::getUserId, userId)
            .eq(OutputPo::getBusinessModule, businessModule)
            .eq(OutputPo::getBusinessId, businessId)
            .eq(OutputPo::getAchType, achType)
            .eq(OutputPo::getOriginalId, originalId));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Integer achType, List<Long> originalIds) {
        this.remove(Wrappers.<OutputPo>lambdaQuery()
            .eq(OutputPo::getAchType, achType)
            .in(OutputPo::getOriginalId, originalIds));
    }
}
