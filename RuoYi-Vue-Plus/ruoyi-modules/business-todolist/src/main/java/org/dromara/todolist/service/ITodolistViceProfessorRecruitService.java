package org.dromara.todolist.service;

import org.dromara.todolist.domain.vo.TodolistViceProfessorRecruitVo;
import org.dromara.todolist.domain.bo.TodolistViceProfessorRecruitBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 副教授聘任申请Service接口
 *
 * @author YangRong Lan
 * @date 2025-02-26
 */
public interface ITodolistViceProfessorRecruitService {

    /**
     * 查询副教授聘任申请
     *
     * @param id 主键
     * @return 副教授聘任申请
     */
    TodolistViceProfessorRecruitVo queryById(Long id);

    /**
     * 分页查询副教授聘任申请列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 副教授聘任申请分页列表
     */
    TableDataInfo<TodolistViceProfessorRecruitVo> queryPageList(TodolistViceProfessorRecruitBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的副教授聘任申请列表
     *
     * @param bo 查询条件
     * @return 副教授聘任申请列表
     */
    List<TodolistViceProfessorRecruitVo> queryList(TodolistViceProfessorRecruitBo bo);

    /**
     * 新增副教授聘任申请
     *
     * @param bo 副教授聘任申请
     * @return 是否新增成功
     */
    Boolean insertByBo(TodolistViceProfessorRecruitBo bo);

    /**
     * 修改副教授聘任申请
     *
     * @param bo 副教授聘任申请
     * @return 是否修改成功
     */
    Boolean updateByBo(TodolistViceProfessorRecruitBo bo);

    /**
     * 校验并批量删除副教授聘任申请信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
