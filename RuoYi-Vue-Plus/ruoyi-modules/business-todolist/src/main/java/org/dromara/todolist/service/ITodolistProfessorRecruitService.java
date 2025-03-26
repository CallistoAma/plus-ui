package org.dromara.todolist.service;

import org.dromara.todolist.domain.vo.TodolistProfessorRecruitVo;
import org.dromara.todolist.domain.bo.TodolistProfessorRecruitBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 教授聘任申请Service接口
 *
 * @author YangRong Lan
 * @date 2025-02-24
 */
public interface ITodolistProfessorRecruitService {

    /**
     * 查询教授聘任申请
     *
     * @param id 主键
     * @return 教授聘任申请
     */
    TodolistProfessorRecruitVo queryById(Long id);

    /**
     * 分页查询教授聘任申请列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 教授聘任申请分页列表
     */
    TableDataInfo<TodolistProfessorRecruitVo> queryPageList(TodolistProfessorRecruitBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的教授聘任申请列表
     *
     * @param bo 查询条件
     * @return 教授聘任申请列表
     */
    List<TodolistProfessorRecruitVo> queryList(TodolistProfessorRecruitBo bo);

    /**
     * 新增教授聘任申请
     *
     * @param bo 教授聘任申请
     * @return 是否新增成功
     */
    Boolean insertByBo(TodolistProfessorRecruitBo bo);

    /**
     * 修改教授聘任申请
     *
     * @param bo 教授聘任申请
     * @return 是否修改成功
     */
    Boolean updateByBo(TodolistProfessorRecruitBo bo);

    /**
     * 校验并批量删除教授聘任申请信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
