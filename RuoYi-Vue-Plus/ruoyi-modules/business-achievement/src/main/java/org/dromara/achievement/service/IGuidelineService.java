package org.dromara.achievement.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.achievement.domain.vo.BookInfoVo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.achievement.domain.dto.GuidelineDto;
import org.dromara.achievement.domain.dto.ListGuidelineDto;
import org.dromara.achievement.domain.po.GuidelinePo;
import org.dromara.achievement.domain.vo.GuidelineVo;

import java.util.List;
import java.util.Map;

/**
 * @author Xing
 */
public interface IGuidelineService extends IService<GuidelinePo> {

    /**
     * 新增指南数据
     * @param guidelineDto
     */
    Map<String,Long> save(GuidelineDto guidelineDto);

    /**
     * 更新指南数据
     * @param guidelineDto
     */
    Boolean update(GuidelineDto guidelineDto);

    /**
     * 获取指南列表
     * @param listGuidelineDto
     * @param pageQuery
     * @return
     */
    IPage<GuidelineVo> listData(ListGuidelineDto listGuidelineDto, PageQuery pageQuery);

    List<GuidelineDto> exportList(GuidelineDto dto);

    void removeAllData(List<Long> ids);

    List<GuidelineVo> listDataByids(List<Long> ids);
}
