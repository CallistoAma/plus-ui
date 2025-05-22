package org.dromara.todolist.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.toolkit.BeanUtils;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.todolist.domain.TodolistProfessorRecruit;
import org.dromara.todolist.mapper.TodolistProfessorRecruitMapper;
import org.springframework.stereotype.Service;
import org.dromara.todolist.domain.bo.TodolistProfessorDetailBo;
import org.dromara.todolist.domain.vo.TodolistProfessorDetailVo;
import org.dromara.todolist.domain.TodolistProfessorDetail;
import org.dromara.todolist.mapper.TodolistProfessorDetailMapper;
import org.dromara.todolist.service.ITodolistProfessorDetailService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 教授聘任详细信息Service业务层处理
 *
 * @author YangRong Lan
 * @date 2025-02-26
 */
@RequiredArgsConstructor
@Service
public class TodolistProfessorDetailServiceImpl implements ITodolistProfessorDetailService {

    private final TodolistProfessorDetailMapper professorDetailMapper;
    private final TodolistProfessorRecruitMapper professorRecruitMapper;

    /**
     * 查询教授聘任详细信息
     *
     * @param id 主键
     * @return 教授聘任详细信息
     */
    @Override
    public TodolistProfessorDetailVo queryById(Long id){
        return professorDetailMapper.selectVoById(id);
    }

    /**
     * 分页查询教授聘任详细信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 教授聘任详细信息分页列表
     */
    @Override
    public TableDataInfo<TodolistProfessorDetailVo> queryPageList(TodolistProfessorDetailBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TodolistProfessorDetail> lqw = buildQueryWrapper(bo);
        Page<TodolistProfessorDetailVo> result = professorDetailMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的教授聘任详细信息列表
     *
     * @param bo 查询条件
     * @return 教授聘任详细信息列表
     */
    @Override
    public List<TodolistProfessorDetailVo> queryList(TodolistProfessorDetailBo bo) {
        LambdaQueryWrapper<TodolistProfessorDetail> lqw = buildQueryWrapper(bo);
        return professorDetailMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<TodolistProfessorDetail> buildQueryWrapper(TodolistProfessorDetailBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TodolistProfessorDetail> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getName()), TodolistProfessorDetail::getName, bo.getName());
        lqw.eq(StringUtils.isNotBlank(bo.getSex()), TodolistProfessorDetail::getSex, bo.getSex());
        lqw.eq(StringUtils.isNotBlank(bo.getRegion()), TodolistProfessorDetail::getRegion, bo.getRegion());
        lqw.eq(bo.getBirthDay() != null, TodolistProfessorDetail::getBirthDay, bo.getBirthDay());
        lqw.eq(StringUtils.isNotBlank(bo.getNationality()), TodolistProfessorDetail::getNationality, bo.getNationality());
        lqw.eq(StringUtils.isNotBlank(bo.getNativePlace()), TodolistProfessorDetail::getNativePlace, bo.getNativePlace());
        lqw.eq(StringUtils.isNotBlank(bo.getPhone()), TodolistProfessorDetail::getPhone, bo.getPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getEmail()), TodolistProfessorDetail::getEmail, bo.getEmail());
        lqw.eq(StringUtils.isNotBlank(bo.getLicenseType()), TodolistProfessorDetail::getLicenseType, bo.getLicenseType());
        lqw.eq(StringUtils.isNotBlank(bo.getMaritalStatus()), TodolistProfessorDetail::getMaritalStatus, bo.getMaritalStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getContactAddress()), TodolistProfessorDetail::getContactAddress, bo.getContactAddress());
        lqw.eq(StringUtils.isNotBlank(bo.getInsider()), TodolistProfessorDetail::getInsider, bo.getInsider());
        lqw.eq(StringUtils.isNotBlank(bo.getSubject()), TodolistProfessorDetail::getSubject, bo.getSubject());
        lqw.eq(StringUtils.isNotBlank(bo.getPosition()), TodolistProfessorDetail::getPosition, bo.getPosition());
        lqw.eq(StringUtils.isNotBlank(bo.getApplyMethod()), TodolistProfessorDetail::getApplyMethod, bo.getApplyMethod());
        lqw.eq(StringUtils.isNotBlank(bo.getResearchDirection()), TodolistProfessorDetail::getResearchDirection, bo.getResearchDirection());
        lqw.eq(StringUtils.isNotBlank(bo.getHighestEducation()), TodolistProfessorDetail::getHighestEducation, bo.getHighestEducation());
        lqw.eq(StringUtils.isNotBlank(bo.getResearchPerformance1()), TodolistProfessorDetail::getResearchPerformance1, bo.getResearchPerformance1());
        lqw.eq(StringUtils.isNotBlank(bo.getResearchPerformance2()), TodolistProfessorDetail::getResearchPerformance2, bo.getResearchPerformance2());
        lqw.eq(StringUtils.isNotBlank(bo.getSocialPerformance1()), TodolistProfessorDetail::getSocialPerformance1, bo.getSocialPerformance1());
        lqw.eq(StringUtils.isNotBlank(bo.getSocialPerformance2()), TodolistProfessorDetail::getSocialPerformance2, bo.getSocialPerformance2());
        lqw.eq(StringUtils.isNotBlank(bo.getSocialPerformance3()), TodolistProfessorDetail::getSocialPerformance3, bo.getSocialPerformance3());
        lqw.eq(StringUtils.isNotBlank(bo.getSocialPerformance4()), TodolistProfessorDetail::getSocialPerformance4, bo.getSocialPerformance4());
        lqw.eq(StringUtils.isNotBlank(bo.getSelfIntroduction1()), TodolistProfessorDetail::getSelfIntroduction1, bo.getSelfIntroduction1());
        lqw.eq(StringUtils.isNotBlank(bo.getSelfIntroduction2()), TodolistProfessorDetail::getSelfIntroduction2, bo.getSelfIntroduction2());
        lqw.eq(StringUtils.isNotBlank(bo.getSelfIntroduction3()), TodolistProfessorDetail::getSelfIntroduction3, bo.getSelfIntroduction3());
        lqw.eq(StringUtils.isNotBlank(bo.getSelfIntroduction4()), TodolistProfessorDetail::getSelfIntroduction4, bo.getSelfIntroduction4());
        lqw.eq(StringUtils.isNotBlank(bo.getSelfIntroduction5()), TodolistProfessorDetail::getSelfIntroduction5, bo.getSelfIntroduction5());
        lqw.eq(StringUtils.isNotBlank(bo.getEducationBackgroundWorkExperience1()), TodolistProfessorDetail::getEducationBackgroundWorkExperience1, bo.getEducationBackgroundWorkExperience1());
        lqw.eq(StringUtils.isNotBlank(bo.getEducationBackgroundWorkExperience2()), TodolistProfessorDetail::getEducationBackgroundWorkExperience2, bo.getEducationBackgroundWorkExperience2());
        lqw.eq(StringUtils.isNotBlank(bo.getTeachingSituation1()), TodolistProfessorDetail::getTeachingSituation1, bo.getTeachingSituation1());
        lqw.eq(StringUtils.isNotBlank(bo.getTeachingSituation2()), TodolistProfessorDetail::getTeachingSituation2, bo.getTeachingSituation2());
        lqw.eq(StringUtils.isNotBlank(bo.getTeachingSituation3()), TodolistProfessorDetail::getTeachingSituation3, bo.getTeachingSituation3());
        lqw.eq(StringUtils.isNotBlank(bo.getResearchSituation1()), TodolistProfessorDetail::getResearchSituation1, bo.getResearchSituation1());
        lqw.eq(StringUtils.isNotBlank(bo.getResearchSituation2()), TodolistProfessorDetail::getResearchSituation2, bo.getResearchSituation2());
        lqw.eq(StringUtils.isNotBlank(bo.getResearchSituation3()), TodolistProfessorDetail::getResearchSituation3, bo.getResearchSituation3());
        lqw.eq(StringUtils.isNotBlank(bo.getResearchSituation4()), TodolistProfessorDetail::getResearchSituation4, bo.getResearchSituation4());
        lqw.eq(StringUtils.isNotBlank(bo.getResearchSituation5()), TodolistProfessorDetail::getResearchSituation5, bo.getResearchSituation5());
        lqw.eq(StringUtils.isNotBlank(bo.getResearchSituation6()), TodolistProfessorDetail::getResearchSituation6, bo.getResearchSituation6());
        lqw.eq(StringUtils.isNotBlank(bo.getResearchSituation7()), TodolistProfessorDetail::getResearchSituation7, bo.getResearchSituation7());
        lqw.eq(StringUtils.isNotBlank(bo.getOther1()), TodolistProfessorDetail::getOther1, bo.getOther1());
        lqw.eq(StringUtils.isNotBlank(bo.getOther2()), TodolistProfessorDetail::getOther2, bo.getOther2());
        lqw.eq(StringUtils.isNotBlank(bo.getOther3()), TodolistProfessorDetail::getOther3, bo.getOther3());
        return lqw;
    }

    /**
     * 新增教授聘任详细信息
     *
     * @param bo 教授聘任详细信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(TodolistProfessorDetailBo bo) {
        TodolistProfessorDetail add = MapstructUtils.convert(bo, TodolistProfessorDetail.class);
        validEntityBeforeSave(add);
        boolean flag = professorDetailMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改教授聘任详细信息
     *
     * @param bo 教授聘任详细信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(TodolistProfessorDetailBo bo) {
        TodolistProfessorDetail update = MapstructUtils.convert(bo, TodolistProfessorDetail.class);
        TodolistProfessorRecruit professorRecruit = new TodolistProfessorRecruit();
        BeanUtil.copyProperties(update,professorRecruit);

        validEntityBeforeSave(update);
        int res1=professorDetailMapper.updateById(update);
        int res2=professorRecruitMapper.updateById(professorRecruit);
        return  res1 > 0 && res2 > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TodolistProfessorDetail entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除教授聘任详细信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return professorDetailMapper.deleteByIds(ids) > 0;
    }
}
