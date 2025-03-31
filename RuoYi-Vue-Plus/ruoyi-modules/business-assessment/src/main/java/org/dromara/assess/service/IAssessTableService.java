package org.dromara.assess.service;

import cn.hutool.core.lang.tree.Tree;
import org.dromara.assess.domain.AssessTable;
import org.dromara.assess.domain.vo.AssessTableVo;
import org.dromara.assess.domain.bo.AssessTableBo;
import org.dromara.assess.domain.vo.AssessUserInfoVo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.system.domain.bo.SysDeptBo;

import java.util.Collection;
import java.util.List;

/**
 * 考核Service接口
 *
 * @author
 * @date 2025-03-03
 */
public interface IAssessTableService {

    /**
     * 查询考核
     *
     * @param id 主键
     * @return 考核
     */
    AssessTableVo queryById(Long id);

    /**
     * 分页查询考核列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 考核分页列表
     */
    TableDataInfo<AssessTableVo> queryPageList(AssessTableBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的考核列表
     *
     * @param bo 查询条件
     * @return 考核列表
     */
    List<AssessTableVo> queryList(AssessTableBo bo);

    /**
     * 新增考核
     *
     * @param bo 考核
     * @return 是否新增成功
     */
    Boolean insertByBo(AssessTableBo bo);

    /**
     * 修改考核
     *
     * @param bo 考核
     * @return 是否修改成功
     */
    Boolean updateByBo(AssessTableBo bo);

    /**
     * 校验并批量删除考核信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 校验并发布考核
     *
     * @param userIds     待发布的用户集合
     * @param assessId     该次考核
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    public Boolean issueAssessByIds(Collection<Long> userIds, Long assessId, Boolean isValid);

    /**
     * 查询考核树结构信息
     *
     * @param assess 考核信息
     * @return 考核树信息集合
     */
    List<Tree<Long>> selectAssessTreeList(AssessTableBo assess);

    /**
     * 构建考核树结构
     *
     * @param assess
     * @return 考核树信息集合
     */
    public List<Tree<Long>> buildAssessTreeSelect(List<AssessTable> assess);
}
