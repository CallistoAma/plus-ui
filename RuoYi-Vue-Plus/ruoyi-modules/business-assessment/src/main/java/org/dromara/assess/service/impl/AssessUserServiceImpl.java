package org.dromara.assess.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.dromara.assess.domain.AssessUser;
import org.dromara.assess.domain.bo.AssessUserBo;
import org.dromara.assess.domain.vo.AssessUserVo;
import org.dromara.assess.mapper.AssessUserMapper;
import org.dromara.assess.service.IAssessUserService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 用户考核Service业务层处理
 *
 * @author Lion Li
 * @date 2025-03-03
 */
@RequiredArgsConstructor
@Service
public class AssessUserServiceImpl implements IAssessUserService {

    private final AssessUserMapper baseMapper;

    /**
     * 查询用户考核
     *
     * @param id 主键
     * @return 考核
     */
    @Override
    public AssessUserVo queryById(Long id){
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
    public TableDataInfo<AssessUserVo> queryPageList(AssessUserBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<AssessUser> lqw = buildQueryWrapper(bo);
        Page<AssessUserVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的考核列表
     *
     * @param bo 查询条件
     * @return 考核列表
     */
    @Override
    public List<AssessUserVo> queryList(AssessUserBo bo) {
        LambdaQueryWrapper<AssessUser> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<AssessUser> buildQueryWrapper(AssessUserBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<AssessUser> lqw = Wrappers.lambdaQuery();
        return lqw;
    }

    /**
     * 新增考核
     *
     * @param bo 考核
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(AssessUserBo bo) {
        AssessUser add = MapstructUtils.convert(bo, AssessUser.class);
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
    public Boolean updateByBo(AssessUserBo bo) {
        AssessUser update = MapstructUtils.convert(bo, AssessUser.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(AssessUser entity){
        //TODO 做一些数据校验,如唯一约束
    }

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

}
