package org.dromara.achievement.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.dto.AchUserDto;
import org.dromara.achievement.domain.po.AchUserPo;
import org.dromara.achievement.domain.vo.AchUserVo;
import org.dromara.achievement.mapper.AchUserMapper;
import org.dromara.achievement.service.IAchUserService;
import org.dromara.achievement.util.NameUtil;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.bo.SysUserBo;
import org.dromara.system.domain.vo.SysUserVo;
import org.dromara.system.service.ISysUserService;
import org.springframework.beans.BeanUtils;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.ScheduledFuture;


/**
 * 成就用户管理服务实现
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class AchUserServiceImpl implements IAchUserService {

    private final AchUserMapper achUserMapper;

    private final ISysUserService userService;

    private final ThreadPoolTaskScheduler taskScheduler = new ThreadPoolTaskScheduler();
    private ScheduledFuture<?> scheduledTask;

    @Override
    public TableDataInfo<AchUserVo> queryPageList(AchUserDto achUserDto, PageQuery pageQuery) {
        IPage<AchUserVo> page = achUserMapper.selectAchUserVoPage(pageQuery.build(), achUserDto);
        // 返回分页结果
        return TableDataInfo.build(page);
    }


    @Override
    public AchUserVo getAchUser(Long originDataId, Integer achType) {
        return achUserMapper.getAchUserByDataIdAndAchType(originDataId, achType);
    }

    @Override
    public boolean updateAchUser(AchUserDto achUserDto) {
        return achUserMapper.updateById(MapstructUtils.convert(achUserDto, AchUserPo.class)) > 0;
    }

    @Override
    public List<AchUserVo> analyseAchUsers(List<SysUserBo> users) {
        users.forEach(user -> {
            String nickName = user.getNickName();
            if (nickName.matches("[\\u4e00-\\u9fa5]+")) {
                Set<String> pinyinNames = NameUtil.nameToEN(nickName); //增加了拼音的多种变形 便于详细的检索论文的信息
                user.setPinyinName(pinyinNames);
            }
        });
        List<AchUserVo> achUserVos = achUserMapper.selectAchUserVoByUser(users);

        // 合并相同 originDataId 和 achType 的记录
        Map<String, AchUserVo> mergedResults = new HashMap<>();
        achUserVos.forEach(achUserVo -> {
            // 创建唯一键，以 originDataId 和 achType 区分不同成果类型的合并
            String key = achUserVo.getOriginDataId() + "_" + achUserVo.getAchType();
            if (mergedResults.containsKey(key)) {
                // 如果已经存在相同的 originDataId 和 achType，则进行合并
                AchUserVo existingVo = mergedResults.get(key);
                // 初始化 userIds 和 deptIds，如果为 null
                if (existingVo.getUserIds() == null) {
                    existingVo.setUserIds(new ArrayList<>());
                }
                if (existingVo.getDeptIds() == null) {
                    existingVo.setDeptIds(new ArrayList<>());
                }
                // 将当前记录的 userId 和 deptId 添加到 userIds 和 deptIds 数组中
                if (achUserVo.getUserId() != null) {
                    existingVo.getUserIds().add(achUserVo.getUserId());
                }
                if (achUserVo.getDeptId() != null) {
                    existingVo.getDeptIds().add(achUserVo.getDeptId());
                }
                // 合并 userIds 和 deptIds
                if (achUserVo.getUserIds() != null) {
                    existingVo.getUserIds().addAll(achUserVo.getUserIds());
                }
                if (achUserVo.getDeptIds() != null) {
                    existingVo.getDeptIds().addAll(achUserVo.getDeptIds());
                }
                // 去重处理
                existingVo.setUserIds(existingVo.getUserIds().stream().distinct().toList());
                existingVo.setDeptIds(existingVo.getDeptIds().stream().distinct().toList());
            } else {
                // 新记录，初始化 userIds 和 deptIds 数组，并将自身的 userId 和 deptId 添加进去
                if (achUserVo.getUserIds() == null) {
                    achUserVo.setUserIds(new ArrayList<>());
                }
                if (achUserVo.getDeptIds() == null) {
                    achUserVo.setDeptIds(new ArrayList<>());
                }

                if (achUserVo.getUserId() != null) {
                    achUserVo.getUserIds().add(achUserVo.getUserId());
                }
                if (achUserVo.getDeptId() != null) {
                    achUserVo.getDeptIds().add(achUserVo.getDeptId());
                }

                // 清空单独的 userId 和 deptId 字段
                achUserVo.setUserId(null);
                achUserVo.setDeptId(null);

                mergedResults.put(key, achUserVo);
            }
        });
        // 返回合并后的成果信息
        return new ArrayList<>(mergedResults.values());
    }

    public boolean addAchUsers(List<AchUserDto> achUserDtos) {
        // 将 DTO 转换为 PO
        List<AchUserPo> achUserPos = MapstructUtils.convert(achUserDtos, AchUserPo.class);
        assert achUserPos != null;

        // 用于存储新插入的记录
        List<AchUserPo> newRecords = new ArrayList<>();

        // 标记操作结果
        boolean result = true;

        // 遍历每个 AchUserPo
        for (AchUserPo achUserPo : achUserPos) {
            // 根据 originDataId 和 achType 查询是否已有数据
            AchUserVo achUserVo = achUserMapper.getAchUserByDataIdAndAchType(achUserPo.getOriginDataId(), achUserPo.getAchType());
            AchUserPo existingRecord = MapstructUtils.convert(achUserVo, AchUserPo.class);
            if (existingRecord != null) {
                // 如果记录已存在，合并 userIds 和 deptIds，并去重
                List<Long> updatedUserIds = new ArrayList<>(existingRecord.getUserIds() != null ? existingRecord.getUserIds() : new ArrayList<>());
                updatedUserIds.addAll(achUserPo.getUserIds() != null ? achUserPo.getUserIds() : new ArrayList<>());
                updatedUserIds = updatedUserIds.stream().distinct().toList();  // 去重

                List<Long> updatedDeptIds = new ArrayList<>(existingRecord.getDeptIds() != null ? existingRecord.getDeptIds() : new ArrayList<>());
                updatedDeptIds.addAll(achUserPo.getDeptIds() != null ? achUserPo.getDeptIds() : new ArrayList<>());
                updatedDeptIds = updatedDeptIds.stream().distinct().toList();  // 去重

                // 更新记录的字段
                existingRecord.setUserIds(updatedUserIds);
                existingRecord.setDeptIds(updatedDeptIds);
                existingRecord.setDataSource(achUserPo.getDataSource());
                existingRecord.setAllAuthors(achUserPo.getAllAuthors());
                existingRecord.setAchTitle(achUserPo.getAchTitle());

                // 更新记录
                int updateResult = achUserMapper.updateById(existingRecord);
                if (updateResult == 0) {
                    result = false; // 如果更新失败，标记结果为 false
                }
            } else {
                // 如果记录不存在，将其加入到待插入的列表中
                newRecords.add(achUserPo);
            }
        }
        // 批量插入新记录
        if (!newRecords.isEmpty()) {
            if (!achUserMapper.insertBatch(newRecords)) {
                result = false; // 如果插入失败，标记结果为 false
            }
        }
        return result;
    }

    @EventListener
    public void handleUserCreationEvent(SysUserBo user) {
        log.info("新增用户为: {}", user.getUserName());
        List<SysUserBo> sysUserBos = new ArrayList<>();
        sysUserBos.add(user);
        List<AchUserVo> achUserVos = analyseAchUsers(sysUserBos);
        List<AchUserDto> dtos = new ArrayList<>();
        achUserVos.forEach(achUserVo -> {
            AchUserDto achUserDto = new AchUserDto();
            BeanUtils.copyProperties(achUserVo, achUserDto);
            dtos.add(achUserDto);
        });
        if(addAchUsers(dtos)){
            log.info("已经为新用户: {} 添加成果匹配信息！！", user.getNickName());
        }else {
            log.error("为新用户: {} 添加成果匹配信息失败！", user.getNickName());
        }
    }


}
