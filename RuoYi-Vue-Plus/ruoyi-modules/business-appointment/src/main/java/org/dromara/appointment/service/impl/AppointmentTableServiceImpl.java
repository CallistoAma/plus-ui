package org.dromara.appointment.service.impl;

import cn.hutool.json.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.dromara.achievement.domain.Curriculum;
import org.dromara.achievement.domain.Extra;
import org.dromara.achievement.domain.Other;
import org.dromara.achievement.domain.po.*;
import org.dromara.achievement.mapper.*;
import org.dromara.appointment.domain.*;
import org.dromara.appointment.domain.vo.*;
import org.dromara.appointment.mapper.*;
import org.dromara.common.core.domain.R;
//import org.dromara.achievement.mapper.AwardMapper;
//import org.dromara.achievement.mapper.CurriculumMapper;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.appointment.domain.bo.AppointmentTableBo;
import org.dromara.appointment.service.IAppointmentTableService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 聘任表 Service 业务层处理
 *
 * @author
 * @date 2025-03-24
 */
@RequiredArgsConstructor
@Service
public class AppointmentTableServiceImpl implements IAppointmentTableService {
    private final AppointmentTableMapper baseMapper;
    private final PersonInfoMapper personInfoMapper ;
    private final PersonInfoServiceImpl personInfoService ;

    private final AchievementInfoMapper achievementInfoMapper;

    private final AwardMapper awardMapper;
    private final PaperOriginDataMapper paperMapper;
    private final StandardMapper standardMapper;
    private final PatentMapper patentMapper;
    private final GuidelineMapper guidelineMapper;
    private final BookInfoMapper  bookInfoMapper;

    private final TeachInfoMapper teachInfoMapper;

    private final CurriculumMapper curriculumMapper;
    private final ExtraMapper extraMapper;
    private final OtherMapper otherMapper;

    private final SelfAppraiseMapper selfAppraiseMapper;
    private final PromiseMapper promiseMapper;
    @Override
    public AppointmentTableVo queryById(Integer appointmentId) {
        return baseMapper.selectVoById(appointmentId);
    }

    @Override
    public TableDataInfo<AppointmentTableVo> queryPageList(AppointmentTableBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<AppointmentTable> lqw = buildQueryWrapper(bo);
        Page<AppointmentTableVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public TableDataInfo<AppointmentTableVo> queryPageListByPositionId(AppointmentTableBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<AppointmentTable> lqw = new LambdaQueryWrapper<>();

        lqw.eq(bo.getAppointmentId() != null, AppointmentTable::getAppointmentId, bo.getAppointmentId());
        //lqw.eq(bo.getStatus() != null, AppointmentTable::getStatus, bo.getStatus());

        lqw.eq(bo.getPositionId() != null, AppointmentTable::getPositionId, bo.getPositionId());
        // 添加按 appointmentId 倒序排序
        lqw.orderByDesc(AppointmentTable::getAppointmentId);
        Page<AppointmentTableVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public TableDataInfo<AppointmentTableVo> customPageList(AppointmentTableBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<AppointmentTable> lqw = buildQueryWrapper(bo);
        Page<AppointmentTableVo> result = baseMapper.customPageList(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public List<AppointmentTableVo> queryList(AppointmentTableBo bo) {
        return baseMapper.selectVoList(buildQueryWrapper(bo));
    }

    private LambdaQueryWrapper<AppointmentTable> buildQueryWrapper(AppointmentTableBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<AppointmentTable> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPositionId() != null, AppointmentTable::getPositionId, bo.getPositionId());
        lqw.like(StringUtils.isNotBlank(bo.getPositionName()), AppointmentTable::getPositionName, bo.getPositionName());
        lqw.like(StringUtils.isNotBlank(bo.getAppointmentType()), AppointmentTable::getAppointmentType, bo.getAppointmentType());
        lqw.like(StringUtils.isNotBlank(bo.getPositionmentType()), AppointmentTable::getPositionmentType, bo.getPositionmentType());
        lqw.eq(bo.getUserId() != null, AppointmentTable::getUserId, bo.getUserId());
        lqw.like(StringUtils.isNotBlank(bo.getUserName()), AppointmentTable::getUserName, bo.getUserName());
        lqw.eq(bo.getTeachingWorkloadId() != null, AppointmentTable::getTeachingWorkloadId, bo.getTeachingWorkloadId());
        lqw.eq(bo.getAchievementId() != null, AppointmentTable::getAchievementId, bo.getAchievementId());
        lqw.eq(bo.getSelfEvaluationId() != null, AppointmentTable::getSelfEvaluationId, bo.getSelfEvaluationId());
        lqw.eq(bo.getApplicantCommitmentId() != null, AppointmentTable::getApplicantCommitmentId, bo.getApplicantCommitmentId());
        lqw.eq(bo.getHospitalQualificationReviewId() != null, AppointmentTable::getHospitalQualificationReviewId, bo.getHospitalQualificationReviewId());
        lqw.eq(bo.getTeachingAffairsReviewId() != null, AppointmentTable::getTeachingAffairsReviewId, bo.getTeachingAffairsReviewId());
        lqw.eq(bo.getHospitalRecommendationId() != null, AppointmentTable::getHospitalRecommendationId, bo.getHospitalRecommendationId());
        lqw.eq(bo.getStatus() != null, AppointmentTable::getStatus, bo.getStatus());
        lqw.eq(bo.getStandby1() != null, AppointmentTable::getStandby1, bo.getStandby1());
        lqw.like(StringUtils.isNotBlank(bo.getStandby2()), AppointmentTable::getStandby2, bo.getStandby2());
        lqw.like(StringUtils.isNotBlank(bo.getReservedField()), AppointmentTable::getReservedField, bo.getReservedField());
        lqw.between(params.get("beginCreateTime") != null && params.get("endCreateTime") != null,
            AppointmentTable::getCreateTime, params.get("beginCreateTime"), params.get("endCreateTime"));
        lqw.orderByAsc(AppointmentTable::getAppointmentId);
        return lqw;
    }

    @Override
    public Integer insertByBo(AppointmentTableBo bo) {
        // 要判断是新聘还是续聘
        // 职位信息（教授，副教授），是申请人填写，还是系统手动判断
        AppointmentTable add = MapstructUtils.convert(bo, AppointmentTable.class);
        validEntityBeforeSave(add);
        // 判断该用户是不是已经投递过该岗位
        LambdaQueryWrapper<AppointmentTable> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(AppointmentTable::getPositionId, add.getPositionId())
            .eq(AppointmentTable::getUserId, add.getUserId()).eq(AppointmentTable::getDelFlag, 0); // 假设存在userId字段

        // 查询是否存在相同positionId和userId的记录
        boolean exists = baseMapper.exists(queryWrapper);

        if (exists) {
            // 已存在记录，不执行插入操作
            throw new RuntimeException("不能重复申请同一岗位");
        }
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setAppointmentId(add.getAppointmentId());
        }
        return add.getAppointmentId();
    }
    @Override
    public boolean checkInsertByBo(Integer positionId, Long userid){
        // 判断该用户是不是已经投递过该岗位
        LambdaQueryWrapper<AppointmentTable> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(AppointmentTable::getPositionId, positionId)
            .eq(AppointmentTable::getUserId,userid).eq(AppointmentTable::getDelFlag, 0); // 假设存在userId字段
        // 查询是否存在相同positionId和userId的记录
        boolean exists = baseMapper.exists(queryWrapper);
        if (exists) {
            // 已存在记录，不执行插入操作
            throw new RuntimeException("不能重复申请同一岗位");
        }
        return true;
    }
    @Override
    public Boolean updateByBo(AppointmentTableBo bo) {
        AppointmentTable update = MapstructUtils.convert(bo, AppointmentTable.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 聘任表实体
     */
    private void validEntityBeforeSave(AppointmentTable entity) {
        if (entity.getPositionId() == null) {
            throw new ServiceException("申请的职位id不能为空");
        }
        if (entity.getUserId() == null) {
            throw new ServiceException("用户id不能为空");
        }
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Integer> ids, Boolean isValid) {
        if (isValid) {
            List<AppointmentTable> list = baseMapper.selectByIds(ids);
            if (list.size() != ids.size()) {
                throw new ServiceException("您没有删除权限!");
            }
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    @Override
    public Boolean deleteById(Integer id) {
        return baseMapper.deleteById(id) > 0;
    }

    @Override
    public Boolean saveBatch(List<AppointmentTable> list) {
        return baseMapper.insertBatch(list);
    }


    @Override
    public R applyInfo(String appointmentId) {

        Map<String,Object> map = new HashMap<>(16);
        AppointmentTable appointmentTable = baseMapper.selectById(appointmentId);
        Integer standby1 = appointmentTable.getStandby1();
        Integer achievementId = appointmentTable.getAchievementId();
        Integer teachingWorkloadId = appointmentTable.getTeachingWorkloadId();
        Integer selfEvaluationId = appointmentTable.getSelfEvaluationId();
        Integer promiseId = appointmentTable.getApplicantCommitmentId();

        if (standby1!=null) {
            PersonInfo personInfo = personInfoMapper.selectById(standby1);
            PersonInfoVo personInfoVo = personInfoService.queryById(standby1);
            personInfoVo.setEduExperienceList(JSONObject.parseArray(personInfo.getEduExperience(), EduExperienceVo.class));
            personInfoVo.setWorkExperienceList(JSONObject.parseArray(personInfo.getWorkExperience(), WorkExperienceVo.class));
            personInfoVo.setClinicalExperienceList(JSONObject.parseArray(personInfo.getClinicalExperience(), ClinicalExperienceVo.class));

            map.put("personInfo",personInfoVo);
        }
        System.out.println("achievementId:"+achievementId);

        if (achievementId!=null) {

            AchievementInfo achievementInfo = achievementInfoMapper.selectById(achievementId);
            System.out.println("achievementInfo:"+achievementInfo.toString());
            if (achievementInfo!=null) {
                String awardAchievements = achievementInfo.getAwardAchievements();
                System.out.println("awardAchievements:"+awardAchievements);
                if (StringUtils.isNotBlank(awardAchievements)) {
                    JSONArray jsonArray = new JSONArray(awardAchievements);
                    List<AwardPo> awardPoList = awardMapper.selectByIds(jsonArray.toList(String.class));
                    System.out.println("awardPoList:"+awardPoList.toString());
                    map.put("awardPoList",awardPoList);
                }

                // 论文数据
                String papersWorks = achievementInfo.getPapersWorks();
                System.out.println("papersWorks:"+papersWorks);
                if (StringUtils.isNotBlank(papersWorks)) {
                    JSONArray jsonArray = new JSONArray(papersWorks);
                    List<PaperOriginDataPo> awardPoList = paperMapper.selectByIds(jsonArray.toList(String.class));
                    System.out.println("paperPoList:"+awardPoList.toString());
                    map.put("paperPoList",awardPoList);
                }

                //指南数据
                String projectTopics = achievementInfo.getProjectTopics();
                System.out.println("projectTopics :"+projectTopics );
                if (StringUtils.isNotBlank(projectTopics)) {
                    JSONArray jsonArray = new JSONArray(projectTopics);
                    List<GuidelinePo> guidelinePoList = guidelineMapper.selectByIds(jsonArray.toList(String.class));
                    System.out.println("GuidelinePo:"+guidelinePoList.toString());
                    map.put("guidelinePoList",guidelinePoList);
                }

                // 著作
                String platformConstruction = achievementInfo.getPlatformConstruction();
                System.out.println("platformConstruction  :"+platformConstruction  );
                if (StringUtils.isNotBlank(platformConstruction )) {
                    JSONArray jsonArray = new JSONArray(platformConstruction );
                    List<BookInfoPo> bookInfoPList = bookInfoMapper.selectByIds(jsonArray.toList(String.class));
                    System.out.println("bookInfoPList:"+bookInfoPList.toString());
                    map.put("bookInfoPoList",bookInfoPList);
                }

                // 专利
                String intellectualProperty = achievementInfo.getIntellectualProperty();
                System.out.println("intellectualProperty :"+ intellectualProperty);
                if (StringUtils.isNotBlank(intellectualProperty )) {
                    JSONArray jsonArray = new JSONArray(intellectualProperty);
                    List<PatentPo> patentList = patentMapper.selectByIds(jsonArray.toList(String.class));
                    System.out.println("patentList:"+ patentList.toString());
                    map.put("patentList", patentList);
                }

                // 标准成果
                String societyPositions = achievementInfo.getSocietyPositions();
                System.out.println("societyPositions :"+ societyPositions );
                if (StringUtils.isNotBlank(societyPositions )) {
                    JSONArray jsonArray = new JSONArray(societyPositions);
                    List<StandardPo> standardPoList = standardMapper.selectByIds(jsonArray.toList(String.class));
                    System.out.println("standardPoList:"+ standardPoList.toString());
                    map.put("standardPoList",standardPoList);
                }


            }
        }

        if (teachingWorkloadId!=null) {
            TeachInfo teachInfo = teachInfoMapper.selectById(teachingWorkloadId);
            if (teachInfo!=null) {
                String info1 = teachInfo.getInfo1();
                if (StringUtils.isNotBlank(info1)) {
                    JSONArray jsonArray = new JSONArray(info1);
                    List<Curriculum> curricula = curriculumMapper.selectByIds(jsonArray.toList(String.class));
                    map.put("curricula",curricula);
                }

                String info2 = teachInfo.getInfo2();
                if (StringUtils.isNotBlank(info2)) {
                    JSONArray jsonArray = new JSONArray(info2);
                    List<Extra> extra = extraMapper.selectByIds(jsonArray.toList(String.class));
                    map.put("extra",extra);
                }

                String info3 = teachInfo.getInfo3();
                if (StringUtils.isNotBlank(info3)) {
                    JSONArray jsonArray = new JSONArray(info3);
                    List<Other> other = otherMapper.selectByIds(jsonArray.toList(String.class));
                    map.put("other", other);
                }
            }
        }
        if (selfEvaluationId!=null) {
            SelfAppraise selfAppraise = selfAppraiseMapper.selectById(selfEvaluationId);
            map.put("selfAppraise",selfAppraise);
        }

        if (promiseId!=null) {
            Promise promise = promiseMapper.selectById(promiseId);
            map.put("promise",promise);
        }
        return R.ok("查询成功",map);
    }
}
