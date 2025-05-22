package org.dromara.achievement.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.achievement.domain.dto.SocialPositionDto;
import org.dromara.achievement.domain.po.SocialPositionPo;
import org.dromara.achievement.domain.vo.SocialPositionVo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;

import java.util.List;
import java.util.Map;

/**
 * 社会任职服务接口
 * 包括学会任职和期刊任职
 *
 * @author Randy
 * @since 2024-11-16
 */
public interface ISocialPositionService extends IService<SocialPositionPo> {

    /**
     * 分页查询社会任职列表
     *
     * @param dto 查询条件
     * @param pageQuery 分页参数
     * @return 表格数据
     */
    TableDataInfo<SocialPositionVo> queryPageList(SocialPositionDto dto, PageQuery pageQuery);

    /**
     * 根据 ID 查询社会任职详情
     *
     * @param id 数据ID
     * @return 社会任职详情
     */
    SocialPositionVo queryById(Long id);

    /**
     * 更新社会任职信息
     *
     * @param dto 更新的数据
     * @return 是否成功
     */
    boolean updateSocialPosition(SocialPositionDto dto);

    /**
     * 新增社会任职
     *
     * @param dto 新增的数据
     * @return 数据ID
     */
    Map<String, Long> add(SocialPositionDto dto);

    List<SocialPositionVo> queryList(SocialPositionDto dto);

    boolean deleteByIds(List<Long> ids);

}
