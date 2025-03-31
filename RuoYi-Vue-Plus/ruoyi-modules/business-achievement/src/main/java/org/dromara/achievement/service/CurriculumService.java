package org.dromara.achievement.service;

import org.dromara.achievement.domain.bo.CurriculumBo;
import org.dromara.achievement.domain.vo.AwardVo;
import org.dromara.achievement.domain.vo.CurriculumVo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 课堂教学Service接口
 *
 * @author Lion Li
 * @date 2025-02-23
 */
public interface CurriculumService {

    /**
     * 查询课堂教学
     *
     * @param id 主键
     * @return 课堂教学
     */
    CurriculumVo queryById(Long id);

    /**
     * 分页查询课堂教学列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 课堂教学分页列表
     */
    TableDataInfo<CurriculumVo> queryPageList(CurriculumBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的课堂教学列表
     *
     * @param bo 查询条件
     * @return 课堂教学列表
     */
    List<CurriculumVo> queryList(CurriculumBo bo);

    /**
     * 批量查询
     *
     * @param ids 查询条件
     * @return 课堂教学列表
     */
    List<CurriculumVo> listDataByids(List<Long> ids);

    /**
     * 新增课堂教学
     *
     * @param bo 课堂教学
     * @return 是否新增成功
     */
    Boolean insertByBo(CurriculumBo bo);

    /**
     * 修改课堂教学
     *
     * @param bo 课堂教学
     * @return 是否修改成功
     */
    Boolean updateByBo(CurriculumBo bo);

    /**
     * 校验并批量删除课堂教学信息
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
