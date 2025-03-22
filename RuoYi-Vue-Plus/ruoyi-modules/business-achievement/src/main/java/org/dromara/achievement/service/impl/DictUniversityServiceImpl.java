package org.dromara.achievement.service.impl;


import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.achievement.domain.po.DictUniversityPo;
import org.dromara.achievement.mapper.DictUniversityMapper;
import org.dromara.achievement.service.IDictUniversityService;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author Liu Yang
 * @since 2024-07-11
 */
@Service
@RequiredArgsConstructor
public class DictUniversityServiceImpl extends ServiceImpl<DictUniversityMapper, DictUniversityPo> implements IDictUniversityService {
    private final DictUniversityMapper dictUniversityMapper;

    @Override
    public Page<DictUniversityPo> retrieveDict(String en, String zh, Long currentPage, Long pageSize) {
        LambdaQueryWrapper<DictUniversityPo> wrapper = new LambdaQueryWrapper<>();

        if (StrUtil.isNotEmpty(en)) {
            wrapper.like(DictUniversityPo::getEn, en);
        }
        if (StrUtil.isNotEmpty(zh)) {
            wrapper.like(DictUniversityPo::getZh, zh);
        }

        Page<DictUniversityPo> dictPoPage = new Page<>(currentPage, pageSize);

        Page<DictUniversityPo> dictPoPage1 = dictUniversityMapper.selectPage(dictPoPage, wrapper);

        return dictPoPage1;
    }
}
