package org.dromara.achievement.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.achievement.domain.dto.PrRegistrationDto;
import org.dromara.achievement.domain.po.PrRegistrationPo;
import org.dromara.achievement.domain.vo.PrRegistrationVo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * @Author : Randy Yan
 * @create 2024/11/16 13:27
 * @Description:
 */

public interface IPrRegistrationService extends IService<PrRegistrationPo> {
    TableDataInfo<PrRegistrationVo> queryPageList(PrRegistrationDto dto, PageQuery pageQuery);

    List<PrRegistrationVo> queryList(PrRegistrationDto dto);

    PrRegistrationVo queryById(Long id);

    Map<String, Long> insertByDto(PrRegistrationDto dto);

    int updateByDto(PrRegistrationDto dto);

    int deleteWithValidByIds(List<Long> list);
}
