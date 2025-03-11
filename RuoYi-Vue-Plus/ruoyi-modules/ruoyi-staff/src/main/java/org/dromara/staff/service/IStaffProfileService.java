package org.dromara.staff.service;

import org.dromara.staff.domain.vo.StaffProfileVo;
import org.dromara.staff.domain.bo.StaffProfileBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 教工卡信息Service接口
 *
 * @author YangRong Lan
 * @date 2025-03-08
 */
public interface IStaffProfileService {

    /**
     * 查询教工卡信息
     *
     * @param userId 主键
     * @return 教工卡信息
     */
    StaffProfileVo queryById(Long userId);

    /**
     * 分页查询教工卡信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 教工卡信息分页列表
     */
    TableDataInfo<StaffProfileVo> queryPageList(StaffProfileBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的教工卡信息列表
     *
     * @param bo 查询条件
     * @return 教工卡信息列表
     */
    List<StaffProfileVo> queryList(StaffProfileBo bo);

    /**
     * 新增教工卡信息
     *
     * @param bo 教工卡信息
     * @return 是否新增成功
     */
    Boolean insertByBo(StaffProfileBo bo);

    /**
     * 修改教工卡信息
     *
     * @param bo 教工卡信息
     * @return 是否修改成功
     */
    Boolean updateByBo(StaffProfileBo bo);

    /**
     * 校验并批量删除教工卡信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
