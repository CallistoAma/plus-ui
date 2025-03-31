package org.dromara.appointment.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.appointment.domain.SelfAppraise;
import org.dromara.appointment.domain.bo.SelfAppraiseBo;
import org.dromara.appointment.domain.vo.SelfAppraiseVo;

import java.util.Collection;
import java.util.List;

/**
 * 自我评估Service接口
 *
 * @author
 * @date 2025-03-08
 */
public interface ISelfAppraiseService {

    /**
     * 查询单个
     *
     * @return
     */
    SelfAppraiseVo queryById(Integer id);

    /**
     * 查询列表
     */
    TableDataInfo<SelfAppraiseVo> queryPageList(SelfAppraiseBo bo, PageQuery pageQuery);

    /**
     * 自定义分页查询
     */
    TableDataInfo<SelfAppraiseVo> customPageList(SelfAppraiseBo bo, PageQuery pageQuery);

    /**
     * 查询列表
     */
    List<SelfAppraiseVo> queryList(SelfAppraiseBo bo);

    /**
     * 根据新增业务对象插入自我评估
     *
     * @param bo 自我评估新增业务对象
     * @return
     */
    Integer insertByBo(SelfAppraiseBo bo);

    /**
     * 根据编辑业务对象修改自我评估
     *
     * @param bo 自我评估编辑业务对象
     * @return
     */
    Boolean updateByBo(SelfAppraiseBo bo);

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
    Boolean saveBatch(List<SelfAppraise> list);
}
