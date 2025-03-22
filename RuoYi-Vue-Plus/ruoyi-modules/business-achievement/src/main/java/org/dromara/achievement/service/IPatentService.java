package org.dromara.achievement.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.achievement.domain.dto.PatentDto;
import org.dromara.achievement.domain.po.PatentPo;
import org.dromara.achievement.domain.vo.PatentVo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;

import java.util.List;
import java.util.Map;

/**
 *
 * @author Randy Yan
 * @since 2024-10-02
 */
public interface IPatentService extends IService<PatentPo> {

    TableDataInfo<PatentVo> queryPageList(PatentDto dto, PageQuery pageQuery);

    PatentVo queryById(Long id);

    boolean updatePatent(PatentDto dto);

    Map<String,Long> add(PatentDto patentDto);

    List<PatentDto> exportList(PatentDto dto);
}
