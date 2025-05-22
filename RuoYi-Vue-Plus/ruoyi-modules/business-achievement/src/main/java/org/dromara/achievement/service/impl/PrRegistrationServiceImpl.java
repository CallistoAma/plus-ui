package org.dromara.achievement.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.dto.PrRegistrationDto;
import org.dromara.achievement.domain.po.AchClaimPo;
import org.dromara.achievement.domain.po.AchUserPo;
import org.dromara.achievement.domain.po.BookInfoPo;
import org.dromara.achievement.domain.po.PrRegistrationPo;
import org.dromara.achievement.domain.vo.PrRegistrationVo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.annotation.AutoClaim;
import org.dromara.achievement.mapper.AchClaimMapper;
import org.dromara.achievement.mapper.AchUserMapper;
import org.dromara.achievement.mapper.PrRegistrationMapper;
import org.dromara.achievement.service.IAchDataScopeService;
import org.dromara.achievement.service.IPrRegistrationService;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.helper.DataPermissionHelper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

/**
 * @Author : Randy Yan
 * @create 2024/11/16 13:28
 * @Description:
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class PrRegistrationServiceImpl extends ServiceImpl<PrRegistrationMapper, PrRegistrationPo> implements IPrRegistrationService {

    private final PrRegistrationMapper baseMapper;

    private final IAchDataScopeService achDataScopeService;

    private final AchUserMapper achUserMapper;

    private final AchClaimMapper achClaimMapper;


    @Override
    public TableDataInfo<PrRegistrationVo> queryPageList(PrRegistrationDto dto, PageQuery pageQuery) {
        LambdaQueryWrapper<PrRegistrationPo> lqw = buildQueryWrapper(dto);
        IPage<PrRegistrationVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public List<PrRegistrationVo> queryList(PrRegistrationDto dto) {
        LambdaQueryWrapper<PrRegistrationPo> lqw = buildQueryWrapper(dto);
        List<PrRegistrationVo> prRegistrationVos = baseMapper.selectVoList(lqw);
//        prRegistrationVos.forEach(vo -> {
//            SysDeptVo sysDeptVo = sysDeptService.selectDeptById(vo.getDepartment());
//            if(sysDeptVo != null) {
//                vo.setDepartmentName(sysDeptVo.getDeptName());
//            }
//        });
        return prRegistrationVos;
    }

    @Override
    public PrRegistrationVo queryById(Long id) {
        return baseMapper.selectVoById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @AutoClaim(AchievementTypeEnum.PR_REGISTRATION)
    public Map<String, Long> insertByDto(PrRegistrationDto dto) {
        PrRegistrationPo po = MapstructUtils.convert(dto, PrRegistrationPo.class);
        assert po != null;
        validEntityBeforeSave(po);
        baseMapper.insert(po);
        return Map.of("id",po.getId());
    }

    @Override
    public int updateByDto(PrRegistrationDto dto) {
        PrRegistrationPo po = MapstructUtils.convert(dto, PrRegistrationPo.class);
        assert po != null;
        validEntityBeforeSave(po);
        return baseMapper.updateById(po);
    }

    @Override
    @Transactional
    public int deleteWithValidByIds(List<Long> ids) {
        achClaimMapper.delete(Wrappers.<AchClaimPo>lambdaQuery().in(AchClaimPo::getOriginDataId, ids));
        achUserMapper.delete(Wrappers.<AchUserPo>lambdaQuery().in(AchUserPo::getOriginDataId, ids));
        return baseMapper.deleteByIds(ids);
    }

    /**
     * 构建查询条件
     */
    private LambdaQueryWrapper<PrRegistrationPo> buildQueryWrapper(PrRegistrationDto dto) {
        List<Long> ids = achDataScopeService.getUserAchievementIds(AchievementTypeEnum.PR_REGISTRATION);
        LambdaQueryWrapper<PrRegistrationPo> lqw = new LambdaQueryWrapper<>();
        lqw.like(StringUtils.isNotBlank(dto.getProjectName()), PrRegistrationPo::getProjectName, dto.getProjectName())
            .eq(StringUtils.isNotBlank(dto.getProjectCategory()), PrRegistrationPo::getProjectCategory, dto.getProjectCategory())
            .eq(StringUtils.isNotBlank(dto.getProjectSource()), PrRegistrationPo::getProjectSource, dto.getProjectSource())
            .eq(StringUtils.isNotBlank(dto.getProjectStatus()), PrRegistrationPo::getProjectStatus, dto.getProjectStatus())
            .like(StringUtils.isNotBlank(dto.getUnit()), PrRegistrationPo::getUnit, dto.getUnit())
            .in(ids!=null&&!ids.isEmpty(), PrRegistrationPo::getId, ids)
            .orderByDesc(PrRegistrationPo::getId);
        return lqw;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PrRegistrationPo po) {
        // 校验项目编号是否唯一
        if (StringUtils.isNotEmpty(po.getProjectNumber())) {
            boolean exists = baseMapper.exists(new LambdaQueryWrapper<PrRegistrationPo>()
                .eq(PrRegistrationPo::getProjectNumber, po.getProjectNumber())
                .ne(po.getId() != null, PrRegistrationPo::getId, po.getId()));
            if (exists) {
                throw new ServiceException("项目编号已存在");
            }
        }
    }

}
