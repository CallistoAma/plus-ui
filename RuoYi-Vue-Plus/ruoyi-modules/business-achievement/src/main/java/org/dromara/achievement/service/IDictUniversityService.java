package org.dromara.achievement.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.achievement.domain.po.DictUniversityPo;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author Liu Yang
 * @since 2024-07-11
 */
public interface IDictUniversityService extends IService<DictUniversityPo> {

    Page<DictUniversityPo> retrieveDict(String en, String zh, Long currentPage, Long pageSize);
}
