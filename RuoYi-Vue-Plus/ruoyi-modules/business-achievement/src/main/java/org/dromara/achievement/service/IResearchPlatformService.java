package org.dromara.achievement.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.achievement.domain.dto.ResearchPlatformDto;
import org.dromara.achievement.domain.po.ResearchPlatformPo;
import org.dromara.achievement.domain.vo.ResearchPlatformVo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;

import java.util.List;
import java.util.Map;

/**
 * 科研平台 Service 接口
 */
public interface IResearchPlatformService extends IService<ResearchPlatformPo> {

    TableDataInfo<ResearchPlatformVo> queryPageList(ResearchPlatformDto dto, PageQuery pageQuery);

    ResearchPlatformVo queryById(Long id);

    boolean updateResearchPlatform(ResearchPlatformDto dto);

    Map<String, Long> addResearchPlatform(ResearchPlatformDto dto);

    boolean deleteResearchPlatform(List<Long> ids);

    List<ResearchPlatformVo> queryList(ResearchPlatformDto dto);
}
