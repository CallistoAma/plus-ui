package org.dromara.appointment.service;

import org.dromara.common.core.domain.R;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.appointment.domain.AppointmentTable;
import org.dromara.appointment.domain.bo.AppointmentTableBo;
import org.dromara.appointment.domain.vo.AppointmentTableVo;

import java.util.Collection;
import java.util.List;

/**
 * 聘任表 Service 接口
 *
 * @author
 * @date 2025-03-24
 */
public interface IAppointmentTableService {
    /**
     * 查询单个聘任表信息
     *
     * @param appointmentId 聘任表 ID
     * @return 聘任表值对象
     */
    AppointmentTableVo queryById(Integer appointmentId);

    /**
     * 分页查询聘任表信息列表
     *
     * @param bo 聘任表业务对象
     * @param pageQuery 分页查询对象
     * @return 分页后的聘任表值对象列表
     */
    TableDataInfo<AppointmentTableVo> queryPageList(AppointmentTableBo bo, PageQuery pageQuery);
    TableDataInfo<AppointmentTableVo> queryPageListByPositionId(AppointmentTableBo bo, PageQuery pageQuery);

    /**
     * 自定义分页查询聘任表信息列表
     *
     * @param bo 聘任表业务对象
     * @param pageQuery 分页查询对象
     * @return 分页后的聘任表值对象列表
     */
    TableDataInfo<AppointmentTableVo> customPageList(AppointmentTableBo bo, PageQuery pageQuery);

    /**
     * 查询聘任表信息列表
     *
     * @param bo 聘任表业务对象
     * @return 聘任表值对象列表
     */
    List<AppointmentTableVo> queryList(AppointmentTableBo bo);

    /**
     * 根据新增业务对象插入聘任表信息
     *
     * @param bo 聘任表新增业务对象
     * @return 是否插入成功
     */
    Integer insertByBo(AppointmentTableBo bo);

    boolean checkInsertByBo(Integer positionId, Integer userid);

    /**
     * 根据编辑业务对象修改聘任表信息
     *
     * @param bo 聘任表编辑业务对象
     * @return 是否修改成功
     */
    Boolean updateByBo(AppointmentTableBo bo);

    /**
     * 校验并删除数据
     *
     * @param ids 主键集合
     * @param isValid 是否校验，true - 删除前校验，false - 不校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Integer> ids, Boolean isValid);

    Boolean deleteById(Integer id);

    /**
     * 批量保存聘任表信息
     *
     * @param list 聘任表实体列表
     * @return 是否保存成功
     */
    Boolean saveBatch(List<AppointmentTable> list);

    R applyInfo(String appointmentId);
}
