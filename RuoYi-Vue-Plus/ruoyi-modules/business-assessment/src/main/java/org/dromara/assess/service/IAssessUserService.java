package org.dromara.assess.service;

import org.dromara.assess.domain.bo.AssessUserBo;
import org.dromara.assess.domain.vo.AssessUserVo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;

import java.util.Collection;
import java.util.List;

/**
 * 考核Service接口
 *
 * @author Lion Li
 * @date 2025-03-03
 */
public interface IAssessUserService {

    /**
     * 查询考核
     *
     * @param id 主键
     * @return 考核
     */
    AssessUserVo queryById(Long id);

    /**
     * 分页查询考核列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 考核分页列表
     */
    TableDataInfo<AssessUserVo> queryPageList(AssessUserBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的考核列表
     *
     * @param bo 查询条件
     * @return 考核列表
     */
    List<AssessUserVo> queryList(AssessUserBo bo);

    /**
     * 新增考核
     *
     * @param bo 考核
     * @return 是否新增成功
     */
    Boolean insertByBo(AssessUserBo bo);

    /**
     * 修改考核
     *
     * @param bo 考核
     * @return 是否修改成功
     */
    Boolean updateByBo(AssessUserBo bo);

    /**
     * 校验并批量删除考核信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

}
