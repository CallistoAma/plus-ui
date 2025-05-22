package org.dromara.resume.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.map.MapUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.compress.utils.Lists;
import org.apache.commons.lang3.StringUtils;
import org.dromara.common.core.exception.base.BaseException;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.resume.domain.ResumePo;
import org.dromara.resume.dto.ListResumeDto;
import org.dromara.resume.dto.ResumeDTO;
import org.dromara.resume.enums.YesOrNoEnum;
import org.dromara.resume.mapper.ResumeMapper;
import org.dromara.resume.service.IResumeService;
import org.dromara.resume.vo.*;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author Xing
 */
@Service
@Slf4j
public class ResumeServiceImpl extends ServiceImpl<ResumeMapper, ResumePo> implements IResumeService {

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void save(ResumeDTO resumeDTO) {
        ResumePo po = this.getOne(Wrappers.<ResumePo>lambdaQuery()
            .eq(ResumePo::getUserId, resumeDTO.getUserId()));
        if (null != po) {
            throw new BaseException("当前用户简历信息已存在");
        }
        // 自己和管理员可修改数据
        if (resumeDTO.getUserId().equals(LoginHelper.getUserId()) || LoginHelper.isSuperAdmin()) {
            ResumePo resumePo = new ResumePo();
            this.dtoToPo(resumeDTO, resumePo);
            this.saveOrUpdate(resumePo);
            return;
        }
        throw new BaseException("当前用户没有权限操作该数据");
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(ResumeDTO resumeDTO) {
        // 自己和管理员可修改数据
        if (resumeDTO.getUserId().equals(LoginHelper.getUserId()) || LoginHelper.isSuperAdmin()) {
            ResumePo resumePo = this.getById(resumeDTO.getId());
            if (null == resumePo) {
                throw new BaseException("未找到数据");
            }
            this.dtoToPo(resumeDTO, resumePo);
            this.saveOrUpdate(resumePo);
            return;
        }
        throw new BaseException("当前用户没有权限操作该数据");
    }

    @Override
    public ResumeVo getResumeById(Long id) {
        ResumePo po = this.getById(id);
        if (null == po) {
            return null;
        }
        return this.poToVo(po);
    }

    @Override
    public ResumeVo getResumeByUserId(Long userId) {
        ResumePo po = this.getOne(Wrappers.<ResumePo>lambdaQuery()
            .eq(ResumePo::getUserId, userId));
        if (null == po) {
            return null;
        }
        return this.poToVo(po);
    }

    @Override
    public IPage<ResumeVo> listData(ListResumeDto listResumeDto, PageQuery pageQuery) {
        Page<ResumePo> page = this.page(pageQuery.build(), Wrappers.<ResumePo>lambdaQuery()
            .like(StringUtils.isNotBlank(listResumeDto.getName()), ResumePo::getName, listResumeDto.getName())
            .like(StringUtils.isNotBlank(listResumeDto.getDepartment()), ResumePo::getDepartment, listResumeDto.getDepartment())
            .like(StringUtils.isNotBlank(listResumeDto.getPosition()), ResumePo::getPosition, listResumeDto.getPosition())
            .like(StringUtils.isNotBlank(listResumeDto.getResearchDirection()), ResumePo::getResearchDirection, listResumeDto.getResearchDirection())
            .like(StringUtils.isNotBlank(listResumeDto.getEduExperience()), ResumePo::getEduExperience, listResumeDto.getEduExperience())
            .like(StringUtils.isNotBlank(listResumeDto.getWorkExperience()), ResumePo::getWorkExperience, listResumeDto.getWorkExperience())
            .like(StringUtils.isNotBlank(listResumeDto.getAward()), ResumePo::getAward, listResumeDto.getAward())
            .like(StringUtils.isNotBlank(listResumeDto.getAcademicPosition()), ResumePo::getAcademicPosition, listResumeDto.getAcademicPosition()));
        IPage<ResumeVo> resultPage = new Page<>();
        BeanUtils.copyProperties(page, resultPage);
        if (CollectionUtils.isEmpty(page.getRecords())) {
            return resultPage;
        }
        List<ResumeVo> resultList = Lists.newArrayList();
        page.getRecords().forEach(po -> {
            resultList.add(this.poToVo(po));
        });
        resultPage.setRecords(resultList);
        return resultPage;
    }

    @Override
    public Map<Long, String> listSignature(List<Long> userIdList) {
        Map<Long, String> map = MapUtil.newHashMap();
        if (CollectionUtils.isEmpty(userIdList)) {
            return map;
        }
        String userIds = CollUtil.join(userIdList, ",");
        List<Map<Long, String>> list = baseMapper.listSignature(userIds);
        if (CollectionUtils.isEmpty(list)) {
            return map;
        }
        Map<Long, String> resultMap = new HashMap<>(Map.of());
        list.forEach(data -> resultMap.put(MapUtil.getLong(data, "userId"), MapUtil.getStr(data, "url")));
        return resultMap;
    }

    @Override
    public Map<Long, Long> listGcp(List<Long> userIdList) {
        if (CollectionUtils.isEmpty(userIdList)) {
            return Map.of();
        }
        List<ResumePo> list = this.list(Wrappers.<ResumePo>lambdaQuery()
            .select(ResumePo::getUserId, ResumePo::getGcpOssId)
            .in(ResumePo::getUserId, userIdList));
        if (CollectionUtils.isEmpty(list)) {
            return Map.of();
        }
        return list.stream().collect(Collectors.toMap(ResumePo::getUserId, ResumePo::getGcpOssId));
    }

    public List<Long> listGcpforUserId(List<Long> userIdList) {
        if (CollectionUtils.isEmpty(userIdList)) {
            return List.of();
        }
        List<ResumePo> list = this.list(Wrappers.<ResumePo>lambdaQuery()
            .select(ResumePo::getUserId, ResumePo::getGcpOssId)
            .in(ResumePo::getUserId, userIdList));
        if (CollectionUtils.isEmpty(list)) {
            return List.of();
        }
        return list.stream().map((ResumePo::getGcpOssId)).filter(Objects::nonNull).collect(Collectors.toList());
    }


    private void dtoToPo(ResumeDTO resumeDTO, ResumePo resumePo) {
        BeanUtils.copyProperties(resumeDTO, resumePo);
        resumePo.setEduExperience(JSONObject.toJSONString(resumeDTO.getEduExperienceList()));
        resumePo.setWorkExperience(JSONObject.toJSONString(resumeDTO.getWorkExperienceList()));
        resumePo.setClinicalExperience(JSONObject.toJSONString(resumeDTO.getClinicalExperienceList()));
        resumePo.setAward(JSONObject.toJSONString(resumeDTO.getAwardList()));
//        resumePo.setGcp(JSONObject.toJSONString(resumeDTO.getGcpList()));
        resumePo.setAcademicPosition(JSONObject.toJSONString(resumeDTO.getAcademicPositionList()));
    }

    private ResumeVo poToVo(ResumePo resumePo) {
        ResumeVo vo = new ResumeVo();
        BeanUtils.copyProperties(resumePo, vo);
        vo.setEduExperienceList(JSONObject.parseArray(resumePo.getEduExperience(), EduExperienceVo.class));
        vo.setWorkExperienceList(JSONObject.parseArray(resumePo.getWorkExperience(), WorkExperienceVo.class));
        vo.setClinicalExperienceList(JSONObject.parseArray(resumePo.getClinicalExperience(), ClinicalExperienceVo.class));
        vo.setAwardList(JSONObject.parseArray(resumePo.getAward(), ResumeAwardVo.class));
//        vo.setGcpList(JSONObject.parseArray(resumePo.getGcp(), GcpVo.class));
        vo.setAcademicPositionList(JSONObject.parseArray(resumePo.getAcademicPosition(), AcademicPositionVo.class));
        return vo;
    }


    public Map<Long, Integer> isGcp(List<Long> userIds) {
        Map<Long, Integer> resultMap = new HashMap<>();
        List<ResumePo> list = this.list(Wrappers.<ResumePo>lambdaQuery()
            .select(ResumePo::getUserId, ResumePo::getIsGcp)
            .eq(ResumePo::getIsGcp, YesOrNoEnum.YES.getValue())
            .in(ResumePo::getUserId, userIds));
        List<Long> idList = new ArrayList<>();
        if (com.baomidou.mybatisplus.core.toolkit.CollectionUtils.isNotEmpty(list)) {
            idList = list.stream().map(ResumePo::getUserId).toList();
        }
        for (Long id : userIds) {
            if (idList.contains(id)) {
                resultMap.put(id, YesOrNoEnum.YES.getValue());
                continue;
            }
            resultMap.put(id, YesOrNoEnum.NO.getValue());
        }
        return resultMap;
    }
}
