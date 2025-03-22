package org.dromara.achievement.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.dto.SocialPositionDto;
import org.dromara.achievement.domain.po.SocialPositionPo;
import org.dromara.achievement.domain.vo.SocialPositionVo;
import org.dromara.achievement.mapper.SocialPositionMapper;
import org.dromara.achievement.service.ISocialPositionService;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.springframework.stereotype.Service;

import java.util.List;


/**
 * 社会任职服务实现类
 *
 * @author Randy
 * @since 2024-11-16
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SocialPositionServiceImpl extends ServiceImpl<SocialPositionMapper, SocialPositionPo> implements ISocialPositionService {

    private final SocialPositionMapper socialPositionMapper;

    @Override
    public TableDataInfo<SocialPositionVo> queryPageList(SocialPositionDto dto, PageQuery pageQuery) {
        LambdaQueryWrapper<SocialPositionPo> queryWrapper = buildQueryWrapper(dto);
        IPage<SocialPositionVo> result = socialPositionMapper.selectVoPage(pageQuery.build(), queryWrapper);
        return TableDataInfo.build(result);
    }

    @Override
    public SocialPositionVo queryById(Long id) {
        SocialPositionPo po = this.getById(id);
        if (po == null) {
            throw new ServiceException("未找到该社会任职数据");
        }
        return MapstructUtils.convert(po, SocialPositionVo.class);
    }

    @Override
    public boolean updateSocialPosition(SocialPositionDto dto) {
        SocialPositionPo existingPo = this.getById(dto.getId());
        if (existingPo == null) {
            throw new ServiceException("未找到该社会任职数据");
        }
        SocialPositionPo updatedPo = MapstructUtils.convert(dto, SocialPositionPo.class);
        return socialPositionMapper.updateById(updatedPo) > 0;
    }

    @Override
    public Long add(SocialPositionDto dto) {
        // 校验是否存在重复数据（例如，单位 + 姓名 或其他关键字段）
        LambdaQueryWrapper<SocialPositionPo> queryWrapper = Wrappers.<SocialPositionPo>lambdaQuery()
                .eq(SocialPositionPo::getUnit, dto.getUnit())
                .eq(SocialPositionPo::getNameCn, dto.getNameCn())
                .eq(SocialPositionPo::getType, dto.getType());
        if (socialPositionMapper.selectOne(queryWrapper) != null) {
            throw new ServiceException("当前社会任职数据已存在");
        }

        // 插入数据
        SocialPositionPo po = MapstructUtils.convert(dto, SocialPositionPo.class);
        if (socialPositionMapper.insert(po) > 0) {
            assert po != null;
            return po.getId();
        }
        throw new ServiceException("新增社会任职数据失败");
    }

    @Override
    public List<SocialPositionVo> queryList(SocialPositionDto dto) {
        LambdaQueryWrapper<SocialPositionPo> lqw = buildQueryWrapper(dto);
        return baseMapper.selectVoList(lqw);
    }

    /**
     * 构建查询条件
     *
     * @param dto 查询条件
     * @return LambdaQueryWrapper
     */
    private LambdaQueryWrapper<SocialPositionPo> buildQueryWrapper(SocialPositionDto dto) {
        LambdaQueryWrapper<SocialPositionPo> wrapper = Wrappers.lambdaQuery();
        wrapper.like(dto.getUnit() != null, SocialPositionPo::getUnit, dto.getUnit())
                .like(dto.getNameCn() != null, SocialPositionPo::getNameCn, dto.getNameCn())
                .like(dto.getNameEn() != null, SocialPositionPo::getNameEn, dto.getNameEn())
                .like(dto.getPrimarySociety() != null, SocialPositionPo::getPrimarySociety, dto.getPrimarySociety())
                .eq(dto.getType() != null, SocialPositionPo::getType, dto.getType());
        return wrapper;
    }
}
