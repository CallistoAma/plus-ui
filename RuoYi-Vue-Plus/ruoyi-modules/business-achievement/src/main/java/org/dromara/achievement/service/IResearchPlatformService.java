package org.dromara.achievement.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.achievement.domain.dto.ResearchPlatformDto;
import org.dromara.achievement.domain.po.ResearchPlatformPo;
import org.dromara.achievement.domain.vo.ResearchPlatformVo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;

import java.util.List;

/**
 * 科研平台 Service 接口
 */
public interface IResearchPlatformService extends IService<ResearchPlatformPo> {

    TableDataInfo<ResearchPlatformVo> queryPageList(ResearchPlatformDto dto, PageQuery pageQuery);

    ResearchPlatformVo queryById(Long id);

    boolean updateResearchPlatform(ResearchPlatformDto dto);

    boolean addResearchPlatform(ResearchPlatformDto dto);

    boolean deleteResearchPlatform(Long id);

    List<ResearchPlatformVo> queryList(ResearchPlatformDto dto);
}
