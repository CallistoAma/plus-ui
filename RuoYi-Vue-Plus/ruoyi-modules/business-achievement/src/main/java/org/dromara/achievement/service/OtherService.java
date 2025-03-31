package org.dromara.achievement.service;

import org.dromara.achievement.domain.vo.OtherVo;
import org.dromara.achievement.domain.bo.OtherBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 其他教学工作Service接口
 *
 * @author Lion Li
 * @date 2025-02-24
 */
public interface OtherService {

    /**
     * 查询其他教学工作
     *
     * @param id 主键
     * @return 其他教学工作
     */
    OtherVo queryById(Long id);

    /**
     * 分页查询其他教学工作列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 其他教学工作分页列表
     */
    TableDataInfo<OtherVo> queryPageList(OtherBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的其他教学工作列表
     *
     * @param bo 查询条件
     * @return 其他教学工作列表
     */
    List<OtherVo> queryList(OtherBo bo);

    /**
     * 批量查询其他教学工作列表
     *
     * @param ids id集合
     * @return 其他教学工作列表
     */
    List<OtherVo> listDataByids(List<Long> ids);

    /**
     * 新增其他教学工作
     *
     * @param bo 其他教学工作
     * @return 是否新增成功
     */
    Boolean insertByBo(OtherBo bo);

    /**
     * 修改其他教学工作
     *
     * @param bo 其他教学工作
     * @return 是否修改成功
     */
    Boolean updateByBo(OtherBo bo);

    /**
     * 校验并批量删除其他教学工作信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 校验并提交课堂教学信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否提交成功
     */
    Boolean submitByIds(Collection<Long> ids, Boolean isValid);


    /**
     * 审核不通过课堂教学信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否提交成功
     */
    Boolean auditFailByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 校验并审核通过课堂教学信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否提交成功
     */
    Boolean auditPassByIds(Collection<Long> ids, Boolean isValid);
}
