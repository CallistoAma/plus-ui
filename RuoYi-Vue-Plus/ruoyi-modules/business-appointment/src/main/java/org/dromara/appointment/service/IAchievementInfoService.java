package org.dromara.appointment.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.appointment.domain.AchievementInfo;
import org.dromara.appointment.domain.bo.AchievementInfoBo;
import org.dromara.appointment.domain.vo.AchievementInfoVo;

import java.util.Collection;
import java.util.List;

/**
 * 业绩成果 Service 接口
 *
 * @author
 * @date 2025-03-08
 */
public interface IAchievementInfoService {

    /**
     * 查询单个
     *
     * @param id 业绩成果 ID
     * @return 业绩成果值对象
     */
    AchievementInfoVo queryById(Integer id);

    /**
     * 查询列表
     *
     * @param bo       业绩成果业务对象
     * @param pageQuery 分页查询对象
     * @return 分页后的业绩成果值对象列表
     */
    TableDataInfo<AchievementInfoVo> queryPageList(AchievementInfoBo bo, PageQuery pageQuery);

    /**
     * 自定义分页查询
     *
     * @param bo       业绩成果业务对象
     * @param pageQuery 分页查询对象
     * @return 分页后的业绩成果值对象列表
     */
    TableDataInfo<AchievementInfoVo> customPageList(AchievementInfoBo bo, PageQuery pageQuery);

    /**
     * 查询列表
     *
     * @param bo 业绩成果业务对象
     * @return 业绩成果值对象列表
     */
    List<AchievementInfoVo> queryList(AchievementInfoBo bo);

    /**
     * 根据新增业务对象插入业绩成果
     *
     * @param bo 业绩成果新增业务对象
     * @return 是否插入成功
     */
    Boolean insertByBo(AchievementInfoBo bo);

    /**
     * 根据编辑业务对象修改业绩成果
     *
     * @param bo 业绩成果编辑业务对象
     * @return 是否修改成功
     */
    Boolean updateByBo(AchievementInfoBo bo);

    /**
     * 校验并删除数据
     *
     * @param ids     主键集合
     * @param isValid 是否校验，true - 删除前校验，false - 不校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Integer> ids, Boolean isValid);

    /**
     * 批量保存
     *
     * @param list 业绩成果实体列表
     * @return 是否保存成功
     */
    Boolean saveBatch(List<AchievementInfo> list);
}
