package org.dromara.achievement.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import lombok.RequiredArgsConstructor;
import org.dromara.achievement.mapper.AchUserMapper;
import org.dromara.achievement.service.IAchDataScopeService;
import org.dromara.common.core.utils.StringUtils;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 数据权限 实现
 * <p>
 * 注意: 此Service内不允许调用标注`数据权限`注解的方法
 * 例如: deptMapper.selectList 此 selectList 方法标注了`数据权限`注解 会出现循环解析的问题
 *
 */
@RequiredArgsConstructor
@Service("adds")
public class AchDataScopeServiceImpl implements IAchDataScopeService {


    private final AchUserMapper achUserMapper;


    @Override
    public String getDataClaimedByUser(Long userId, Integer achType) {
        if(ObjectUtil.isNull(userId)){
            return "-1"; // 返回空字符串，表示无数据
        }
        // 查询该用户认领的论文ID集合
        List<Long> paperIds =  achUserMapper.getPaperIdsByUserId(userId, achType);
        // 如果 paperIds 为空，返回空字符串，避免 SQL 中出现 IN ()
        return CollUtil.isNotEmpty(paperIds) ? StringUtils.join(paperIds, ",") : "-1";
    }

    @Override
    public String getDeptDataClaim(Long deptId, Integer achType) {
        if (ObjectUtil.isNull(deptId)) {
            return "-1"; // 返回空字符串，表示无数据
        }
        // 查询该部门的所有论文ID集合
        List<Long> paperIds =  achUserMapper.getPaperIdsByDeptId(deptId, achType);
        // 如果 paperIds 不为空，拼接 ID 列表，否则返回空字符串
        return CollUtil.isNotEmpty(paperIds) ? StringUtils.join(paperIds, ",") : "-1";
    }


}
