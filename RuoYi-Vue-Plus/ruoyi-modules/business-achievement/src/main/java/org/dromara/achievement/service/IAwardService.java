package org.dromara.achievement.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.achievement.domain.dto.AwardDto;
import org.dromara.achievement.domain.dto.ListAwardDto;
import org.dromara.achievement.domain.po.AwardPo;
import org.dromara.achievement.domain.vo.AwardVo;

import java.util.List;
import java.util.Map;

/**
 * @author Xing
 */
public interface IAwardService extends IService<AwardPo> {

    /**
     * 新增获奖数据
     * @param awardDto
     */
    Map<String,Long> save(AwardDto awardDto);

    /**
     * 更新获奖数据
     * @param awardDto
     */
    Boolean update(AwardDto awardDto);

    /**
     * 获奖数据列表
     * @param listAwardDto
     * @param pageQuery
     * @return
     */
    IPage<AwardVo> listData(ListAwardDto listAwardDto, PageQuery pageQuery);

    List<AwardDto> exportList(AwardDto dto);

    void removeAllData(List<Long> ids);

    List<AwardVo> listDataByids(List<Long> ids);
}
