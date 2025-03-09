package org.dromara.todolist.service;

import org.dromara.todolist.domain.vo.ToDoListRecruitTypeVo;
import org.dromara.todolist.domain.bo.ToDoListRecruitTypeBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 聘任类型Service接口
 *
 * @author YangRong Lan
 * @date 2025-02-24
 */
public interface IToDoListRecruitTypeService {

    /**
     * 查询聘任类型
     *
     * @param id 主键
     * @return 聘任类型
     */
    ToDoListRecruitTypeVo queryById(Long id);

    /**
     * 分页查询聘任类型列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 聘任类型分页列表
     */
    TableDataInfo<ToDoListRecruitTypeVo> queryPageList(ToDoListRecruitTypeBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的聘任类型列表
     *
     * @param bo 查询条件
     * @return 聘任类型列表
     */
    List<ToDoListRecruitTypeVo> queryList(ToDoListRecruitTypeBo bo);

    /**
     * 新增聘任类型
     *
     * @param bo 聘任类型
     * @return 是否新增成功
     */
    Boolean insertByBo(ToDoListRecruitTypeBo bo);

    /**
     * 修改聘任类型
     *
     * @param bo 聘任类型
     * @return 是否修改成功
     */
    Boolean updateByBo(ToDoListRecruitTypeBo bo);

    /**
     * 校验并批量删除聘任类型信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
