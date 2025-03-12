package org.dromara.todolist.service;

import org.dromara.todolist.domain.vo.TodolistAssistantProfessorRecruitVo;
import org.dromara.todolist.domain.bo.TodolistAssistantProfessorRecruitBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 助理教授聘任申请Service接口
 *
 * @author YangRong Lan
 * @date 2025-02-26
 */
public interface ITodolistAssistantProfessorRecruitService {

    /**
     * 查询助理教授聘任申请
     *
     * @param id 主键
     * @return 助理教授聘任申请
     */
    TodolistAssistantProfessorRecruitVo queryById(Long id);

    /**
     * 分页查询助理教授聘任申请列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 助理教授聘任申请分页列表
     */
    TableDataInfo<TodolistAssistantProfessorRecruitVo> queryPageList(TodolistAssistantProfessorRecruitBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的助理教授聘任申请列表
     *
     * @param bo 查询条件
     * @return 助理教授聘任申请列表
     */
    List<TodolistAssistantProfessorRecruitVo> queryList(TodolistAssistantProfessorRecruitBo bo);

    /**
     * 新增助理教授聘任申请
     *
     * @param bo 助理教授聘任申请
     * @return 是否新增成功
     */
    Boolean insertByBo(TodolistAssistantProfessorRecruitBo bo);

    /**
     * 修改助理教授聘任申请
     *
     * @param bo 助理教授聘任申请
     * @return 是否修改成功
     */
    Boolean updateByBo(TodolistAssistantProfessorRecruitBo bo);

    /**
     * 校验并批量删除助理教授聘任申请信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
