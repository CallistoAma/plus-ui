package org.dromara.appointment.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.appointment.domain.PersonInfo;
import org.dromara.appointment.domain.bo.PersonInfoBo;
import org.dromara.appointment.domain.vo.PersonInfoVo;
import org.dromara.appointment.mapper.PersonInfoMapper;
import org.dromara.appointment.service.IPersonInfoService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 人员信息Service业务层处理
 *
 * @author
 * @date 2025-03-06
 */
@RequiredArgsConstructor
@Service
public class PersonInfoServiceImpl implements IPersonInfoService {

    private final PersonInfoMapper baseMapper;

    @Override
    public PersonInfoVo queryById(Integer id) {
        return baseMapper.selectVoById(id);
    }

    @Override
    public TableDataInfo<PersonInfoVo> queryPageList(PersonInfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PersonInfo> lqw = buildQueryWrapper(bo);
        Page<PersonInfoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 自定义分页查询
     */
    @Override
    public TableDataInfo<PersonInfoVo> customPageList(PersonInfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PersonInfo> lqw = buildQueryWrapper(bo);
        Page<PersonInfoVo> result = baseMapper.customPageList(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public List<PersonInfoVo> queryList(PersonInfoBo bo) {
        return baseMapper.selectVoList(buildQueryWrapper(bo));
    }

    private LambdaQueryWrapper<PersonInfo> buildQueryWrapper(PersonInfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PersonInfo> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getName()), PersonInfo::getName, bo.getName());
        lqw.like(StringUtils.isNotBlank(bo.getGender()), PersonInfo::getGender, bo.getGender());
        lqw.like(StringUtils.isNotBlank(bo.getNationality()), PersonInfo::getNationality, bo.getNationality());
        lqw.like(StringUtils.isNotBlank(bo.getNativePlace()), PersonInfo::getNativePlace, bo.getNativePlace());
        lqw.like(StringUtils.isNotBlank(bo.getIdNumber()), PersonInfo::getIdNumber, bo.getIdNumber());
        lqw.like(StringUtils.isNotBlank(bo.getEthnicity()), PersonInfo::getEthnicity, bo.getEthnicity());
        lqw.like(StringUtils.isNotBlank(bo.getPoliticalStatus()), PersonInfo::getPoliticalStatus, bo.getPoliticalStatus());
        lqw.like(StringUtils.isNotBlank(bo.getGraduatedSchool()), PersonInfo::getGraduatedSchool, bo.getGraduatedSchool());
        lqw.like(StringUtils.isNotBlank(bo.getHighestEducation()), PersonInfo::getHighestEducation, bo.getHighestEducation());
        lqw.like(StringUtils.isNotBlank(bo.getHighestDegree()), PersonInfo::getHighestDegree, bo.getHighestDegree());
        lqw.like(StringUtils.isNotBlank(bo.getMajor()), PersonInfo::getMajor, bo.getMajor());
        lqw.like(StringUtils.isNotBlank(bo.getContactPhone()), PersonInfo::getContactPhone, bo.getContactPhone());
        lqw.like(StringUtils.isNotBlank(bo.getEmail()), PersonInfo::getEmail, bo.getEmail());
        lqw.like(StringUtils.isNotBlank(bo.getDepartment()), PersonInfo::getDepartment, bo.getDepartment());
        lqw.like(StringUtils.isNotBlank(bo.getAddress()), PersonInfo::getAddress, bo.getAddress());
        lqw.like(StringUtils.isNotBlank(bo.getAdministrativePosition()), PersonInfo::getAdministrativePosition, bo.getAdministrativePosition());
        lqw.like(StringUtils.isNotBlank(bo.getProfessionalPosition()), PersonInfo::getProfessionalPosition, bo.getProfessionalPosition());
        lqw.between(params.get("beginBirthDate") != null && params.get("endBirthDate") != null,
                PersonInfo::getBirthDate, params.get("beginBirthDate"), params.get("endBirthDate"));
        lqw.between(params.get("beginStartDate") != null && params.get("endStartDate") != null,
                PersonInfo::getStartDate, params.get("beginStartDate"), params.get("endStartDate"));
        lqw.orderByAsc(PersonInfo::getId);
        return lqw;
    }

    @Override
    public Integer insertByBo(PersonInfoBo bo) {
        PersonInfo add = MapstructUtils.convert(bo, PersonInfo.class);
        validEntityBeforeSave(add);
        add.setEduExperience(JSONObject.toJSONString(bo.getEduExperienceList()));
        add.setClinicalExperience(JSONObject.toJSONString(bo.getClinicalExperienceList()));
        add.setWorkExperience(JSONObject.toJSONString(bo.getWorkExperienceList()));
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return add.getId();
    }

    @Override
    public Boolean updateByBo(PersonInfoBo bo) {
        PersonInfo update = MapstructUtils.convert(bo, PersonInfo.class);
        validEntityBeforeSave(update);
        update.setEduExperience(JSONObject.toJSONString(bo.getEduExperienceList()));
        update.setClinicalExperience(JSONObject.toJSONString(bo.getClinicalExperienceList()));
        update.setWorkExperience(JSONObject.toJSONString(bo.getWorkExperienceList()));
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(PersonInfo entity) {

    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Integer> ids, Boolean isValid) {
        if (isValid) {
            // 做一些业务上的校验,判断是否需要校验
            List<PersonInfo> list = baseMapper.selectByIds(ids);
            if (list.size() != ids.size()) {
                throw new ServiceException("您没有删除权限!");
            }
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    @Override
    public Boolean saveBatch(List<PersonInfo> list) {
        return baseMapper.insertBatch(list);
    }
}
