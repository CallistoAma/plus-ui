package org.dromara.achievement.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.dto.PatentDto;
import org.dromara.achievement.domain.po.AchUserPo;
import org.dromara.achievement.domain.po.PatentPo;
import org.dromara.achievement.domain.vo.PatentVo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.mapper.AchUserMapper;
import org.dromara.achievement.mapper.PatentMapper;
import org.dromara.achievement.service.IPatentService;
import org.dromara.common.core.domain.event.ProcessEvent;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.helper.DataPermissionHelper;
import org.dromara.common.satoken.utils.LoginHelper;
import org.springframework.beans.BeanUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;


/**
 * @author Randy Yan
 * 专利数据
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class PatentServiceImpl extends ServiceImpl<PatentMapper, PatentPo> implements IPatentService {

    private final PatentMapper patentMapper;

    private final ProcessHandlerService processHandlerService;

    private final AchUserMapper achUserMapper;



    @Override
    public TableDataInfo<PatentVo> queryPageList(PatentDto dto, PageQuery pageQuery) {
        DataPermissionHelper.setVariable("achType", AchievementTypeEnum.PATENT.getCode());
        LambdaQueryWrapper<PatentPo> lqw = buildQueryWrapper(dto);
        IPage<PatentVo> page = patentMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(page);
    }

    private LambdaQueryWrapper<PatentPo> buildQueryWrapper(PatentDto dto) {
        LambdaQueryWrapper<PatentPo> lqw = new LambdaQueryWrapper<>();
        lqw.like(dto.getPublishId() != null, PatentPo::getPublishId, dto.getPublishId())
            .like(dto.getTitle() != null, PatentPo::getTitle, dto.getTitle())
            .like(dto.getAuthorFullNames()!= null, PatentPo::getAuthorFullNames, dto.getAuthorFullNames())
            .like(dto.getCode() != null, PatentPo::getCode, dto.getCode())
            .like(dto.getType()!=null,PatentPo::getType,dto.getType())
            .like(dto.getOffice()!=null,PatentPo::getOffice,dto.getOffice())
            .eq(dto.getClaimState() != null, PatentPo::getClaimState, dto.getClaimState())
            .orderByDesc(PatentPo::getId);
        return lqw;
    }

    @Override
    public PatentVo queryById(Long id) {
        PatentPo patentPo = this.getById(id);
        return MapstructUtils.convert(patentPo, PatentVo.class);
    }

    @Override
    public boolean updatePatent(PatentDto dto) {
        PatentPo patentPo = this.getById(dto.getId());
        if (null == patentPo) {
            throw new ServiceException("未找到该专利数据");
        }
        return patentMapper.updateById(MapstructUtils.convert(dto, PatentPo.class)) > 0;
    }

    @Override
    public Map<String,Long> add(PatentDto patentDto) {
        //校验专利号是否存在
        PatentPo po = this.getOne(Wrappers.<PatentPo>lambdaQuery()
            .eq(PatentPo::getPublishId, patentDto.getPublishId()));
        if(null != po) {
            throw new ServiceException("当前专利号数据已存在");
        }
        AchUserPo achUserPo = new AchUserPo();
        PatentPo patentPo = MapstructUtils.convert(patentDto, PatentPo.class);
        if(patentMapper.insert(patentPo)>0){
            assert patentPo != null;
            List<Long> userIds = new ArrayList<>();
            List<Long> deptIds = new ArrayList<>();
            userIds.add(LoginHelper.getUserId());
            deptIds.add(LoginHelper.getDeptId());
             achUserPo.setAchType(AchievementTypeEnum.PATENT.getCode())
            .setOriginDataId(patentPo.getId())
            .setUserIds(userIds)
            .setDeptIds(deptIds).setAllAuthors(patentPo.getAuthorFullNames()).setAchTitle(patentPo.getTitle());
             achUserMapper.insert(achUserPo);
            return Map.of("id",patentPo.getId());
        }
        return null;
    }

    @Override
    public List<PatentDto> exportList(PatentDto dto) {
        List<PatentPo> patentPos = patentMapper.selectList(buildQueryWrapper(dto));
        List<PatentDto> patentDtos = new ArrayList<>();
        patentPos.forEach(patentPo -> {
            PatentDto patentDto = new PatentDto();
            BeanUtils.copyProperties(patentPo, patentDto);
            patentDtos.add(patentDto);
        });
        return patentDtos;
    }

    /**
     * 流程监听器 监听专利审核流程 需要改变当前认领表信息的认领状态
     *
     */
    @Transactional
    @EventListener(condition = "#processEvent.key.startsWith('patent_')")
    public void patentProcessHandler(ProcessEvent processEvent) {
        processHandlerService.handleProcess(processEvent, Long.valueOf(processEvent.getBusinessKey()), PatentPo.class);
    }
}
