package org.dromara.achievement.service.impl;

import com.alibaba.fastjson.JSONObject;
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
import org.dromara.achievement.domain.po.AchClaimPo;
import org.dromara.achievement.domain.po.AchUserPo;
import org.dromara.achievement.domain.po.StandardPo;
import org.dromara.achievement.domain.vo.AuthorVo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.annotation.AutoClaim;
import org.dromara.achievement.mapper.AchClaimMapper;
import org.dromara.achievement.mapper.AchUserMapper;
import org.dromara.achievement.service.IAchDataScopeService;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.achievement.domain.dto.AwardDto;
import org.dromara.achievement.domain.dto.ListAwardDto;
import org.dromara.achievement.domain.po.AwardPo;
import org.dromara.achievement.domain.vo.AwardVo;
import org.dromara.achievement.mapper.AwardMapper;
import org.dromara.achievement.service.IAwardService;
import org.dromara.common.mybatis.helper.DataPermissionHelper;
import org.dromara.output.service.IOutputService;
import org.springframework.beans.BeanUtils;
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
public class AwardServiceImpl extends ServiceImpl<AwardMapper, AwardPo> implements IAwardService {

    private final AchUserMapper achUserMapper;
    private final AwardMapper awardMapper;
    private final AchClaimMapper achClaimMapper;
    private final IOutputService iOutputService;
    private final IAchDataScopeService achDataScopeService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    @AutoClaim(AchievementTypeEnum.AWARD)
    public Map<String,Long> save(AwardDto awardDto) {
        AwardPo po = new AwardPo();
        if(StringUtils.isNotBlank(awardDto.getPrimaryContributors())){
            String[] authors = awardDto.getPrimaryContributors().split("、");
            List<AuthorVo> authorVos = new ArrayList<>();
            for (String author : authors) {
                String trimmedAuthor = author.trim();
                AuthorVo authorVo = new AuthorVo();
                authorVo.setName(trimmedAuthor);
                authorVos.add(authorVo);
            }
            //将所有作者转为json 保存到相应的字段中
            String jsonString = JSONObject.toJSONString(authorVos);
            awardDto.setPrimaryContributorsJson(jsonString);
        }
        BeanUtils.copyProperties(awardDto, po);
        awardMapper.insert(po);
        return  Map.of("id",po.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean update(AwardDto awardDto) {
        AwardPo po = this.getById(awardDto.getId());
        if (null == po) {
            throw new ServiceException("未找到数据");
        }
        BeanUtils.copyProperties(awardDto, po);
        return this.updateById(po);
    }

    @Override
    public IPage<AwardVo> listData(ListAwardDto listAwardDto, PageQuery pageQuery) {
        List<Long> ids = achDataScopeService.getUserAchievementIds(AchievementTypeEnum.AWARD);
        Page<AwardPo> page = this.page(pageQuery.build(), Wrappers.<AwardPo>lambdaQuery()
            .like(StringUtils.isNotBlank(listAwardDto.getAwardDate()), AwardPo::getAwardDate, listAwardDto.getAwardDate())
            .like(StringUtils.isNotBlank(listAwardDto.getLevel()), AwardPo::getLevel, listAwardDto.getLevel())
            .like(StringUtils.isNotBlank(listAwardDto.getType()), AwardPo::getType, listAwardDto.getType())
            .like(StringUtils.isNotBlank(listAwardDto.getProjectName()), AwardPo::getProjectName, listAwardDto.getProjectName())
            .like(StringUtils.isNotBlank(listAwardDto.getPrimaryContributors()), AwardPo::getPrimaryContributors, listAwardDto.getPrimaryContributors())
            .like(StringUtils.isNotBlank(listAwardDto.getRecommendOrganization()), AwardPo::getRecommendOrganization, listAwardDto.getRecommendOrganization())
            .eq(ObjectUtils.isNotNull(listAwardDto.getClaimState()), AwardPo::getClaimState, listAwardDto.getClaimState())
            .in(ids!=null&&!ids.isEmpty(), AwardPo::getId, ids)
            .orderByDesc(AwardPo::getId)); // 倒序排列
        IPage<AwardVo> resultPage = new Page<>();
        BeanUtils.copyProperties(page, resultPage);
        if (CollectionUtils.isEmpty(page.getRecords())) {
            return resultPage;
        }
        List<AwardVo> resultList = Lists.newArrayList();
        page.getRecords().forEach(po -> {
            AwardVo vo = new AwardVo();
            BeanUtils.copyProperties(po, vo);
            resultList.add(vo);
        });
        resultPage.setRecords(resultList);
        return resultPage;
    }

    @Override
    public List<AwardDto> exportList(AwardDto dto) {
        List<Long> ids = achDataScopeService.getUserAchievementIds(AchievementTypeEnum.AWARD);
        List<AwardPo> awardPos = awardMapper.selectList(Wrappers.<AwardPo>lambdaQuery()
            .like(StringUtils.isNotBlank(dto.getAwardDate()), AwardPo::getAwardDate, dto.getAwardDate())
            .like(StringUtils.isNotBlank(dto.getLevel()), AwardPo::getLevel, dto.getLevel())
            .like(StringUtils.isNotBlank(dto.getType()), AwardPo::getType, dto.getType())
            .like(StringUtils.isNotBlank(dto.getProjectName()), AwardPo::getProjectName, dto.getProjectName())
            .like(StringUtils.isNotBlank(dto.getPrimaryContributors()), AwardPo::getPrimaryContributors, dto.getPrimaryContributors())
            .like(StringUtils.isNotBlank(dto.getRecommendOrganization()), AwardPo::getRecommendOrganization, dto.getRecommendOrganization())
            .eq(ObjectUtils.isNotNull(dto.getClaimState()), AwardPo::getClaimState, dto.getClaimState())
            .in(ids!=null&&!ids.isEmpty(), AwardPo::getId, ids)
            .orderByDesc(AwardPo::getId));
        List<AwardDto> awardDtos = Lists.newArrayList();
        awardPos.forEach(po -> {
            AwardDto awardDto = new AwardDto();
            BeanUtils.copyProperties(po, awardDto);
            awardDtos.add(awardDto);
        });
        return awardDtos;
    }

    @Override
    @Transactional
    public void removeAllData(List<Long> ids) {
        achClaimMapper.delete(Wrappers.<AchClaimPo>lambdaQuery().in(AchClaimPo::getOriginDataId, ids));
        achUserMapper.delete(Wrappers.<AchUserPo>lambdaQuery().in(AchUserPo::getOriginDataId, ids));
        awardMapper.deleteByIds(ids);
        iOutputService.delete(AchievementTypeEnum.AWARD.getCode(),ids);
    }


    @Override
    public List<AwardVo> listDataByids(List<Long> ids) {
        List<AwardPo> page = this.listByIds(ids);
        List<AwardVo> resultPage = new ArrayList<>();

        List<AwardVo> resultList = Lists.newArrayList();
        page.forEach(po -> {
            AwardVo vo = new AwardVo();
            BeanUtils.copyProperties(po, vo);
            resultList.add(vo);
        });
        return resultList;
    }
//    /**
//     * 流程监听器 监听标准审核流程 需要改变当前认领表信息的认领状态
//     *
//     */
//    @Transactional
//    @EventListener(condition = "#processEvent.flowCode.toLowerCase().startsWith('award_')")
//    public void standardProcessHandler(ProcessEvent processEvent) {
//        processHandlerService.handleProcess(processEvent, Long.valueOf(processEvent.getBusinessId()), AwardPo.class);
//    }
}
