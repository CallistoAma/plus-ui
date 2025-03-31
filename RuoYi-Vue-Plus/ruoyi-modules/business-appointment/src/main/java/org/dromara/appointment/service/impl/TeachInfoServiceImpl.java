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
import org.dromara.appointment.domain.TeachInfo;
import org.dromara.appointment.domain.bo.TeachInfoBo;
import org.dromara.appointment.domain.vo.TeachInfoVo;
import org.dromara.appointment.mapper.TeachInfoMapper;
import org.dromara.appointment.service.ITeachInfoService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 教学信息 Service 业务层处理
 *
 * @author
 * @date 2025-03-08
 */
@RequiredArgsConstructor
@Service
public class TeachInfoServiceImpl implements ITeachInfoService {

    private final TeachInfoMapper baseMapper;

    @Override
    public TeachInfoVo queryById(Integer id) {
        return baseMapper.selectVoById(id);
    }

    @Override
    public TableDataInfo<TeachInfoVo> queryPageList(TeachInfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TeachInfo> lqw = buildQueryWrapper(bo);
        Page<TeachInfoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public TableDataInfo<TeachInfoVo> customPageList(TeachInfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TeachInfo> lqw = buildQueryWrapper(bo);
        Page<TeachInfoVo> result = baseMapper.customPageList(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public List<TeachInfoVo> queryList(TeachInfoBo bo) {
        return baseMapper.selectVoList(buildQueryWrapper(bo));
    }

    private LambdaQueryWrapper<TeachInfo> buildQueryWrapper(TeachInfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TeachInfo> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getUserid() != null, TeachInfo::getUserid, bo.getUserid());
        lqw.eq(bo.getPositionid() != null, TeachInfo::getPositionid, bo.getPositionid());
        lqw.like(StringUtils.isNotBlank(bo.getInfo1()), TeachInfo::getInfo1, bo.getInfo1());
        lqw.like(StringUtils.isNotBlank(bo.getInfo2()), TeachInfo::getInfo2, bo.getInfo2());
        lqw.like(StringUtils.isNotBlank(bo.getInfo3()), TeachInfo::getInfo3, bo.getInfo3());
        lqw.eq(bo.getStatus() != null, TeachInfo::getStatus, bo.getStatus());
        lqw.like(StringUtils.isNotBlank(bo.getStandby1()), TeachInfo::getStandby1, bo.getStandby1());
        lqw.like(StringUtils.isNotBlank(bo.getStandby2()), TeachInfo::getStandby2, bo.getStandby2());
        lqw.between(params.get("beginCreateTime") != null && params.get("endCreateTime") != null,
                TeachInfo::getCreateTime, params.get("beginCreateTime"), params.get("endCreateTime"));
        lqw.orderByAsc(TeachInfo::getId);
        return lqw;
    }

    @Override
    public Integer insertByBo(TeachInfoBo bo) {
        TeachInfo add = MapstructUtils.convert(bo, TeachInfo.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return add.getId();
    }

    @Override
    public Boolean updateByBo(TeachInfoBo bo) {
        TeachInfo update = MapstructUtils.convert(bo, TeachInfo.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 教学信息实体
     */
    private void validEntityBeforeSave(TeachInfo entity) {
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
            List<TeachInfo> list = baseMapper.selectByIds(ids);
            if (list.size() != ids.size()) {
                throw new ServiceException("您没有删除权限!");
            }
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    @Override
    public Boolean saveBatch(List<TeachInfo> list) {
        return baseMapper.insertBatch(list);
    }
}
