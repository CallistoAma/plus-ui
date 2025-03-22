package org.dromara.achievement.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.compress.utils.Lists;
import org.apache.commons.lang3.StringUtils;
import org.dromara.achievement.domain.po.AchUserPo;
import org.dromara.achievement.domain.po.AwardPo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.mapper.AchUserMapper;
import org.dromara.common.core.domain.event.ProcessEvent;
import org.dromara.common.core.exception.GlobalException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.achievement.domain.dto.GuidelineDto;
import org.dromara.achievement.domain.dto.ListGuidelineDto;
import org.dromara.achievement.domain.po.GuidelinePo;
import org.dromara.achievement.domain.vo.GuidelineVo;
import org.dromara.achievement.mapper.GuidelineMapper;
import org.dromara.achievement.service.IGuidelineService;
import org.dromara.common.mybatis.helper.DataPermissionHelper;
import org.dromara.common.satoken.utils.LoginHelper;
import org.springframework.beans.BeanUtils;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @author Xing
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class GuidelineServiceImpl extends ServiceImpl<GuidelineMapper, GuidelinePo> implements IGuidelineService {

    private final ProcessHandlerService processHandlerService;

    private final GuidelineMapper guidelineMapper;

    private final AchUserMapper achUserMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String,Long> save(GuidelineDto guidelineDto) {
        GuidelinePo guidelinePo = MapstructUtils.convert(guidelineDto, GuidelinePo.class);
        AchUserPo achUserPo = new AchUserPo();
        int flag = guidelineMapper.insert(guidelinePo);
        if(flag>0){
            assert guidelinePo != null;
            List<Long> userIds = new ArrayList<>();
            List<Long> deptIds = new ArrayList<>();
            userIds.add(LoginHelper.getUserId());
            deptIds.add(LoginHelper.getDeptId());
            achUserPo.setAchType(AchievementTypeEnum.GUIDELINE.getCode())
            .setOriginDataId(guidelinePo.getId())
            .setUserIds(userIds)
            .setDeptIds(deptIds).setAchTitle(guidelinePo.getName()).setAllAuthors(guidelinePo.getAuthor());
            achUserMapper.insert(achUserPo);
            return Map.of("id",guidelinePo.getId());
        }
        return null;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean update(GuidelineDto guidelineDto) {
        GuidelinePo po = this.getById(guidelineDto.getId());
        if (null == po) {
            throw new GlobalException("未找到数据");
        }
        BeanUtils.copyProperties(guidelineDto, po);
        return this.updateById(po);
    }

    @Override
    public IPage<GuidelineVo> listData(ListGuidelineDto listGuidelineDto, PageQuery pageQuery) {
        DataPermissionHelper.setVariable("achType", AchievementTypeEnum.GUIDELINE.getCode());
        Page<GuidelinePo> page = this.page(pageQuery.build(), Wrappers.<GuidelinePo>lambdaQuery()
            .like(StringUtils.isNotBlank(listGuidelineDto.getName()), GuidelinePo::getName, listGuidelineDto.getName())
            .like(StringUtils.isNotBlank(listGuidelineDto.getPeriodical()), GuidelinePo::getPeriodical, listGuidelineDto.getPeriodical())
            .like(StringUtils.isNotBlank(listGuidelineDto.getYear()), GuidelinePo::getYear, listGuidelineDto.getYear())
            .like(StringUtils.isNotBlank(listGuidelineDto.getNamedAuthor()), GuidelinePo::getNamedAuthor, listGuidelineDto.getNamedAuthor())
            .like(StringUtils.isNotBlank(listGuidelineDto.getAuthor()), GuidelinePo::getAuthor, listGuidelineDto.getAuthor())
            .like(StringUtils.isNotBlank(listGuidelineDto.getOrganization()), GuidelinePo::getOrganization, listGuidelineDto.getOrganization())
            .eq(ObjectUtils.isNotEmpty(listGuidelineDto.getClaimState()), GuidelinePo::getClaimState, listGuidelineDto.getClaimState())
            .orderByDesc(GuidelinePo::getId)); // 倒序排列
        IPage<GuidelineVo> resultPage = new Page<>();
        BeanUtils.copyProperties(page, resultPage);
        if (CollectionUtils.isEmpty(page.getRecords())) {
            return resultPage;
        }
        List<GuidelineVo> resultList = Lists.newArrayList();
        page.getRecords().forEach(po -> {
            GuidelineVo vo = new GuidelineVo();
            BeanUtils.copyProperties(po, vo);
            resultList.add(vo);
        });
        resultPage.setRecords(resultList);
        return resultPage;
    }

    @Override
    public List<GuidelineDto> exportList(GuidelineDto dto) {
        List<GuidelinePo> guidelinePos = guidelineMapper.selectList(Wrappers.<GuidelinePo>lambdaQuery()
            .like(StringUtils.isNotBlank(dto.getName()), GuidelinePo::getName, dto.getName())
            .like(StringUtils.isNotBlank(dto.getPeriodical()), GuidelinePo::getPeriodical, dto.getPeriodical())
            .like(StringUtils.isNotBlank(dto.getYear()), GuidelinePo::getYear, dto.getYear())
            .like(StringUtils.isNotBlank(dto.getNamedAuthor()), GuidelinePo::getNamedAuthor, dto.getNamedAuthor())
            .like(StringUtils.isNotBlank(dto.getAuthor()), GuidelinePo::getAuthor, dto.getAuthor())
            .like(StringUtils.isNotBlank(dto.getOrganization()), GuidelinePo::getOrganization, dto.getOrganization())
            .eq(ObjectUtils.isNotEmpty(dto.getClaimState()), GuidelinePo::getClaimState, dto.getClaimState())
            .orderByDesc(GuidelinePo::getId));
        List<GuidelineDto> guidelineDtos = Lists.newArrayList();
        guidelinePos.forEach(po -> {
            GuidelineDto guidelineDto = new GuidelineDto();
            BeanUtils.copyProperties(po, guidelineDto);
            guidelineDtos.add(guidelineDto);
        });
        return guidelineDtos;
    }

    /**
     * 流程监听器 监听标准审核流程 需要改变当前认领表信息的认领状态
     *
     */
    @Transactional
    @EventListener(condition = "#processEvent.key.startsWith('guideline_')")
    public void standardProcessHandler(ProcessEvent processEvent) {
        processHandlerService.handleProcess(processEvent, Long.valueOf(processEvent.getBusinessKey()), GuidelinePo.class);
    }
}
