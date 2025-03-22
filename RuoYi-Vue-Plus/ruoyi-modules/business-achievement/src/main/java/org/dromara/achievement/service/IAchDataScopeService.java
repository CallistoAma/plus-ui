package org.dromara.achievement.service;

/**
 * 成功 数据权限 服务
 *
 * @author Lion Li
 */
public interface IAchDataScopeService {


    /**
     * 获取指定用户认领的论文ID集合
     * @param userId 用户ID
     * @return 论文ID集合，以逗号分隔
     */
    String getDataClaimedByUser(Long userId,Integer achType);

    /**
     * 获取指定部门的所有论文ID集合
     * @param deptId 部门ID
     * @return 论文ID集合，以逗号分隔
     */
    String getDeptDataClaim(Long deptId,Integer achType);

}
