package org.dromara.achievement.service.flow;

import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.system.service.ISysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
@Slf4j
@Component("customFlowUserService")
public class CustomFlowUserService {

    @Autowired
    private ISysUserService userService;
    /**
     * 根据部门ID查询该部门中拥有“秘书”角色的用户
     */
    public String getDeptSecretary(Long deptId) {
        log.info("流程变量部门id {}" , deptId);
        if(deptId==null){
            throw new RuntimeException("流程变量部门为空或不存在，请联系管理员！");
        }
        List<Long> userIds = userService.selectUserIdsByDeptAndRole(deptId, "成果管理员");
        StringBuilder sb = new StringBuilder();
        if (userIds != null && !userIds.isEmpty()) {
            for (Long userId : userIds) {
                sb.append(userId).append(",");
            }
        }
        // 逗号分隔多个用户作为候选人
        if(StringUtils.isEmpty(sb.toString())){
            throw new RuntimeException("未找到该部门的'成果管理员'角色人员");
        }
        // 去掉最后一个逗号
        if (!sb.isEmpty()) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();

    }
}

