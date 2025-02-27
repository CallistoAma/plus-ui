package org.dromara.todolist.service;

import org.dromara.todolist.domain.vo.ToDoListAnnoVo;
import org.dromara.todolist.domain.bo.ToDoListAnnoBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 公告Service接口
 *
 * @author YangRong Lan
 * @date 2025-02-23
 */
public interface IToDoListAnnoService {

    /**
     * 查询公告
     *
     * @param id 主键
     * @return 公告
     */
    ToDoListAnnoVo queryById(Long id);

    /**
     * 分页查询公告列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 公告分页列表
     */
    TableDataInfo<ToDoListAnnoVo> queryPageList(ToDoListAnnoBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的公告列表
     *
     * @param bo 查询条件
     * @return 公告列表
     */
    List<ToDoListAnnoVo> queryList(ToDoListAnnoBo bo);

    /**
     * 新增公告
     *
     * @param bo 公告
     * @return 是否新增成功
     */
    Boolean insertByBo(ToDoListAnnoBo bo);

    /**
     * 修改公告
     *
     * @param bo 公告
     * @return 是否修改成功
     */
    Boolean updateByBo(ToDoListAnnoBo bo);

    /**
     * 校验并批量删除公告信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
