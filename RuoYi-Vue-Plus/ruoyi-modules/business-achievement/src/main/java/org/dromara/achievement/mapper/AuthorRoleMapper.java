package org.dromara.achievement.mapper;

/**
 * @Author : Randy Yan
 * @create 2025/4/26 15:14
 * @Description:
 */

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.dromara.achievement.domain.po.AuthorRolePo;

@Mapper
public interface AuthorRoleMapper extends BaseMapper<AuthorRolePo> {
}
