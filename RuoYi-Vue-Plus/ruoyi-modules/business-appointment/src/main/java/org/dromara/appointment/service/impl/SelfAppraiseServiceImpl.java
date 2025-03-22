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
import org.dromara.appointment.domain.SelfAppraise;
import org.dromara.appointment.domain.bo.SelfAppraiseBo;
import org.dromara.appointment.domain.vo.SelfAppraiseVo;
import org.dromara.appointment.mapper.SelfAppraiseMapper;
import org.dromara.appointment.service.ISelfAppraiseService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 自我评估Service业务层处理
 *
 * @author
 * @date 2025-03-08
 */
@RequiredArgsConstructor
@Service
public class SelfAppraiseServiceImpl implements ISelfAppraiseService {

    private final SelfAppraiseMapper baseMapper;

    @Override
    public SelfAppraiseVo queryById(Integer id) {
        return baseMapper.selectVoById(id);
    }

    @Override
    public TableDataInfo<SelfAppraiseVo> queryPageList(SelfAppraiseBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SelfAppraise> lqw = buildQueryWrapper(bo);
        Page<SelfAppraiseVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public TableDataInfo<SelfAppraiseVo> customPageList(SelfAppraiseBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SelfAppraise> lqw = buildQueryWrapper(bo);
        Page<SelfAppraiseVo> result = baseMapper.customPageList(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public List<SelfAppraiseVo> queryList(SelfAppraiseBo bo) {
        return baseMapper.selectVoList(buildQueryWrapper(bo));
    }

    private LambdaQueryWrapper<SelfAppraise> buildQueryWrapper(SelfAppraiseBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SelfAppraise> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getUserid() != null, SelfAppraise::getUserid, bo.getUserid());
        lqw.eq(bo.getPositionid() != null, SelfAppraise::getPositionid, bo.getPositionid());
        lqw.like(StringUtils.isNotBlank(bo.getPoliticalAndEducation()), SelfAppraise::getPoliticalAndEducation, bo.getPoliticalAndEducation());
        lqw.like(StringUtils.isNotBlank(bo.getAcademicExpertise()), SelfAppraise::getAcademicExpertise, bo.getAcademicExpertise());
        lqw.like(StringUtils.isNotBlank(bo.getResearchPlan()), SelfAppraise::getResearchPlan, bo.getResearchPlan());
        lqw.like(StringUtils.isNotBlank(bo.getExpectedGoals()), SelfAppraise::getExpectedGoals, bo.getExpectedGoals());
        lqw.eq(bo.getStatus() != null, SelfAppraise::getStatus, bo.getStatus());
        lqw.like(StringUtils.isNotBlank(bo.getStandby1()), SelfAppraise::getStandby1, bo.getStandby1());

        // 处理日期范围查询（假设参数中有 beginCreateTime 和 endCreateTime 用于创建时间范围查询）
        lqw.between(params.get("beginCreateTime") != null && params.get("endCreateTime") != null,
                SelfAppraise::getCreateTime, params.get("beginCreateTime"), params.get("endCreateTime"));

        lqw.orderByAsc(SelfAppraise::getId);
        return lqw;
    }

    @Override
    public Boolean insertByBo(SelfAppraiseBo bo) {
        SelfAppraise add = MapstructUtils.convert(bo, SelfAppraise.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(SelfAppraiseBo bo) {
        SelfAppraise update = MapstructUtils.convert(bo, SelfAppraise.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(SelfAppraise entity) {
        // 可以在这里添加数据校验逻辑，例如唯一性检查等
        // 示例：如果 politicalAndEducation 字段不能为空
        if (StringUtils.isBlank(entity.getPoliticalAndEducation())) {
            throw new ServiceException("思想政治与师德师风情况不能为空");
        }
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Integer> ids, Boolean isValid) {
        if (isValid) {
            // 做一些业务上的校验，判断是否需要校验
            List<SelfAppraise> list = baseMapper.selectByIds(ids);
            if (list.size() != ids.size()) {
                throw new ServiceException("您没有删除权限!");
            }
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    @Override
    public Boolean saveBatch(List<SelfAppraise> list) {
        return baseMapper.insertBatch(list);
    }
}
