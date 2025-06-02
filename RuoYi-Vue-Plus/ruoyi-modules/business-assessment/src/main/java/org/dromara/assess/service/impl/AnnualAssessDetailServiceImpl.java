 package org.dromara.assess.service.impl;

 import com.alibaba.fastjson.JSON;
 import com.baomidou.mybatisplus.core.metadata.IPage;
 import lombok.RequiredArgsConstructor;
 import lombok.extern.slf4j.Slf4j;
 import org.dromara.assess.domain.bo.*;
 import org.dromara.assess.domain.entity.*;
 import org.dromara.assess.domain.vo.AnnualAssessDetailVo;
 import org.dromara.assess.domain.vo.AnnualAssessTableVo;
 import org.dromara.assess.domain.vo.AssessUserInfoVo;
 import org.dromara.assess.mapper.*;
 import org.dromara.assess.service.IAnnualAssessDetailService;
 import org.dromara.common.core.exception.ServiceException;
 import org.dromara.common.core.utils.MapstructUtils;
 import org.dromara.common.mybatis.core.page.PageQuery;
 import org.dromara.common.mybatis.core.page.TableDataInfo;
 import org.springframework.stereotype.Service;
 import org.springframework.transaction.annotation.Transactional;

 import java.util.Optional;

/*
   考核填写
 */
 @Slf4j
@RequiredArgsConstructor
@Service
public class AnnualAssessDetailServiceImpl implements IAnnualAssessDetailService {

    private final TeachingMapper teachingMapper;
    private final TeachingAchMapper teachingAchMapper;
    private final ResearchMapper researchMapper;
    private final PlatformMapper platformMapper;
    private final ServiceMapper serviceMapper;
    private final AnnualAssessDetailMapper detailMapper;


    @Override
    @Transactional
    public Boolean insertDetailByBo(AnnualAssessDetailBo bo) {
        Long userId = bo.getUserId();
        Long assessId = bo.getAssessId();
        log.info("接收实体为{}",bo);
        AnnualAssessDetail detail = MapstructUtils.convert(bo, AnnualAssessDetail.class);

        TeachingBo teachingBo = bo.getTeaching();
        teachingBo.setAssessId(assessId);
        teachingBo.setUserId(userId);
        Teaching teaching = boToTeaching(teachingBo);
        boolean flag1 = teachingMapper.insert(teaching) > 0;
        if(flag1){
            detail.setTeachingWorkloadId(teaching.getId());
        }
        else throw new ServiceException("教学工作量有误");

        TeachingAchBo teachingAchBo = bo.getTeachingAch();
        teachingAchBo.setAssessId(assessId);
        teachingAchBo.setUserId(userId);
        TeachingAch teachingAch = boToTeachingAch(teachingAchBo);
        boolean flag2 = teachingAchMapper.insert(teachingAch) > 0;
        if(flag2){
            detail.setTeachingSubsidyWorkloadId(teachingAch.getId());
        }
        else throw new ServiceException("教学成果有误");

        ResearchBo researchBo = bo.getResearch();
        researchBo.setAssessId(assessId);
        researchBo.setUserId(userId);
        Research research = boToResearch(researchBo);
        boolean flag3 = researchMapper.insert(research) > 0;
        if(flag3){
            detail.setResearchWorkloadId(research.getId());
        }
        else throw new ServiceException("科研成果有误");

        PlatformBo platformBo = bo.getPlatform();
        platformBo.setAssessId(assessId);
        platformBo.setUserId(userId);
        Platform platform = boToPlatform(platformBo);
        boolean flag4 = platformMapper.insert(platform) > 0;
        if(flag4){
            detail.setPlatformAndTalentSubsidyWorkloadId(platform.getId());
        }
        else throw new ServiceException("平台计划有误");

        ServiceBo serviceBo = bo.getService();
        serviceBo.setAssessId(assessId);
        serviceBo.setUserId(userId);
        org.dromara.assess.domain.entity.Service service = boToService(serviceBo);
        boolean flag5 = serviceMapper.insert(service) > 0;
        if(flag5){
            detail.setPublicServiceWorkloadId(service.getId());
        }
        else throw new ServiceException("公共服务有误");

        detail.setAssessStatus(1L);
        boolean flag = detailMapper.updateById(detail) > 0;
        return flag;
    }

    private Teaching boToTeaching(TeachingBo bo){
        Teaching teaching = new Teaching();
        teaching.setUserId(bo.getUserId());
        teaching.setAssessId(bo.getAssessId());
        log.info("课堂教学为{}",bo.getTeaching());
        teaching.setTeaching(JSON.toJSONString(bo.getTeaching()));
        teaching.setClinical(JSON.toJSONString(bo.getClinical()));
        teaching.setOtherTeaching(JSON.toJSONString(bo.getOtherTeaching()));
        teaching.setLectureAudit(JSON.toJSONString(bo.getLectureAudit()));
        teaching.setMentorship(JSON.toJSONString(bo.getMentorship()));
        return  teaching;
    }

    private TeachingAch boToTeachingAch(TeachingAchBo bo){
        TeachingAch teachingAch = new TeachingAch();
        teachingAch.setUserId(bo.getUserId());
        teachingAch.setAssessId(bo.getAssessId());
        teachingAch.setTeachProject(JSON.toJSONString(bo.getTeachProject()));
        teachingAch.setContestGuide(JSON.toJSONString(bo.getContestGuide()));
        teachingAch.setTextbook(JSON.toJSONString(bo.getTextbook()));
        teachingAch.setHonorAward(JSON.toJSONString(bo.getHonorAward()));
        return  teachingAch;
    }

    private Research boToResearch(ResearchBo bo){
        Research research = new Research();
        research.setUserId(bo.getUserId());
        research.setAssessId(bo.getAssessId());
        research.setResearchFund(JSON.toJSONString(bo.getResearchFund()));
        research.setResearchOutput(JSON.toJSONString(bo.getResearchOutput()));
        return  research;
    }

    private Platform boToPlatform(PlatformBo bo){
        Platform platform = new Platform();
        platform.setUserId(bo.getUserId());
        platform.setAssessId(bo.getAssessId());
        platform.setPlatformBase(JSON.toJSONString(bo.getPlatformBase()));
        platform.setTalentEntry(JSON.toJSONString(bo.getTalentEntry()));
        return  platform;
    }

    private org.dromara.assess.domain.entity.Service boToService(ServiceBo bo){
        org.dromara.assess.domain.entity.Service service = new org.dromara.assess.domain.entity.Service();
        service.setUserId(bo.getUserId());
        service.setAssessId(bo.getAssessId());
        service.setAdminDuty(JSON.toJSONString(bo.getAdminDuty()));
        service.setDeptService(JSON.toJSONString(bo.getDeptService()));
        service.setSchoolService(JSON.toJSONString(bo.getSchoolService()));
        service.setServiceMiss(JSON.toJSONString(bo.getServiceMiss()));
        return  service;
    }
//    //返回插入之后生成的对应id
//    public <B, E, V> E insertOneDetail(B bo, Long assessId, Long userId, BaseMapperPlus<E,V> mapper, Class<E> entityClass) {
//        if (bo == null) {
//            return  null;
//        }
//        // 反射方式设置 assessId 和 userId
//        try {
//            Method setAssessId = bo.getClass().getMethod("setAssessId", Long.class);
//            Method setUserId = bo.getClass().getMethod("setUserId", Long.class);
//            setAssessId.invoke(bo, assessId);
//            setUserId.invoke(bo, userId);
//        } catch (Exception e) {
//            throw new ServiceException("设置 assessId 或 userId 失败", e);
//        }
//
//        // 进行转换
//        E entity = MapstructUtils.convert(bo, entityClass);
//
//        // 插入数据库
//        boolean flag = mapper.insert(entity) > 0;
//        if(flag){
//            return entityClass;
//        }
//        return -1;
//    }


    @Override
    public AnnualAssessDetailVo queryDetailById(Long id) {
        AnnualAssessDetail detail =  detailMapper.selectById(id);
        Teaching teaching =
            Optional.ofNullable(detail.getTeachingWorkloadId())
                .map(teachingMapper::selectById)
                .orElse(new Teaching());
        TeachingAch teachingAch =
            Optional.ofNullable(detail.getTeachingSubsidyWorkloadId())
                .map(teachingAchMapper::selectById)
                .orElse(new TeachingAch());
        Research research =
            Optional.ofNullable(detail.getResearchWorkloadId())
                .map(researchMapper::selectById)
                .orElse(new Research());
        Platform platform =
            Optional.ofNullable(detail.getPlatformAndTalentSubsidyWorkloadId())
                .map(platformMapper::selectById)
                .orElse(new Platform());
        org.dromara.assess.domain.entity.Service service =
            Optional.ofNullable(detail.getPublicServiceWorkloadId())
                .map(serviceMapper::selectById)
                .orElse(new org.dromara.assess.domain.entity.Service());
        AnnualAssessDetailVo result = MapstructUtils.convert(detail, AnnualAssessDetailVo.class);
        result.setTeaching(teaching);
        result.setTeachingAch(teachingAch);
        result.setResearch(research);
        result.setPlatform(platform);
        result.setService(service);
//        result.setPersonInfo(personInfo);
//        result.setAchievement(achievementInfo);
//        result.setAssessSelfAppraise(selfAppraise);
//        result.setTeach(teachInfo);
        return result;
    }

    /**
     * 查看用户的所有考核
     *
     * @param userId     当前用户
     * @return 考核列表
     */
    @Override
    public TableDataInfo<AnnualAssessTableVo> queryListByUserId(Long userId, PageQuery pageQuery){
        IPage<AnnualAssessTableVo> result = detailMapper.selectDetailWithUserId(pageQuery.build(), userId);
        return TableDataInfo.build(result);
    }

    /**
     * 查看该考核的所有用户
     *
     * @param assessId     当前考核
     * @return 考核列表
     */
    @Override
    public TableDataInfo<AssessUserInfoVo> queryListByAssessId(Long assessId, PageQuery pageQuery) {
        IPage<AssessUserInfoVo> result = detailMapper.selectDetailWithAssessId(pageQuery.build(), assessId);
        return TableDataInfo.build(result);
    }
}
