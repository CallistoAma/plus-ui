package org.dromara.output.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.output.domain.OutputPo;
import org.dromara.output.dto.ListAchDto;
import org.dromara.output.dto.ListBusinessAchDto;
import org.dromara.output.dto.ListBusinessDto;
import org.dromara.output.vo.AchBusinessVo;
import org.dromara.output.vo.AchVo;

import java.util.List;
import java.util.Map;

/**
 * @author Xing
 */
public interface IOutputService extends IService<OutputPo> {

    /**
     * 获取审核通过的成果数据
     * @param listAchDto
     * @return
     */
    List<AchVo> listAch(ListAchDto listAchDto);

    /**
     * 绑定成果
     * @param businessModule 业务模块
     * @param businessId     业务id
     * @param userId         用户id
     * @param achType        成果类型
     * @param originalId     成果id
     * @return
     */
    Long bind(Integer businessModule, Long businessId, Long userId,
              Integer achType, Long originalId);

    /**
     * 获取成果关联的业务
     * @param listBusinessDto
     * @return
     */
    List<AchBusinessVo> listBusiness(ListBusinessDto listBusinessDto);

    /**
     * 获取业务对象绑定各类成果的统计数
     * @param userId
     * @param businessModule
     * @param businessId
     * @return
     */
    Map<String, Integer> getOutputCountMapByUserId(Long userId, Integer businessModule, Long businessId);

    /**
     * 获取业务对象绑定各类成果
     * @param listBusinessAchDto
     * @param pageQuery
     * @return
     */
    IPage<Object> listBusinessAch(ListBusinessAchDto listBusinessAchDto, PageQuery pageQuery);

    /**
     * 解除成果关联
     * @param userId
     * @param businessModule
     * @param businessId
     * @param achType
     * @param originalId
     */
    void delete(Long userId, Integer businessModule, Long businessId, Integer achType, Long originalId);

    /**
     * 删除成果关联
     * @param achType
     * @param originalIds
     */
    void delete(Integer achType, List<Long> originalIds);

}
