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
import org.dromara.appointment.domain.Promise;
import org.dromara.appointment.domain.bo.PromiseBo;
import org.dromara.appointment.domain.vo.PromiseVo;
import org.dromara.appointment.mapper.PromiseMapper;
import org.dromara.appointment.service.IPromiseService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 申请承诺Service业务层处理
 *
 * @author
 * @date 2025-03-08
 */
@RequiredArgsConstructor
@Service
public class PromiseServiceImpl implements IPromiseService {

    private final PromiseMapper baseMapper;

    @Override
    public PromiseVo queryById(Integer id) {
        return baseMapper.selectVoById(id);
    }

    @Override
    public TableDataInfo<PromiseVo> queryPageList(PromiseBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<Promise> lqw = buildQueryWrapper(bo);
        Page<PromiseVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public TableDataInfo<PromiseVo> customPageList(PromiseBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<Promise> lqw = buildQueryWrapper(bo);
        Page<PromiseVo> result = baseMapper.customPageList(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public List<PromiseVo> queryList(PromiseBo bo) {
        return baseMapper.selectVoList(buildQueryWrapper(bo));
    }

    private LambdaQueryWrapper<Promise> buildQueryWrapper(PromiseBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<Promise> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getUserid() != null, Promise::getUserid, bo.getUserid());
        lqw.eq(bo.getPositionid() != null, Promise::getPositionid, bo.getPositionid());
        lqw.like(StringUtils.isNotBlank(bo.getApplicant()), Promise::getApplicant, bo.getApplicant());
        lqw.like(StringUtils.isNotBlank(bo.getAppliedTitle()), Promise::getAppliedTitle, bo.getAppliedTitle());
        lqw.like(StringUtils.isNotBlank(bo.getAppliedSubject()), Promise::getAppliedSubject, bo.getAppliedSubject());
        lqw.eq(bo.getCanAcceptLowerTitle() != null, Promise::getCanAcceptLowerTitle, bo.getCanAcceptLowerTitle());
        lqw.like(StringUtils.isNotBlank(bo.getApplicantSignature()), Promise::getApplicantSignature, bo.getApplicantSignature());
        lqw.between(params.get("beginApplicationDate") != null && params.get("endApplicationDate") != null,
                Promise::getApplicationDate, params.get("beginApplicationDate"), params.get("endApplicationDate"));
        lqw.eq(bo.getStatus() != null, Promise::getStatus, bo.getStatus());
        lqw.like(StringUtils.isNotBlank(bo.getStandby1()), Promise::getStandby1, bo.getStandby1());
        lqw.like(StringUtils.isNotBlank(bo.getStandby2()), Promise::getStandby2, bo.getStandby2());
        lqw.orderByAsc(Promise::getId);
        return lqw;
    }

    @Override
    public Integer insertByBo(PromiseBo bo) {
        Promise add = MapstructUtils.convert(bo, Promise.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return add.getId();
    }

    @Override
    public Boolean updateByBo(PromiseBo bo) {
        Promise update = MapstructUtils.convert(bo, Promise.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(Promise entity) {
//        if (StringUtils.isBlank(entity.getApplicant())) {
//            throw new ServiceException("申请人姓名不能为空");
//        }
//        if (StringUtils.isBlank(entity.getAppliedTitle())) {
//            throw new ServiceException("申请的职称不能为空");
//        }
//        if (StringUtils.isBlank(entity.getAppliedSubject())) {
//            throw new ServiceException("申请的学科不能为空");
//        }
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Integer> ids, Boolean isValid) {
        if (isValid) {
            List<Promise> list = baseMapper.selectByIds(ids);
            if (list.size() != ids.size()) {
                throw new ServiceException("您没有删除权限!");
            }
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    @Override
    public Boolean saveBatch(List<Promise> list) {
        return baseMapper.insertBatch(list);
    }
}
