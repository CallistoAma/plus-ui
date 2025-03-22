package org.dromara.achievement.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.dto.PaperOriginDataDto;
import org.dromara.achievement.domain.po.AchUserPo;
import org.dromara.achievement.domain.po.PaperOriginDataPo;
import org.dromara.achievement.domain.vo.PaperOriginDataVo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.enums.ClaimTypeEnum;
import org.dromara.achievement.mapper.AchUserMapper;
import org.dromara.achievement.mapper.PaperOriginDataMapper;
import org.dromara.achievement.service.IPaperOriginDataService;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.helper.DataPermissionHelper;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.mapper.SysUserMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
@Slf4j
@RequiredArgsConstructor
public class PaperOriginDataServiceImpl extends ServiceImpl<PaperOriginDataMapper, PaperOriginDataPo> implements IPaperOriginDataService {

    private final PaperOriginDataMapper paperOriginDataMapper;

    private final SysUserMapper userMapper;

    private final AchUserMapper achUserMapper;


    @Override
    public TableDataInfo<PaperOriginDataVo> queryPageList(PaperOriginDataDto dto, PageQuery pageQuery) {
        DataPermissionHelper.setVariable("achType", AchievementTypeEnum.PAPER.getCode());
//        dto.setClaimState(ClaimTypeEnum.UNCLAIMED.getCode());  // 设置过滤条件为“未认领”
        LambdaQueryWrapper<PaperOriginDataPo> lqw = buildQueryWrapper(dto);
        Page<PaperOriginDataVo> result = paperOriginDataMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public PaperOriginDataVo queryById(Long id) {
        return paperOriginDataMapper.selectVoById(id);
    }

    @Override
    public boolean save(PaperOriginDataDto dto) {
        AchUserPo achUserPo = new AchUserPo();
        PaperOriginDataPo dataPo = MapstructUtils.convert(dto, PaperOriginDataPo.class);
        PaperOriginDataPo paperOriginDataPo = paperOriginDataMapper.selectOne(new LambdaQueryWrapper<PaperOriginDataPo>().eq(PaperOriginDataPo::getDoi, dataPo.getDoi())
            .eq(PaperOriginDataPo::getPaperTitle, dataPo.getPaperTitle()));
        if(paperOriginDataPo != null){
            throw new ServiceException("该论文已存在");
        }
        boolean flag = paperOriginDataMapper.insert(dataPo) > 0;
        if(flag){
            List<Long> userIds = new ArrayList<>();
            List<Long> deptIds = new ArrayList<>();
            userIds.add(LoginHelper.getUserId());
            deptIds.add(LoginHelper.getDeptId());
            assert dataPo != null;
            achUserPo.setAchType(AchievementTypeEnum.PAPER.getCode())
                .setOriginDataId(dataPo.getId())
            .setUserIds(userIds)
            .setDeptIds(deptIds).setAchTitle(dataPo.getPaperTitle()).setAllAuthors(dataPo.getAuthors());
            achUserMapper.insert(achUserPo);
            return true;
        }
        return false;
    }

    private LambdaQueryWrapper<PaperOriginDataPo> buildQueryWrapper(PaperOriginDataDto bo) {
        LambdaQueryWrapper<PaperOriginDataPo> lqw = new LambdaQueryWrapper<>();
        lqw.eq(bo.getClaimState() != null, PaperOriginDataPo::getClaimState, bo.getClaimState());
        lqw.eq(bo.getId() != null, PaperOriginDataPo::getId, bo.getId());
        lqw.like(bo.getDoi()!=null, PaperOriginDataPo::getDoi, bo.getDoi());
        lqw.like(bo.getPaperTitle() != null, PaperOriginDataPo::getPaperTitle, bo.getPaperTitle());
        lqw.like(bo.getPublicationType() != null, PaperOriginDataPo::getPublicationType, bo.getPublicationType());
        lqw.like(bo.getAuthors() != null, PaperOriginDataPo::getAuthors, bo.getAuthors())
            .like(bo.getUnit() != null, PaperOriginDataPo::getUnit, bo.getUnit())
            .like(bo.getDepartmentCenter()!= null,PaperOriginDataPo::getDepartmentCenter, bo.getDepartmentCenter())
            .orderByDesc(PaperOriginDataPo::getId);
        return lqw;
    }

}
