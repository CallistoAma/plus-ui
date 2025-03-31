package org.dromara.appointment.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.appointment.domain.TeachInfo;
import org.dromara.appointment.domain.bo.TeachInfoBo;
import org.dromara.appointment.domain.vo.TeachInfoVo;

import java.util.Collection;
import java.util.List;

/**
 * 教学信息 Service 接口
 *
 * @author
 * @date 2025-03-08
 */
public interface ITeachInfoService {

    /**
     * 查询单个教学信息
     *
     * @param id 教学信息 ID
     * @return 教学信息值对象
     */
    TeachInfoVo queryById(Integer id);

    /**
     * 分页查询教学信息列表
     *
     * @param bo       教学信息业务对象
     * @param pageQuery 分页查询对象
     * @return 分页后的教学信息值对象列表
     */
    TableDataInfo<TeachInfoVo> queryPageList(TeachInfoBo bo, PageQuery pageQuery);

    /**
     * 自定义分页查询教学信息列表
     *
     * @param bo       教学信息业务对象
     * @param pageQuery 分页查询对象
     * @return 分页后的教学信息值对象列表
     */
    TableDataInfo<TeachInfoVo> customPageList(TeachInfoBo bo, PageQuery pageQuery);

    /**
     * 查询教学信息列表
     *
     * @param bo 教学信息业务对象
     * @return 教学信息值对象列表
     */
    List<TeachInfoVo> queryList(TeachInfoBo bo);

    /**
     * 根据新增业务对象插入教学信息
     *
     * @param bo 教学信息新增业务对象
     * @return 是否插入成功
     */
    Integer insertByBo(TeachInfoBo bo);

    /**
     * 根据编辑业务对象修改教学信息
     *
     * @param bo 教学信息编辑业务对象
     * @return 是否修改成功
     */
    Boolean updateByBo(TeachInfoBo bo);

    /**
     * 校验并删除数据
     *
     * @param ids     主键集合
     * @param isValid 是否校验，true - 删除前校验，false - 不校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Integer> ids, Boolean isValid);

    /**
     * 批量保存教学信息
     *
     * @param list 教学信息实体列表
     * @return 是否保存成功
     */
    Boolean saveBatch(List<TeachInfo> list);
}
