package org.dromara.todolist.service;

import org.dromara.todolist.domain.vo.TodolistProfessorDetailVo;
import org.dromara.todolist.domain.bo.TodolistProfessorDetailBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 教授聘任详细信息Service接口
 *
 * @author YangRong Lan
 * @date 2025-02-26
 */
public interface ITodolistProfessorDetailService {

    /**
     * 查询教授聘任详细信息
     *
     * @param id 主键
     * @return 教授聘任详细信息
     */
    TodolistProfessorDetailVo queryById(Long id);

    /**
     * 分页查询教授聘任详细信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 教授聘任详细信息分页列表
     */
    TableDataInfo<TodolistProfessorDetailVo> queryPageList(TodolistProfessorDetailBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的教授聘任详细信息列表
     *
     * @param bo 查询条件
     * @return 教授聘任详细信息列表
     */
    List<TodolistProfessorDetailVo> queryList(TodolistProfessorDetailBo bo);

    /**
     * 新增教授聘任详细信息
     *
     * @param bo 教授聘任详细信息
     * @return 是否新增成功
     */
    Boolean insertByBo(TodolistProfessorDetailBo bo);

    /**
     * 修改教授聘任详细信息
     *
     * @param bo 教授聘任详细信息
     * @return 是否修改成功
     */
    Boolean updateByBo(TodolistProfessorDetailBo bo);

    /**
     * 校验并批量删除教授聘任详细信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
