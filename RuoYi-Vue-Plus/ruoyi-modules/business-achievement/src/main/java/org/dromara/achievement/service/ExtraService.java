package org.dromara.achievement.service;

import org.dromara.achievement.domain.vo.ExtraVo;
import org.dromara.achievement.domain.bo.ExtraBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 课外教学Service接口
 *
 * @author Lion Li
 * @date 2025-02-24
 */
public interface ExtraService {

    /**
     * 查询课外教学
     *
     * @param id 主键
     * @return 课外教学
     */
    ExtraVo queryById(Long id);

    /**
     * 分页查询课外教学列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 课外教学分页列表
     */
    TableDataInfo<ExtraVo> queryPageList(ExtraBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的课外教学列表
     *
     * @param bo 查询条件
     * @return 课外教学列表
     */
    List<ExtraVo> queryList(ExtraBo bo);

    /**
     * 批量查询课外教学列表
     *
     * @param ids id集合
     * @return 课外教学列表
     */
    List<ExtraVo> listDataByids(List<Long> ids);

    /**
     * 新增课外教学
     *
     * @param bo 课外教学
     * @return 是否新增成功
     */
    Boolean insertByBo(ExtraBo bo);

    /**
     * 修改课外教学
     *
     * @param bo 课外教学
     * @return 是否修改成功
     */
    Boolean updateByBo(ExtraBo bo);

    /**
     * 校验并批量删除课外教学信息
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
