package org.dromara.appointment.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.appointment.domain.PersonInfo;
import org.dromara.appointment.domain.bo.PersonInfoBo;
import org.dromara.appointment.domain.vo.PersonInfoVo;

import java.util.Collection;
import java.util.List;

/**
 * 人员信息Service接口
 *
 * @author
 * @date 2025-03-06
 */
public interface IPersonInfoService {

    /**
     * 查询单个
     *
     * @return
     */
    PersonInfoVo queryById(Integer id);

    /**
     * 查询列表
     */
    TableDataInfo<PersonInfoVo> queryPageList(PersonInfoBo bo, PageQuery pageQuery);

    /**
     * 自定义分页查询
     */
    TableDataInfo<PersonInfoVo> customPageList(PersonInfoBo bo, PageQuery pageQuery);

    /**
     * 查询列表
     */
    List<PersonInfoVo> queryList(PersonInfoBo bo);

    /**
     * 根据新增业务对象插入人员信息
     *
     * @param bo 人员信息新增业务对象
     * @return
     */
    Integer insertByBo(PersonInfoBo bo);

    /**
     * 根据编辑业务对象修改人员信息
     *
     * @param bo 人员信息编辑业务对象
     * @return
     */
    Boolean updateByBo(PersonInfoBo bo);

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
    Boolean saveBatch(List<PersonInfo> list);
}
