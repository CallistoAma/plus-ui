package org.dromara.achievement.service;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.achievement.domain.dto.ListStandardDto;
import org.dromara.achievement.domain.dto.StandardDto;
import org.dromara.achievement.domain.po.StandardPo;
import org.dromara.achievement.domain.vo.PatentVo;
import org.dromara.achievement.domain.vo.StandardVo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.List;
import java.util.Map;

/**
 * @author Xing
 */
public interface IStandardService extends IService<StandardPo> {

    /**
     * 新增标准数据
     *
     * @param standardDTO
     */
    Map<String,Long> save(StandardDto standardDTO);

    /**
     * 更新标准数据
     *
     * @param standardDTO
     */
    Boolean update(StandardDto standardDTO);

    /**
     * 获取标准数据列表
     *
     * @param listStandardDto
     * @param pageQuery
     * @return
     */
    IPage<StandardVo> listData(ListStandardDto listStandardDto, PageQuery pageQuery);

    List<StandardDto> exportList(StandardDto dto);

    void removeAllData(List<Long> ids);

    boolean existsByCode(String code,Long id);

    List<StandardVo> listDataByids(List<Long> ids);
}
