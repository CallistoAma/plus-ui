package org.dromara.assess.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.tree.Tree;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.dromara.assess.domain.AssessDetail;
import org.dromara.assess.domain.vo.AssessUserInfoVo;
import org.dromara.assess.enums.AssessFormStatus;
import org.dromara.assess.mapper.AssessDetailMapper;
import org.dromara.common.core.constant.UserConstants;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.core.utils.TreeBuildUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.system.domain.SysDept;
import org.dromara.system.domain.bo.SysDeptBo;
import org.dromara.system.domain.vo.SysDeptVo;
import org.springframework.stereotype.Service;
import org.dromara.assess.domain.bo.AssessTableBo;
import org.dromara.assess.domain.vo.AssessTableVo;
import org.dromara.assess.domain.AssessTable;
import org.dromara.assess.mapper.AssessTableMapper;
import org.dromara.assess.service.IAssessTableService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 考核Service业务层处理
 *
 * @author Lion Li
 * @date 2025-03-03
 */
@RequiredArgsConstructor
@Service
public class AssessTableServiceImpl implements IAssessTableService {

    private final AssessTableMapper baseMapper;
    private final AssessDetailMapper detailMapper;
    /**
     * 查询考核
     *
     * @param id 主键
     * @return 考核
     */
    @Override
    public AssessTableVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询考核列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 考核分页列表
     */
    @Override
    public TableDataInfo<AssessTableVo> queryPageList(AssessTableBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<AssessTable> lqw = buildQueryWrapper(bo);
        Page<AssessTableVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的考核列表
     *
     * @param bo 查询条件
     * @return 考核列表
     */
    @Override
    public List<AssessTableVo> queryList(AssessTableBo bo) {
        LambdaQueryWrapper<AssessTable> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<AssessTable> buildQueryWrapper(AssessTableBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<AssessTable> lqw = Wrappers.lambdaQuery();
        lqw.like(bo.getAssessName() != null, AssessTable::getAssessName, bo.getAssessName());
        lqw.eq(bo.getAssessState() != null, AssessTable::getAssessState, bo.getAssessState());
        lqw.eq(bo.getStartDate() != null, AssessTable::getStartDate, bo.getStartDate());
        lqw.eq(bo.getEndDate() != null, AssessTable::getEndDate, bo.getEndDate());
        return lqw;
    }

    /**
     * 新增考核
     *
     * @param bo 考核
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(AssessTableBo bo) {
        AssessTable add = MapstructUtils.convert(bo, AssessTable.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改考核
     *
     * @param bo 考核
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(AssessTableBo bo) {
        AssessTable update = MapstructUtils.convert(bo, AssessTable.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(AssessTable entity){
        //TODO 做一些数据校验,如唯一约束
        LambdaQueryWrapper<AssessTable> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(entity.getAssessName()), AssessTable::getAssessName, entity.getAssessName());
        if(!baseMapper.selectList(lqw).isEmpty()){
            throw new ServiceException("该考核已存在");
        }
    }
//
//    /**
//     * 保存前的数据校验
//     */
//    private void validDetailBeforeSave(AssessDetail entity){
//        //TODO 做一些数据校验,如唯一约束
//        LambdaQueryWrapper<AssessDetail> lqw = Wrappers.lambdaQuery();
//        lqw.eq(entity.getAssessId() != null, AssessDetail::getAssessId, entity.getAssessId());
//        lqw.eq(entity.getUserId() != null, AssessDetail::getUserId, entity.getUserId());
//        if(!detailMapper.selectList(lqw).isEmpty()){
//            throw new ServiceException("该用户考核已存在");
//        }
//    }

    /**
     * 校验并批量删除考核信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    /**
     * 当前考核选择发布用户
     *
     * @param userIds     待发布的用户集合
     * @param assessId     当前考核
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean issueAssessByIds(Collection<Long> userIds, Long assessId, Boolean isValid) {
        if(isValid){
        }
        //每个考核发布多个用户
        List<AssessDetail> adds = new ArrayList<>();
        for(Long userId : userIds){
            AssessDetail detail = new AssessDetail();
            detail.setAssessId(assessId);
            detail.setUserId(userId);
            adds.add(detail);
        }
        baseMapper.update(null, new LambdaUpdateWrapper<AssessTable>()
            .set(AssessTable::getAssessState, 1) // 需要修改的字段
            .eq(AssessTable::getId, assessId)) ;
        return detailMapper.insertBatch(adds) ;
    }

    /**
     * 查询考核树结构信息
     *
     * @param bo 考核信息
     * @return 考核树信息集合
     */
    @Override
    public List<Tree<Long>> selectAssessTreeList(AssessTableBo bo) {
        // 只查询未禁用部门
        bo.setAssessState(AssessFormStatus.PUBLISHED.getStatusNum());
        LambdaQueryWrapper<AssessTable> lqw = buildQueryWrapper(bo);
        List<AssessTable> assess = baseMapper.selectAssessList(lqw);
        return buildAssessTreeSelect(assess);
    }

    /**
     * 构建前端所需要下拉树结构
     *
     * @param assess 考核列表
     * @return 下拉树结构列表
     */
    @Override public List<Tree<Long>> buildAssessTreeSelect(List<AssessTable> assess)
    {
        if (CollUtil.isEmpty(assess)) {
            return CollUtil.newArrayList();
        }
        return TreeBuildUtils.build(assess, (oneAssess, tree) ->
            tree.setId(oneAssess.getId())
                .setName(oneAssess.getAssessName()));
    }
}
