package org.dromara.assess.service.impl;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.Curriculum;
import org.dromara.achievement.domain.Extra;
import org.dromara.achievement.domain.Other;
import org.dromara.assess.domain.bo.*;
import org.dromara.assess.domain.entity.*;
import org.dromara.assess.domain.vo.*;
import org.dromara.assess.mapper.*;
import org.dromara.assess.service.IAssessDetailService;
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
public class AssessDetailServiceImpl implements IAssessDetailService {

    private final AssessAchievementInfoMapper achievementInfoMapper;
    private final AssessPersonInfoMapper personInfoMapper;
    private final AssessTeachInfoMapper teachInfoMapper;
    private final AssessSelfAppraiseMapper appraiseMapper;
    private final AssessDetailMapper detailMapper;

    @Override
    @Transactional
    public Boolean insertDetailByBo(AssessDetailBo bo) {
        Long userId = bo.getUserId();
        Long assessId = bo.getAssessId();
        AssessDetail detail = MapstructUtils.convert(bo, AssessDetail.class);
        AssessPersonInfoBo personInfoBo = bo.getPersonInfoBo();
        personInfoBo.setAssessId(assessId);
        personInfoBo.setUserId(userId);
        AssessPersonInfo personInfo = MapstructUtils.convert(personInfoBo, AssessPersonInfo.class);
        boolean flag1  = personInfoMapper.insert(personInfo) > 0;
        if (flag1)
            detail.setPersonInfoId(personInfo.getId());
        else throw new ServiceException("个人信息有误");

        AssessAchievementInfoBo assessAchievementInfoBo = bo.getAchievementBo();
        if (assessAchievementInfoBo != null) {
            assessAchievementInfoBo.setAssessId(assessId);
            assessAchievementInfoBo.setUserId(userId);
            AssessAchievementInfo achievementInfo = MapstructUtils.convert(assessAchievementInfoBo, AssessAchievementInfo.class);
            boolean flag2  = achievementInfoMapper.insert(achievementInfo) > 0;
            if (flag2) {
                detail.setAchievementId(achievementInfo.getId());
            }
            else throw new ServiceException("科研成果有误");
        }

        AssessTeachInfoBo teachInfoBo = bo.getTeachBo();
        teachInfoBo.setAssessId(assessId);
        teachInfoBo.setUserId(userId);
        AssessTeachInfo teachInfo = this.convertFromTeachBo(teachInfoBo);
        boolean flag3 = teachInfoMapper.insert(teachInfo) > 0;
        if (flag3)
            detail.setTeachId(teachInfo.getId());
        else throw new ServiceException("教学工作量有误");

        AssessSelfAppraiseBo selfAppraiseBo = bo.getAssessSelfAppraiseBo();
        selfAppraiseBo.setAssessId(assessId);
        selfAppraiseBo.setUserId(userId);
        AssessSelfAppraise selfAppraise = MapstructUtils.convert(selfAppraiseBo, AssessSelfAppraise.class);
        boolean flag4 = appraiseMapper.insert(selfAppraise) > 0;
        if (flag4)
            detail.setAssessSelfAppraiseId(selfAppraise.getId());
        else throw new ServiceException("自我评价有误");
        detail.setAssessStatus(1L);
        boolean flag = detailMapper.updateById(detail) > 0;
        return flag;
    }

    private AssessTeachInfo convertFromTeachBo(AssessTeachInfoBo bo){
        AssessTeachInfo entity = new AssessTeachInfo();
        entity.setAssessId(bo.getAssessId());
        entity.setUserId(bo.getUserId());
        entity.setCurriculum(JSON.toJSONString(bo.getCurriculum()));
        entity.setExtra(JSON.toJSONString(bo.getExtra()));
        entity.setOther(JSON.toJSONString(bo.getOther()));
        return  entity;
    }

    private AssessTeachInfoVo convertToTeachVo(AssessTeachInfo entity){
        AssessTeachInfoVo vo = new AssessTeachInfoVo();
        vo.setId(entity.getId());
        vo.setAssessId(entity.getAssessId());
        vo.setUserId(entity.getUserId());
        vo.setCurriculum(JSON.parseArray(entity.getCurriculum(),Curriculum.class));
        vo.setExtra(JSON.parseArray(entity.getExtra(), Extra.class));
        vo.setOther(JSON.parseArray(entity.getOther(), Other.class));
        return  vo;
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
    public AssessDetailVo queryDetailById(Long id) {
        AssessDetail detail =  detailMapper.selectById(id);
        AssessPersonInfo personInfo =
            Optional.ofNullable(detail.getPersonInfoId())
                .map(personInfoMapper::selectById)
                .orElse(new AssessPersonInfo());
        AssessPersonInfoVo personInfoVo = MapstructUtils.convert(personInfo,AssessPersonInfoVo.class);

        AssessAchievementInfo achievementInfo =
            Optional.ofNullable(detail.getAchievementId())
                .map(achievementInfoMapper::selectById)
                .orElse(new AssessAchievementInfo());
        AssessAchievementInfoVo achievementInfoVo = MapstructUtils.convert(achievementInfo,AssessAchievementInfoVo.class);

        AssessTeachInfo teachInfo =
            Optional.ofNullable(detail.getTeachId())
                .map(teachInfoMapper::selectById)
                .orElse(new AssessTeachInfo());
        AssessTeachInfoVo teachInfoVo = this.convertToTeachVo(teachInfo);

        log.info("后端取出数据为：{}",teachInfoMapper.selectById(detail.getTeachId()));
        log.info("教学模块数据为：{}",teachInfo);
        log.info("课堂教学数据为：{}",teachInfo.getCurriculum());
        AssessSelfAppraise selfAppraise =
            Optional.ofNullable(detail.getAssessSelfAppraiseId())
                .map(appraiseMapper::selectById)
                .orElse(new AssessSelfAppraise());
        AssessSelfAppraiseVo selfAppraiseVo = MapstructUtils.convert(selfAppraise,AssessSelfAppraiseVo.class);

        AssessDetailVo result = MapstructUtils.convert(detail, AssessDetailVo.class);
        result.setPersonInfo(personInfoVo);
        result.setAchievement(achievementInfoVo);
        result.setAssessSelfAppraise(selfAppraiseVo);
        result.setTeach(teachInfoVo);
        log.info("返回详情单为：{}",result);
        return result;
    }

    /**
     * 查看用户的所有考核
     *
     * @param userId     当前用户
     * @return 考核列表
     */
    @Override
    public TableDataInfo<AssessTableVo> queryListByUserId(Long userId, PageQuery pageQuery){
        IPage<AssessTableVo> result = detailMapper.selectDetailWithUserId(pageQuery.build(), userId);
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
