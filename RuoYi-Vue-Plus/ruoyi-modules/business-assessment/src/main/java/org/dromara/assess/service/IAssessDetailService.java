package org.dromara.assess.service;

import org.dromara.assess.domain.AssessDetail;
import org.dromara.assess.domain.bo.AssessDetailBo;
import org.dromara.assess.domain.vo.*;
import org.dromara.assess.mapper.AssessAchievementInfoMapper;
import org.dromara.assess.mapper.AssessSelfAppraiseMapper;
import org.dromara.assess.mapper.AssessTeachInfoMapper;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;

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

    /**
     * 查看该用户的所有考核
     *
     * @param userId     当前用户
     * @return 该用户关联的考核列表
     */
    public TableDataInfo<AssessTableVo> queryListByUserId(Long userId, PageQuery pageQuery);

    /**
     * 查看该考核的所有用户
     *
     * @param assessId     当前考核
     * @return 该考核关联的所有用户列表
     */
    public TableDataInfo<AssessUserInfoVo> queryListByAssessId(Long assessId, PageQuery pageQuery);

}
