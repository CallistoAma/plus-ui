package org.dromara.assess.service.impl;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import lombok.RequiredArgsConstructor;
import org.dromara.assess.domain.*;
import org.dromara.assess.domain.bo.*;
import org.dromara.assess.domain.vo.AssessAchievementInfoVo;
import org.dromara.assess.domain.vo.AssessDetailVo;
import org.dromara.assess.domain.vo.AssessPersonInfoVo;
import org.dromara.assess.domain.vo.AssessTeachInfoVo;
import org.dromara.assess.mapper.*;
import org.dromara.assess.service.IAssessDetailService;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.springframework.stereotype.Service;

import java.lang.reflect.Method;
import java.util.Optional;

/*
   考核填写
 */
@RequiredArgsConstructor
@Service
public class AssessDetailServiceImpl implements IAssessDetailService {

    private final AssessAchievementInfoMapper achievementInfoMapper;
    private final AssessPersonInfoMapper personInfoMapper;
    private final AssessTeachInfoMapper teachInfoMapper;
    private final AssessSelfAppraiseMapper appraiseMapper;
    private final AssessDetailMapper detailMapper;

    @Override
    public Boolean insertDetailByBo(AssessDetailBo bo) {
        Long userId = bo.getUserId();
        Long assessId = bo.getAssessId();
        AssessDetail detail = MapstructUtils.convert(bo, AssessDetail.class);
        AssessPersonInfoBo personInfoBo = bo.getPersonInfoBo();
        personInfoBo.setAssessId(assessId);
        personInfoBo.setUserId(userId);
        AssessPersonInfo personInfo = MapstructUtils.convert(bo, AssessPersonInfo.class);
        boolean flag1  = personInfoMapper.insert(personInfo) > 0;
        if (flag1)
            detail.setPersonInfoId(personInfo.getId());

        AssessAchievementInfoBo assessAchievementInfoBo = bo.getAchievementBo();
        assessAchievementInfoBo.setAssessId(assessId);
        assessAchievementInfoBo.setUserId(userId);
        AssessAchievementInfo achievementInfo = MapstructUtils.convert(bo, AssessAchievementInfo.class);
        boolean flag2  = achievementInfoMapper.insert(achievementInfo) > 0;
        if (flag2)
            detail.setAchievementId(achievementInfo.getId());

        AssessTeachInfoBo teachInfoBo = bo.getTeachBo();
        teachInfoBo.setAssessId(assessId);
        teachInfoBo.setUserId(userId);
        AssessTeachInfo teachInfo = MapstructUtils.convert(bo, AssessTeachInfo.class);
        boolean flag3 = teachInfoMapper.insert(teachInfo) > 0;
        if (flag3)
            detail.setTeachId(teachInfo.getId());

        AssessSelfAppraiseBo selfAppraiseBo = bo.getAssessSelfAppraiseBo();
        selfAppraiseBo.setAssessId(assessId);
        selfAppraiseBo.setUserId(userId);
        AssessSelfAppraise selfAppraise = MapstructUtils.convert(bo, AssessSelfAppraise.class);
        boolean flag4 = appraiseMapper.insert(selfAppraise) > 0;
        if (flag4)
            detail.setAssessSelfAppraiseId(selfAppraise.getId());

        boolean flag = detailMapper.updateById(detail) > 0;
        return flag;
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
        AssessAchievementInfo achievementInfo =
            Optional.ofNullable(detail.getAchievementId())
                .map(achievementInfoMapper::selectById)
                .orElse(new AssessAchievementInfo());
        AssessTeachInfo teachInfo =
            Optional.ofNullable(detail.getTeachId())
                .map(teachInfoMapper::selectById)
                .orElse(new AssessTeachInfo());
        AssessSelfAppraise selfAppraise =
            Optional.ofNullable(detail.getAssessSelfAppraiseId())
                .map(appraiseMapper::selectById)
                .orElse(new AssessSelfAppraise());
        AssessDetailVo result = MapstructUtils.convert(detail, AssessDetailVo.class);
        result.setPersonInfo(personInfo);
        result.setAchievement(achievementInfo);
        result.setAssessSelfAppraise(selfAppraise);
        result.setTeach(teachInfo);
        return result;
    }
}
