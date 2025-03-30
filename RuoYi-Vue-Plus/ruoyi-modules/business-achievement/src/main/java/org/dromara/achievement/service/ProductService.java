package org.dromara.achievement.service;

import org.dromara.achievement.domain.vo.OtherVo;
import org.dromara.achievement.domain.vo.ProductVo;
import org.dromara.achievement.domain.bo.ProductBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 教学成果Service接口
 *
 * @author Lion Li
 * @date 2025-02-24
 */
public interface ProductService {

    /**
     * 查询教学成果
     *
     * @param id 主键
     * @return 教学成果
     */
    ProductVo queryById(Long id);

    /**
     * 分页查询教学成果列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 教学成果分页列表
     */
    TableDataInfo<ProductVo> queryPageList(ProductBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的教学成果列表
     *
     * @param bo 查询条件
     * @return 教学成果列表
     */
    List<ProductVo> queryList(ProductBo bo);

    /**
     * 批量查询其他教学工作列表
     *
     * @param ids id集合
     * @return 其他教学工作列表
     */
    List<ProductVo> listDataByids(List<Long> ids);

    /**
     * 新增教学成果
     *
     * @param bo 教学成果
     * @return 是否新增成功
     */
    Boolean insertByBo(ProductBo bo);

    /**
     * 修改教学成果
     *
     * @param bo 教学成果
     * @return 是否修改成功
     */
    Boolean updateByBo(ProductBo bo);

    /**
     * 校验并批量删除教学成果信息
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
