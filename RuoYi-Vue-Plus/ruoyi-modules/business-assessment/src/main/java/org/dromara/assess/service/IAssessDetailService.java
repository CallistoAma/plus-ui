package org.dromara.assess.service;

import org.dromara.assess.domain.AssessDetail;
import org.dromara.assess.domain.bo.AssessDetailBo;
import org.dromara.assess.domain.vo.*;
import org.dromara.assess.mapper.AssessAchievementInfoMapper;
import org.dromara.assess.mapper.AssessSelfAppraiseMapper;
import org.dromara.assess.mapper.AssessTeachInfoMapper;

/**
 * 考核填写Service接口
 *
 * @author
 * @date 2025-03-03
 */
public interface IAssessDetailService {
    /**
     * 填写考核详情
     *
     * @param bo 考核详情填写页
     * @return 是否添加成功
     */
    Boolean insertDetailByBo(AssessDetailBo bo);

    /**
     * 查询考核详情填写情况
     *
     * @param id 考核详情主键
     * @return 考核详情
     */
    AssessDetailVo queryDetailById(Long id);



}
