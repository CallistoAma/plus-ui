package org.dromara.achievement.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import org.dromara.achievement.domain.dto.AchUserDto;
import org.dromara.achievement.domain.vo.AchUserVo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.bo.SysUserBo;

import java.util.List;
import java.util.Map;

/**
 * 成就用户管理服务接口
 */
public interface IAchUserService {

    /**
     * 获取成就用户权限列表
     *
     * @param pageQuery 分页查询参数
     * @param achUserDto 用户查询参数
     * @return 权限分页结果
     */
    TableDataInfo<AchUserVo> queryPageList(AchUserDto achUserDto, PageQuery pageQuery);

    AchUserVo getAchUser(Long dataId, Integer achType);

    boolean updateAchUser(AchUserDto achUserDto);

    List<AchUserVo> analyseAchUsers(List<SysUserBo> users);

    boolean addAchUsers(List<AchUserDto> achUserDtos);
}
