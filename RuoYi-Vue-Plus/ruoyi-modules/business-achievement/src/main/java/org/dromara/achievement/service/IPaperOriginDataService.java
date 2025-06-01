package org.dromara.achievement.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.achievement.domain.dto.PaperOriginDataDto;
import org.dromara.achievement.domain.po.PaperOriginDataPo;
import org.dromara.achievement.domain.vo.GuidelineVo;
import org.dromara.achievement.domain.vo.PaperOriginDataVo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;

import java.util.List;
import java.util.Map;


public interface IPaperOriginDataService extends IService<PaperOriginDataPo> {
    TableDataInfo<PaperOriginDataVo> queryPageList(PaperOriginDataDto dto, PageQuery pageQuery);

    PaperOriginDataVo queryById(Long id);

    Map<String, Long> save(PaperOriginDataDto dto);

    boolean removeAllData(Long id);

    List<PaperOriginDataVo> listDataByids(List<Long> ids);
}
