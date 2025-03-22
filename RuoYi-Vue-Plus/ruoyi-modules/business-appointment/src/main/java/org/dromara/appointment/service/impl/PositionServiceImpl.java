//package org.dromara.appointment.service.impl;
//
//
//import org.dromara.appointment.domain.Position;
//import org.dromara.appointment.domain.PositionQueryParam;
//import org.dromara.appointment.mapper.PositionMapper;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.dromara.appointment.service.IPositionService;
//import com.baomidou.mybatisplus.core.metadata.IPage;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//@Service
//public class PositionServiceImpl implements IPositionService {
//
//    @Autowired
//    private PositionMapper positionMapper;
//
//    @Override
//    public IPage<Position> selectPositionList(Page<Position> page, PositionQueryParam param) {
//        return positionMapper.selectPositionList(page, param);
//    }
//
//    @Override
//    public Position selectPositionById(Integer positionId) {
//        return positionMapper.selectPositionById(positionId);
//    }
//
//    @Override
//    public int insertPosition(Position position) {
//        return positionMapper.insertPosition(position);
//    }
//
//    @Override
//    public int updatePosition(Position position) {
//        return positionMapper.updatePosition(position);
//    }
//
//    @Override
//    public int deletePositionById(Integer positionId) {
//        return positionMapper.deletePositionById(positionId);
//    }
//}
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
import org.dromara.appointment.domain.Position;
import org.dromara.appointment.domain.bo.PositionBo;
import org.dromara.appointment.domain.vo.PositionVo;
import org.dromara.appointment.mapper.PositionMapper;
import org.dromara.appointment.service.IPositionService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 预约岗位Service业务层处理
 *
 * @author YourName
 * @date 2025-02-15
 */
@RequiredArgsConstructor
@Service
public class PositionServiceImpl implements IPositionService {

    private final PositionMapper baseMapper;

    @Override
    public PositionVo queryById(Integer positionId) {
        return baseMapper.selectVoById(positionId);
    }

    @Override
    public TableDataInfo<PositionVo> queryPageList(PositionBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<Position> lqw = buildQueryWrapper(bo);
        Page<PositionVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 自定义分页查询
     */
    @Override
    public TableDataInfo<PositionVo> customPageList(PositionBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<Position> lqw = buildQueryWrapper(bo);
        Page<PositionVo> result = baseMapper.customPageList(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public List<PositionVo> queryList(PositionBo bo) {
        return baseMapper.selectVoList(buildQueryWrapper(bo));
    }

    private LambdaQueryWrapper<Position> buildQueryWrapper(PositionBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<Position> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getUnitName()), Position::getUnitName, bo.getUnitName());
        lqw.like(StringUtils.isNotBlank(bo.getJobCategory()), Position::getJobCategory, bo.getJobCategory());
        lqw.like(StringUtils.isNotBlank(bo.getJobName()), Position::getJobName, bo.getJobName());
        lqw.like(StringUtils.isNotBlank(bo.getTalentProgram()), Position::getTalentProgram, bo.getTalentProgram());
        lqw.like(StringUtils.isNotBlank(bo.getDiscipline()), Position::getDiscipline, bo.getDiscipline());
        lqw.like(StringUtils.isNotBlank(bo.getContactPerson()), Position::getContactPerson, bo.getContactPerson());
        lqw.like(StringUtils.isNotBlank(bo.getContactInfo()), Position::getContactInfo, bo.getContactInfo());
        lqw.between(params.get("beginCreationTime") != null && params.get("endCreationTime") != null,
                Position::getCreationTime, params.get("beginCreationTime"), params.get("endCreationTime"));
        lqw.between(params.get("beginDeadline") != null && params.get("endDeadline") != null,
                Position::getDeadline, params.get("beginDeadline"), params.get("endDeadline"));
        lqw.orderByAsc(Position::getPositionId);
        return lqw;
    }

    @Override
    public Boolean insertByBo(PositionBo bo) {
        Position add = MapstructUtils.convert(bo, Position.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPositionId(add.getPositionId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(PositionBo bo) {
        Position update = MapstructUtils.convert(bo, Position.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(Position entity) {
        //TODO 做一些数据校验,如唯一约束
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Integer> positionIds, Boolean isValid) {
        if (isValid) {
            // 做一些业务上的校验,判断是否需要校验
            List<Position> list = baseMapper.selectByIds(positionIds);
            if (list.size() != positionIds.size()) {
                throw new ServiceException("您没有删除权限!");
            }
        }
        return baseMapper.deleteByIds(positionIds) > 0;
    }

    @Override
    public Boolean saveBatch(List<Position> list) {
        return baseMapper.insertBatch(list);
    }
}
