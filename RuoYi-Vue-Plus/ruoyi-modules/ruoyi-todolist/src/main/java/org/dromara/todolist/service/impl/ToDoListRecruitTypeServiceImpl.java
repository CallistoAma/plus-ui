package org.dromara.todolist.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.dromara.todolist.domain.bo.ToDoListRecruitTypeBo;
import org.dromara.todolist.domain.vo.ToDoListRecruitTypeVo;
import org.dromara.todolist.domain.ToDoListRecruitType;
import org.dromara.todolist.mapper.ToDoListRecruitTypeMapper;
import org.dromara.todolist.service.IToDoListRecruitTypeService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 聘任类型Service业务层处理
 *
 * @author YangRong Lan
 * @date 2025-02-24
 */
@RequiredArgsConstructor
@Service
public class ToDoListRecruitTypeServiceImpl implements IToDoListRecruitTypeService {

    private final ToDoListRecruitTypeMapper baseMapper;

    /**
     * 查询聘任类型
     *
     * @param id 主键
     * @return 聘任类型
     */
    @Override
    public ToDoListRecruitTypeVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询聘任类型列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 聘任类型分页列表
     */
    @Override
    public TableDataInfo<ToDoListRecruitTypeVo> queryPageList(ToDoListRecruitTypeBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ToDoListRecruitType> lqw = buildQueryWrapper(bo);
        Page<ToDoListRecruitTypeVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的聘任类型列表
     *
     * @param bo 查询条件
     * @return 聘任类型列表
     */
    @Override
    public List<ToDoListRecruitTypeVo> queryList(ToDoListRecruitTypeBo bo) {
        LambdaQueryWrapper<ToDoListRecruitType> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ToDoListRecruitType> buildQueryWrapper(ToDoListRecruitTypeBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ToDoListRecruitType> lqw = Wrappers.lambdaQuery();
        return lqw;
    }

    /**
     * 新增聘任类型
     *
     * @param bo 聘任类型
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(ToDoListRecruitTypeBo bo) {
        ToDoListRecruitType add = MapstructUtils.convert(bo, ToDoListRecruitType.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改聘任类型
     *
     * @param bo 聘任类型
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(ToDoListRecruitTypeBo bo) {
        ToDoListRecruitType update = MapstructUtils.convert(bo, ToDoListRecruitType.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ToDoListRecruitType entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除聘任类型信息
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
