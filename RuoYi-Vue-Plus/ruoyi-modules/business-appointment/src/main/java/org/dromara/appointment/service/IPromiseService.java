package org.dromara.appointment.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.appointment.domain.Promise;
import org.dromara.appointment.domain.bo.PromiseBo;
import org.dromara.appointment.domain.vo.PromiseVo;

import java.util.Collection;
import java.util.List;

/**
 * 申请承诺Service接口
 *
 * @author
 * @date 2025-03-08
 */
public interface IPromiseService {

    /**
     * 查询单个
     *
     * @return
     */
    PromiseVo queryById(Integer id);

    /**
     * 查询列表
     */
    TableDataInfo<PromiseVo> queryPageList(PromiseBo bo, PageQuery pageQuery);

    /**
     * 自定义分页查询
     */
    TableDataInfo<PromiseVo> customPageList(PromiseBo bo, PageQuery pageQuery);

    /**
     * 查询列表
     */
    List<PromiseVo> queryList(PromiseBo bo);

    /**
     * 根据新增业务对象插入申请承诺
     *
     * @param bo 申请承诺新增业务对象
     * @return
     */
    Integer insertByBo(PromiseBo bo);

    /**
     * 根据编辑业务对象修改申请承诺
     *
     * @param bo 申请承诺编辑业务对象
     * @return
     */
    Boolean updateByBo(PromiseBo bo);

    /**
     * 校验并删除数据
     *
     * @param ids 主键集合
     * @param isValid 是否校验,true-删除前校验,false-不校验
     * @return
     */
    Boolean deleteWithValidByIds(Collection<Integer> ids, Boolean isValid);

    /**
     * 批量保存
     */
    Boolean saveBatch(List<Promise> list);
}
