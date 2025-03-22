package org.dromara.achievement.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.achievement.domain.dto.PaperHandleDataDto;
import org.dromara.achievement.domain.po.PaperHandleDataPo;
import org.dromara.achievement.domain.vo.PaperHandleDataVo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;

import java.util.List;

public interface IPaperHandleDataService extends IService<PaperHandleDataPo> {
    PaperHandleDataVo queryHandleById(Long id);

    boolean updateHandle(PaperHandleDataDto dto);

    TableDataInfo<PaperHandleDataVo> queryPageList(PaperHandleDataDto dto, PageQuery pageQuery);

    List<PaperHandleDataDto> exportClaimList(PaperHandleDataDto dto);
}
