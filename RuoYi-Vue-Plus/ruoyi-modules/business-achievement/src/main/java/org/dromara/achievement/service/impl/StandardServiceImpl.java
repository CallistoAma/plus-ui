package org.dromara.achievement.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.compress.utils.Lists;
import org.dromara.achievement.domain.dto.ListStandardDto;
import org.dromara.achievement.domain.dto.StandardDto;
import org.dromara.achievement.domain.po.AchClaimPo;
import org.dromara.achievement.domain.po.AchUserPo;
import org.dromara.achievement.domain.po.StandardPo;
import org.dromara.achievement.domain.po.StandardPo;
import org.dromara.achievement.domain.vo.StandardVo;
import org.dromara.achievement.domain.vo.StandardVo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.annotation.AutoClaim;
import org.dromara.achievement.mapper.AchClaimMapper;
import org.dromara.achievement.mapper.AchUserMapper;
import org.dromara.achievement.mapper.StandardMapper;
import org.dromara.achievement.service.IAchDataScopeService;
import org.dromara.achievement.service.IStandardService;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.helper.DataPermissionHelper;
import org.dromara.output.service.IOutputService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @author Xing
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class StandardServiceImpl extends ServiceImpl<StandardMapper, StandardPo> implements IStandardService {

    private final StandardMapper standardMapper;

    private final AchUserMapper achUserMapper;

    private final AchClaimMapper achClaimMapper;

    private final IOutputService iOutputService;

    private final IAchDataScopeService achDataScopeService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    @AutoClaim(AchievementTypeEnum.STANDARD)
    public Map<String,Long> save(StandardDto standardDTO) {
        StandardPo po = this.getOne(Wrappers.<StandardPo>lambdaQuery()
            .eq(StandardPo::getCode, standardDTO.getCode()));
        if (null != po) {
            throw new ServiceException("当前标准号数据已存在");
        }
        StandardPo standardPo = MapstructUtils.convert(standardDTO, StandardPo.class);
        standardMapper.insert(standardPo);
        return Map.of("id",standardPo.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean update(StandardDto standardDTO) {
        StandardPo po = this.getById(standardDTO.getId());
        if (null == po) {
            throw new ServiceException("未找到该修改标准号数据，请检查输入");
        }
        StandardPo standardPo = MapstructUtils.convert(standardDTO, StandardPo.class);
        return standardMapper.updateById(standardPo)>0;
    }

    @Override
    public IPage<StandardVo> listData(ListStandardDto listStandardDto, PageQuery pageQuery) {
        List<Long> ids = achDataScopeService.getUserAchievementIds(AchievementTypeEnum.STANDARD);
        listStandardDto.setIds(ids);
        LambdaQueryWrapper<StandardPo> lqw = buildQueryWrapper(listStandardDto);
        Page<StandardPo> page = this.page(pageQuery.build(),lqw );
        // 初始化返回结果页面对象，并复制分页信息
        IPage<StandardVo> resultPage = new Page<>();
        resultPage.setCurrent(page.getCurrent());
        resultPage.setSize(page.getSize());
        resultPage.setTotal(page.getTotal());
        // 如果没有记录，直接返回
        if (CollectionUtils.isEmpty(page.getRecords())) {
            return resultPage;
        }
        // 处理记录，将 Po 转为 Vo
        List<StandardVo> resultList = Lists.newArrayList();
        page.getRecords().forEach(po -> {
            StandardVo vo = new StandardVo();
            BeanUtils.copyProperties(po, vo);
            resultList.add(vo);
        });
        // 设置转换后的记录列表
        resultPage.setRecords(resultList);
        return resultPage;
    }

    private LambdaQueryWrapper<StandardPo> buildQueryWrapper(ListStandardDto listStandardDto) {
        LambdaQueryWrapper<StandardPo> lqw = new LambdaQueryWrapper<>();
        lqw.like(StringUtils.isNotBlank(listStandardDto.getName()), StandardPo::getName, listStandardDto.getName())
            .like(StringUtils.isNotBlank(listStandardDto.getType()), StandardPo::getType, listStandardDto.getType())
            .like(StringUtils.isNotBlank(listStandardDto.getOrganization()), StandardPo::getOrganization, listStandardDto.getOrganization())
            .like(StringUtils.isNotBlank(listStandardDto.getDraftsman()), StandardPo::getDraftsman, listStandardDto.getDraftsman())
            .eq(ObjectUtils.isNotNull(listStandardDto.getClaimState()), StandardPo::getClaimState, listStandardDto.getClaimState())
            .in(listStandardDto.getIds()!=null&&!listStandardDto.getIds().isEmpty(),StandardPo::getId, listStandardDto.getIds())
            .orderByDesc(StandardPo::getId);
        return lqw;
    }

    @Override
    public List<StandardDto> exportList(StandardDto dto) {
        DataPermissionHelper.setVariable("achType", AchievementTypeEnum.STANDARD.getCode());
        List<StandardPo> standardPos = standardMapper.selectList(Wrappers.<StandardPo>lambdaQuery()
            .like(StringUtils.isNotBlank(dto.getName()), StandardPo::getName, dto.getName())
            .like(StringUtils.isNotBlank(dto.getType()), StandardPo::getType, dto.getType())
            .like(StringUtils.isNotBlank(dto.getOrganization()), StandardPo::getOrganization, dto.getOrganization())
            .like(StringUtils.isNotBlank(dto.getDraftsman()), StandardPo::getDraftsman, dto.getDraftsman())
            .eq(ObjectUtils.isNotNull(dto.getClaimState()), StandardPo::getClaimState, dto.getClaimState())
            .orderByDesc(StandardPo::getId));
        List<StandardDto> resultList = Lists.newArrayList();
        standardPos.forEach(po -> {
            StandardDto standardDto = new StandardDto();
            BeanUtils.copyProperties(po, standardDto);
            resultList.add(standardDto);
        });
        return resultList;
    }

    @Override
    @Transactional
    public void removeAllData(List<Long> ids) {
        standardMapper.deleteByIds(ids);
        achClaimMapper.delete(Wrappers.<AchClaimPo>lambdaQuery().in(AchClaimPo::getOriginDataId, ids));
        achUserMapper.delete(Wrappers.<AchUserPo>lambdaQuery().in(AchUserPo::getOriginDataId, ids));
        iOutputService.delete(AchievementTypeEnum.STANDARD.getCode(),ids);
    }

    @Override
    public boolean existsByCode(String code,Long id) {
        LambdaQueryWrapper<StandardPo> wrapper = Wrappers.lambdaQuery(StandardPo.class)
            .eq(StandardPo::getCode, code);
        if (id != null) {
            wrapper.ne(StandardPo::getId, id);
        }
        return this.count(wrapper) > 0;
    }

    @Override
    public List<StandardVo> listDataByids(List<Long> ids) {
        List<StandardPo> page = this.listByIds(ids);
        List<StandardVo> resultPage = new ArrayList<>();

        List<StandardVo> resultList = Lists.newArrayList();
        page.forEach(po -> {
            StandardVo vo = new StandardVo();
            BeanUtils.copyProperties(po, vo);
            resultList.add(vo);
        });
        return resultList;
    }

}
