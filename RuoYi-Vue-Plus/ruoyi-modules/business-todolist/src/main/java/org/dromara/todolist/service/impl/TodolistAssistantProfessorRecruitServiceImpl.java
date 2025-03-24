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
import org.dromara.todolist.domain.bo.TodolistAssistantProfessorRecruitBo;
import org.dromara.todolist.domain.vo.TodolistAssistantProfessorRecruitVo;
import org.dromara.todolist.domain.TodolistAssistantProfessorRecruit;
import org.dromara.todolist.mapper.TodolistAssistantProfessorRecruitMapper;
import org.dromara.todolist.service.ITodolistAssistantProfessorRecruitService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 助理教授聘任申请Service业务层处理
 *
 * @author YangRong Lan
 * @date 2025-02-26
 */
@RequiredArgsConstructor
@Service
public class TodolistAssistantProfessorRecruitServiceImpl implements ITodolistAssistantProfessorRecruitService {

    private final TodolistAssistantProfessorRecruitMapper baseMapper;

    /**
     * 查询助理教授聘任申请
     *
     * @param id 主键
     * @return 助理教授聘任申请
     */
    @Override
    public TodolistAssistantProfessorRecruitVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询助理教授聘任申请列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 助理教授聘任申请分页列表
     */
    @Override
    public TableDataInfo<TodolistAssistantProfessorRecruitVo> queryPageList(TodolistAssistantProfessorRecruitBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TodolistAssistantProfessorRecruit> lqw = buildQueryWrapper(bo);
        Page<TodolistAssistantProfessorRecruitVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的助理教授聘任申请列表
     *
     * @param bo 查询条件
     * @return 助理教授聘任申请列表
     */
    @Override
    public List<TodolistAssistantProfessorRecruitVo> queryList(TodolistAssistantProfessorRecruitBo bo) {
        LambdaQueryWrapper<TodolistAssistantProfessorRecruit> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<TodolistAssistantProfessorRecruit> buildQueryWrapper(TodolistAssistantProfessorRecruitBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TodolistAssistantProfessorRecruit> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getName()), TodolistAssistantProfessorRecruit::getName, bo.getName());
        lqw.like(StringUtils.isNotBlank(bo.getRecruitType()), TodolistAssistantProfessorRecruit::getRecruitType, bo.getRecruitType());
        lqw.eq(StringUtils.isNotBlank(bo.getFlowStatus()), TodolistAssistantProfessorRecruit::getFlowStatus, bo.getFlowStatus());
        lqw.between(params.get("beginCreateTime") != null && params.get("endCreateTime") != null,
            TodolistAssistantProfessorRecruit::getCreateTime ,params.get("beginCreateTime"), params.get("endCreateTime"));
        return lqw;
    }

    /**
     * 新增助理教授聘任申请
     *
     * @param bo 助理教授聘任申请
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(TodolistAssistantProfessorRecruitBo bo) {
        TodolistAssistantProfessorRecruit add = MapstructUtils.convert(bo, TodolistAssistantProfessorRecruit.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改助理教授聘任申请
     *
     * @param bo 助理教授聘任申请
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(TodolistAssistantProfessorRecruitBo bo) {
        TodolistAssistantProfessorRecruit update = MapstructUtils.convert(bo, TodolistAssistantProfessorRecruit.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TodolistAssistantProfessorRecruit entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除助理教授聘任申请信息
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
