package org.dromara.appointment.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.appointment.domain.AchievementInfo;
import org.dromara.appointment.domain.bo.AchievementInfoBo;
import org.dromara.appointment.domain.vo.AchievementInfoVo;
import org.dromara.appointment.mapper.AchievementInfoMapper;
import org.dromara.appointment.service.IAchievementInfoService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 业绩成果 Service 业务层处理
 *
 * @author
 * @date 2025-03-08
 */
@RequiredArgsConstructor
@Service
public class AchievementInfoServiceImpl implements IAchievementInfoService {

    private final AchievementInfoMapper baseMapper;

    @Override
    public AchievementInfoVo queryById(Integer id) {
        return baseMapper.selectVoById(id);
    }

    @Override
    public TableDataInfo<AchievementInfoVo> queryPageList(AchievementInfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<AchievementInfo> lqw = buildQueryWrapper(bo);
        Page<AchievementInfoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public TableDataInfo<AchievementInfoVo> customPageList(AchievementInfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<AchievementInfo> lqw = buildQueryWrapper(bo);
        Page<AchievementInfoVo> result = baseMapper.customPageList(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public List<AchievementInfoVo> queryList(AchievementInfoBo bo) {
        return baseMapper.selectVoList(buildQueryWrapper(bo));
    }

    private LambdaQueryWrapper<AchievementInfo> buildQueryWrapper(AchievementInfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<AchievementInfo> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getUserid() != null, AchievementInfo::getUserid, bo.getUserid());
        lqw.eq(bo.getPositionid() != null, AchievementInfo::getPositionid, bo.getPositionid());
        lqw.like(StringUtils.isNotBlank(bo.getAward_achievements()), AchievementInfo::getAward_achievements, bo.getAward_achievements());
        lqw.like(StringUtils.isNotBlank(bo.getProject_topics()), AchievementInfo::getProject_topics, bo.getProject_topics());
        lqw.like(StringUtils.isNotBlank(bo.getPapers_works()), AchievementInfo::getPapers_works, bo.getPapers_works());
        lqw.like(StringUtils.isNotBlank(bo.getPlatform_construction()), AchievementInfo::getPlatform_construction, bo.getPlatform_construction());
        lqw.like(StringUtils.isNotBlank(bo.getIntellectual_property()), AchievementInfo::getIntellectual_property, bo.getIntellectual_property());
        lqw.like(StringUtils.isNotBlank(bo.getSociety_positions()), AchievementInfo::getSociety_positions, bo.getSociety_positions());
        lqw.like(StringUtils.isNotBlank(bo.getImportant_scientific_achievements()), AchievementInfo::getImportant_scientific_achievements, bo.getImportant_scientific_achievements());
        lqw.like(StringUtils.isNotBlank(bo.getOther_info()), AchievementInfo::getOther_info, bo.getOther_info());
        lqw.eq(bo.getStatus() != null, AchievementInfo::getStatus, bo.getStatus());
        lqw.like(StringUtils.isNotBlank(bo.getStandby1()), AchievementInfo::getStandby1, bo.getStandby1());
        lqw.like(StringUtils.isNotBlank(bo.getStandby2()), AchievementInfo::getStandby2, bo.getStandby2());
        lqw.between(params.get("beginCreateTime") != null && params.get("endCreateTime") != null,
                AchievementInfo::getCreateTime, params.get("beginCreateTime"), params.get("endCreateTime"));
        lqw.orderByAsc(AchievementInfo::getId);
        return lqw;
    }

    @Override
    public Integer insertByBo(AchievementInfoBo bo) {
        AchievementInfo add = MapstructUtils.convert(bo, AchievementInfo.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return add.getId();
    }

    @Override
    public Boolean updateByBo(AchievementInfoBo bo) {
        AchievementInfo update = MapstructUtils.convert(bo, AchievementInfo.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(AchievementInfo entity) {
        // 可根据实际需求添加更多校验逻辑
//        if (entity.getUserid() == null) {
//            throw new ServiceException("用户 ID 不能为空");
//        }
//        if (entity.getPositionid() == null) {
//            throw new ServiceException("职位 ID 不能为空");
//        }
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Integer> ids, Boolean isValid) {
        if (isValid) {
            List<AchievementInfo> list = baseMapper.selectByIds(ids);
            if (list.size() != ids.size()) {
                throw new ServiceException("您没有删除权限!");
            }
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    @Override
    public Boolean saveBatch(List<AchievementInfo> list) {
        return baseMapper.insertBatch(list);
    }
}
