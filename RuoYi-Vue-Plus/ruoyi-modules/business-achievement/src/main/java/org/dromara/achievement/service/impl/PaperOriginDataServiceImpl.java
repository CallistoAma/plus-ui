package org.dromara.achievement.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.compress.utils.Lists;
import org.dromara.achievement.domain.dto.PaperOriginDataDto;
import org.dromara.achievement.domain.po.*;
import org.dromara.achievement.domain.vo.PaperOriginDataVo;
import org.dromara.achievement.domain.vo.PaperOriginDataVo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.annotation.AutoClaim;
import org.dromara.achievement.mapper.AchClaimMapper;
import org.dromara.achievement.mapper.AchUserMapper;
import org.dromara.achievement.mapper.PaperHandleDataMapper;
import org.dromara.achievement.mapper.PaperOriginDataMapper;
import org.dromara.achievement.service.IAchDataScopeService;
import org.dromara.achievement.service.IPaperOriginDataService;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.helper.DataPermissionHelper;
import org.dromara.output.service.IOutputService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;


@Service
@Slf4j
@RequiredArgsConstructor
public class PaperOriginDataServiceImpl extends ServiceImpl<PaperOriginDataMapper, PaperOriginDataPo> implements IPaperOriginDataService {

    private final PaperOriginDataMapper paperOriginDataMapper;

    private final AchUserMapper achUserMapper;

    private final PaperHandleDataMapper paperHandleDataMapper;

    private final AchClaimMapper achClaimMapper;

    private final IOutputService iOutputService;

    private final IAchDataScopeService achDataScopeService;



    @Override
    public TableDataInfo<PaperOriginDataVo> queryPageList(PaperOriginDataDto dto, PageQuery pageQuery) {
        LambdaQueryWrapper<PaperOriginDataPo> lqw = buildQueryWrapper(dto);
        Page<PaperOriginDataVo> result = paperOriginDataMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public PaperOriginDataVo queryById(Long id) {
        return paperOriginDataMapper.selectVoById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @AutoClaim(AchievementTypeEnum.PAPER)
    public Map<String, Long> save(PaperOriginDataDto dto) {
        AchUserPo achUserPo = new AchUserPo();
        PaperOriginDataPo dataPo = MapstructUtils.convert(dto, PaperOriginDataPo.class);
        PaperOriginDataPo paperOriginDataPo = paperOriginDataMapper.selectOne(new LambdaQueryWrapper<PaperOriginDataPo>().eq(PaperOriginDataPo::getDoi, dataPo.getDoi())
            .eq(PaperOriginDataPo::getPaperTitle, dataPo.getPaperTitle()));
        if(paperOriginDataPo != null){
            throw new ServiceException("该论文已存在");
        }
        paperOriginDataMapper.insert(dataPo);
        return Map.of("id",dataPo.getId());
    }

    @Override
    @Transactional
    public boolean removeAllData(Long id) {
        paperOriginDataMapper.deleteById(id);
        achUserMapper.delete(new LambdaQueryWrapper<AchUserPo>().eq(id!=null,AchUserPo::getOriginDataId,id));
        paperHandleDataMapper.delete(new LambdaQueryWrapper<PaperHandleDataPo>().eq(id!=null,PaperHandleDataPo::getPaperId,id));
        achClaimMapper.delete(new LambdaQueryWrapper<AchClaimPo>().eq(id!=null,AchClaimPo::getOriginDataId,id));
        ArrayList<Long> ids = new ArrayList<>();
        ids.add(id);
        iOutputService.delete(AchievementTypeEnum.PAPER.getCode(),ids);
        return true;
    }

    private LambdaQueryWrapper<PaperOriginDataPo> buildQueryWrapper(PaperOriginDataDto bo) {
        List<Long> ids = achDataScopeService.getUserAchievementIds(AchievementTypeEnum.PAPER);
        LambdaQueryWrapper<PaperOriginDataPo> lqw = new LambdaQueryWrapper<>();
        lqw.eq(bo.getClaimState() != null, PaperOriginDataPo::getClaimState, bo.getClaimState())
            .eq(bo.getId() != null, PaperOriginDataPo::getId, bo.getId())
            .like(bo.getDoi()!=null, PaperOriginDataPo::getDoi, bo.getDoi())
            .like(bo.getPaperTitle() != null, PaperOriginDataPo::getPaperTitle, bo.getPaperTitle())
            .like(bo.getPublicationType() != null, PaperOriginDataPo::getPublicationType, bo.getPublicationType())
            .like(bo.getAuthors() != null, PaperOriginDataPo::getAuthors, bo.getAuthors())
            .like(bo.getUnit() != null, PaperOriginDataPo::getUnit, bo.getUnit())
            .like(bo.getDepartmentCenter()!= null,PaperOriginDataPo::getDepartmentCenter, bo.getDepartmentCenter())
            .in(ids!=null&&!ids.isEmpty(), PaperOriginDataPo::getId, ids)
            .orderByDesc(PaperOriginDataPo::getId);
        return lqw;
    }

    @Override
    public List<PaperOriginDataVo> listDataByids(List<Long> ids) {
        List<PaperOriginDataPo> page = this.listByIds(ids);
        List<PaperOriginDataVo> resultPage = new ArrayList<>();

        List<PaperOriginDataVo> resultList = Lists.newArrayList();
        page.forEach(po -> {
            PaperOriginDataVo vo = new PaperOriginDataVo();
            BeanUtils.copyProperties(po, vo);
            resultList.add(vo);
        });
        return resultList;
    }

}
