package org.dromara.achievement.service.impl;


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
import org.dromara.achievement.domain.po.AchUserPo;
import org.dromara.achievement.domain.po.PatentPo;
import org.dromara.achievement.domain.po.StandardPo;
import org.dromara.achievement.domain.vo.StandardVo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.enums.ClaimStateEnum;
import org.dromara.achievement.mapper.AchUserMapper;
import org.dromara.achievement.mapper.StandardMapper;
import org.dromara.achievement.service.IStandardService;
import org.dromara.common.core.domain.event.ProcessEvent;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.helper.DataPermissionHelper;
import org.dromara.common.satoken.utils.LoginHelper;
import org.springframework.beans.BeanUtils;
import org.springframework.context.event.EventListener;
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

    private final ProcessHandlerService processHandlerService;

    private final StandardMapper standardMapper;

    private final AchUserMapper achUserMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String,Long> save(StandardDto standardDTO) {
        StandardPo po = this.getOne(Wrappers.<StandardPo>lambdaQuery()
            .eq(StandardPo::getCode, standardDTO.getCode()));
        if (null != po) {
            throw new ServiceException("当前标准号数据已存在");
        }
        AchUserPo achUserPo = new AchUserPo();
        StandardPo standardPo = MapstructUtils.convert(standardDTO, StandardPo.class);
        boolean flag = standardMapper.insert(standardPo) > 0;
        if(flag){
            assert standardPo != null;
             List<Long> userIds = new ArrayList<>();
            List<Long> deptIds = new ArrayList<>();
            userIds.add(LoginHelper.getUserId());
            deptIds.add(LoginHelper.getDeptId());
            achUserPo.setAchType(AchievementTypeEnum.STANDARD.getCode())
            .setOriginDataId(standardPo.getId())
            .setUserIds(userIds)
            .setDeptIds(deptIds).setAllAuthors(standardPo.getDraftsman()).setAchTitle(standardPo.getName());
            achUserMapper.insert(achUserPo);
            return Map.of("id",standardPo.getId());
        }
        return null;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean update(StandardDto standardDTO) {
        StandardPo po = this.getById(standardDTO.getId());
        if (null == po) {
            throw new ServiceException("未找到数据");
        }
        StandardPo standardPo = MapstructUtils.convert(standardDTO, StandardPo.class);
        return standardMapper.updateById(standardPo)>0;
    }

    @Override
    public IPage<StandardVo> listData(ListStandardDto listStandardDto, PageQuery pageQuery) {
        DataPermissionHelper.setVariable("achType", AchievementTypeEnum.STANDARD.getCode());
        // 构建查询条件
        Page<StandardPo> page = this.page(pageQuery.build(), Wrappers.<StandardPo>lambdaQuery()
            .like(StringUtils.isNotBlank(listStandardDto.getName()), StandardPo::getName, listStandardDto.getName())
            .like(StringUtils.isNotBlank(listStandardDto.getType()), StandardPo::getType, listStandardDto.getType())
            .like(StringUtils.isNotBlank(listStandardDto.getOrganization()), StandardPo::getOrganization, listStandardDto.getOrganization())
            .like(StringUtils.isNotBlank(listStandardDto.getDraftsman()), StandardPo::getDraftsman, listStandardDto.getDraftsman())
            .eq(ObjectUtils.isNotNull(listStandardDto.getClaimState()), StandardPo::getClaimState, listStandardDto.getClaimState())
            .orderByDesc(StandardPo::getId));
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

    @Override
    public List<StandardDto> exportList(StandardDto dto) {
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


    /**
     * 流程监听器 监听标准审核流程 需要改变当前认领表信息的认领状态
     */
    @Transactional
    @EventListener(condition = "#processEvent.key.startsWith('standard_')")
    public void standardProcessHandler(ProcessEvent processEvent) {
        processHandlerService.handleProcess(processEvent, Long.valueOf(processEvent.getBusinessKey()), StandardPo.class);
    }


}
