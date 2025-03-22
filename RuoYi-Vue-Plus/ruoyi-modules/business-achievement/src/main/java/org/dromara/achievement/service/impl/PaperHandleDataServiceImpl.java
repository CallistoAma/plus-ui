package org.dromara.achievement.service.impl;


import cn.hutool.json.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.dromara.achievement.domain.dto.PaperHandleDataDto;
import org.dromara.achievement.domain.dto.PatentDto;
import org.dromara.achievement.domain.po.*;
import org.dromara.achievement.domain.vo.AchClaimVo;
import org.dromara.achievement.domain.vo.AuthorVo;
import org.dromara.achievement.domain.vo.PaperHandleDataVo;
import org.dromara.achievement.domain.vo.PaperOriginDataVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.dromara.achievement.mapper.AchClaimMapper;
import org.dromara.achievement.mapper.PaperHandleDataMapper;
import org.dromara.achievement.mapper.PaperOriginDataMapper;
import org.dromara.achievement.service.IPaperHandleDataService;
import org.dromara.achievement.util.PaperConverterUtil;
import org.dromara.common.core.domain.event.ProcessEvent;
import org.dromara.common.core.domain.model.LoginBody;
import org.dromara.common.core.enums.BusinessStatusEnum;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.json.utils.JsonUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;


@Service
@Slf4j
@RequiredArgsConstructor
public class PaperHandleDataServiceImpl extends ServiceImpl<PaperHandleDataMapper, PaperHandleDataPo> implements IPaperHandleDataService {

    private final PaperHandleDataMapper paperHandleDataMapper;

    private final PaperOriginDataMapper paperOriginDataMapper;

    private final AchClaimMapper paperClaimDataMapper;

    private final ProcessHandlerService processHandlerService;

    /**
     * 主要是根据原始论文ID 处理数据 保存到处理数据表中 之后返回这个处理数据
     *
     * @param id 原始论文ID
     * @return PaperHandleDataVo 处理后的数据
     */
    @Override
    @Transactional
    public PaperHandleDataVo queryHandleById(Long id) {
        // 根据原始论文ID，查询存在处理后的数据
        PaperHandleDataVo existingHandleData = paperHandleDataMapper.selectVoOne(
            new LambdaQueryWrapper<PaperHandleDataPo>()
                .eq(PaperHandleDataPo::getPaperId, id)
        );
        // 如果处理后的数据已经存在，需要判断是否认领过
        if (ObjectUtils.isNotEmpty(existingHandleData)) {
            // 根据论文原始ID查询认领信息
            AchClaimVo paperClaimDataVo = paperClaimDataMapper.selectVoOne(new LambdaQueryWrapper<AchClaimPo>().eq(AchClaimPo::getOriginDataId, id));
            // 如果已经认领过 则必然处理过数据
            if (ObjectUtils.isNotEmpty(paperClaimDataVo)) {
                existingHandleData.setStatus(paperClaimDataVo.getStatus()); //设置当前认领的状态
            }
            return existingHandleData;

        } else { // 如果处理后的数据不存在
            // 如果没有找到处理后的数据，则根据原始论文ID 查询原始论文数据
            PaperOriginDataVo paperOriginDataVo = paperOriginDataMapper.selectVoById(id);
            // 如果未找到原始数据，抛出异常或返回 null
            if (ObjectUtils.isEmpty(paperOriginDataVo)) {
                throw new IllegalArgumentException("原始论文数据未找到，ID: " + id);
            }
            // 处理数据（将原始论文数据转换为处理后的数据）
            PaperHandleDataVo paperHandleDataVo = PaperConverterUtil.paperDataOriginToHandle(paperOriginDataVo);

            // 将处理后的数据转换为持久化对象 PaperHandleDataPo 并保存到数据库
            PaperHandleDataPo paperHandleDataPo = MapstructUtils.convert(paperHandleDataVo, PaperHandleDataPo.class);
            // 调用 mapper 的保存方法，将处理后的数据保存到数据库
            paperHandleDataMapper.insert(paperHandleDataPo);
            // 返回处理后的数据
            return paperHandleDataVo;
        }
    }

    @Override
    public boolean updateHandle(PaperHandleDataDto dto) {
        PaperHandleDataPo convert = MapstructUtils.convert(dto, PaperHandleDataPo.class);
        return this.updateById(convert);
    }

    @Override
    public TableDataInfo<PaperHandleDataVo> queryPageList(PaperHandleDataDto dto, PageQuery pageQuery) {
        // 查询处理后的论文数据 需要根据条件查询 需要根据论文认领状态表中的状态字段查询 过滤出认领完成的论文
        // 查询出认领完成的论文
        LambdaQueryWrapper<AchClaimPo> lqw = new LambdaQueryWrapper<>();
        lqw.eq(AchClaimPo::getStatus, BusinessStatusEnum.FINISH.getStatus());
        List<AchClaimPo> paperClaimDataPos = paperClaimDataMapper.selectList(lqw);
        if(paperClaimDataPos.isEmpty()){
            return TableDataInfo.build(new Page<>());
        }
        paperClaimDataPos.add(new AchClaimPo().setOriginDataId(-1L)); // 为了查询出管理员导入的数据
        // 根据认领完成的论文查询处理后的论文数据
        LambdaQueryWrapper<PaperHandleDataPo> handleDataPoLambdaQueryWrapper = buildQueryWrapper(dto);
        handleDataPoLambdaQueryWrapper.in(PaperHandleDataPo::getPaperId, paperClaimDataPos.stream().map(AchClaimPo::getOriginDataId).toArray());
        // 使用 Jackson ObjectMapper 序列化数据
        ObjectMapper objectMapper = new ObjectMapper();

        try {
            if (StringUtils.isNotBlank(dto.getAuthorName()) && dto.getAuthorCategory() != null) {
                // 将 authorCategory 序列化为 JSON 格式
                String categoryJson = objectMapper.writeValueAsString(dto.getAuthorCategory());

                handleDataPoLambdaQueryWrapper.apply(
                    "EXISTS (" +
                        "SELECT 1 " +
                        "FROM JSON_TABLE(authors_json, '$[*]' COLUMNS (" +
                        "    name VARCHAR(255) PATH '$.name', " +
                        "    authorCategory JSON PATH '$.authorCategory'" +
                        ")) AS jt " +
                        "WHERE jt.name = {0} " +
                        "AND JSON_CONTAINS(jt.authorCategory, {1}))",
                    dto.getAuthorName(),
                    categoryJson
                );
            }
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize authorCategory to JSON", e);
        }

        Page<PaperHandleDataVo> paperHandleDataVoPage = paperHandleDataMapper.selectVoPage(pageQuery.build(), handleDataPoLambdaQueryWrapper);
        return TableDataInfo.build(paperHandleDataVoPage);
    }

    @Override
    public List<PaperHandleDataDto> exportClaimList(PaperHandleDataDto dto) {
        LambdaQueryWrapper<AchClaimPo> lqw = new LambdaQueryWrapper<>();
        lqw.eq(AchClaimPo::getStatus, BusinessStatusEnum.FINISH.getStatus());
        List<AchClaimPo> paperClaimDataPos = paperClaimDataMapper.selectList(lqw);
        LambdaQueryWrapper<PaperHandleDataPo> handleDataPoLambdaQueryWrapper = buildQueryWrapper(dto);
        handleDataPoLambdaQueryWrapper.in(PaperHandleDataPo::getPaperId, paperClaimDataPos.stream().map(AchClaimPo::getOriginDataId).toArray());
        List<PaperHandleDataPo> paperHandleDataPos = paperHandleDataMapper.selectList(handleDataPoLambdaQueryWrapper);
        return MapstructUtils.convert(paperHandleDataPos, PaperHandleDataDto.class);
    }

    /**
     * 流程监听器 监听论文认领流程 需要改变当前认领表信息的认领状态
     *
     */
    @Transactional
    @EventListener(condition = "#processEvent.key.startsWith('paper_')")
    public void paperProcessHandler(ProcessEvent processEvent) {
        processHandlerService.handleProcess(processEvent, Long.valueOf(processEvent.getBusinessKey()),  PaperOriginDataPo.class);
    }

    private LambdaQueryWrapper<PaperHandleDataPo> buildQueryWrapper(PaperHandleDataDto dto) {
        LambdaQueryWrapper<PaperHandleDataPo> handleDataPoLambdaQueryWrapper = new LambdaQueryWrapper<>();
        handleDataPoLambdaQueryWrapper.like(dto.getPaperTitle() != null, PaperHandleDataPo::getPaperTitle, dto.getPaperTitle())
            .like(dto.getUnit()!=null,PaperHandleDataPo::getUnit,dto.getUnit())
            .like(dto.getDepartmentCenter()!=null,PaperHandleDataPo::getDepartmentCenter,dto.getDepartmentCenter())
            .like(dto.getJournalName()!=null,PaperHandleDataPo::getJournalName,dto.getJournalName())
            .like(dto.getJournalType()!=null,PaperHandleDataPo::getJournalType,dto.getJournalType())
            .eq(dto.getJcrCategory()!=null,PaperHandleDataPo::getJcrCategory,dto.getJcrCategory())
            .eq(dto.getIsTopJournal()!=null,PaperHandleDataPo::getIsTopJournal,dto.getIsTopJournal())
            .eq(dto.getIsFirstUnitXmu()!=null,PaperHandleDataPo::getIsFirstUnitXmu,dto.getIsFirstUnitXmu())
            .eq(dto.getIsFirstUnitXmuMedical()!=null,PaperHandleDataPo::getIsFirstUnitXmuMedical,dto.getIsFirstUnitXmuMedical())
            .eq(dto.getIsXmuOnlyCorrespondingUnit()!=null,PaperHandleDataPo::getIsXmuOnlyCorrespondingUnit,dto.getIsXmuOnlyCorrespondingUnit())
            .eq(dto.getIsInternationalCollaboration()!=null,PaperHandleDataPo::getIsInternationalCollaboration,dto.getIsInternationalCollaboration())
            .between(dto.getImpactFactorMin()!=null && dto.getImpactFactorMax()!=null,PaperHandleDataPo::getImpactFactor,dto.getImpactFactorMin(),dto.getImpactFactorMax());
        return handleDataPoLambdaQueryWrapper;
    }


}
