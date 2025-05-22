package org.dromara.achievement.cache;

import jakarta.annotation.PostConstruct;
import jodd.util.StringUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.util.NameUtil;
import org.dromara.common.core.constant.CacheConstants;
import org.dromara.common.core.domain.event.SysUserEvent;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.redis.utils.RedisUtils;
import org.dromara.system.domain.SysUser;
import org.dromara.system.mapper.SysUserMapper;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Component
@Slf4j
public class UserCacheInitializer {

    private final SysUserMapper sysUserMapper;

    @PostConstruct
    public void initUserPinyinCache() {
        if (Boolean.FALSE.equals(RedisUtils.hasKey(CacheConstants.ACH_USER_MAP_KEY))) {
            log.info("Initializing username-pinyin cache to Redis");

            Map<Set<String>, SysUser> userMap = sysUserMapper
                .selectList(null)
                .stream()
                .filter(sysUser -> sysUser.getNickName() != null && !sysUser.getNickName().isEmpty())
                .filter(sysUser -> sysUser.getNickName().matches("[\\u4e00-\\u9fa5]+")) // 只保留中文名
                .collect(Collectors.toMap(
                    sysUser -> NameUtil.nameToEN(sysUser.getNickName()),
                    Function.identity(),
                    (existing, replacement) -> existing
                ));

            // 最终结构：{拼音: {userIds: [...], deptIds: [...]} }
            Map<String, Map<String, List<Long>>> userPinyinMap = new HashMap<>();

            for (Map.Entry<Set<String>, SysUser> entry : userMap.entrySet()) {
                Set<String> pinyinSet = entry.getKey();
                SysUser sysUser = entry.getValue();
                Long userId = sysUser.getUserId();
                Long deptId = sysUser.getDeptId();

                for (String pinyin : pinyinSet) {
                    userPinyinMap
                        .computeIfAbsent(pinyin, k -> {
                            Map<String, List<Long>> map = new HashMap<>();
                            map.put("userIds", new ArrayList<>());
                            map.put("deptIds", new ArrayList<>());
                            return map;
                        });
                    userPinyinMap.get(pinyin).get(CacheConstants.ACH_USER_MAP_USERIDS).add(userId);
                    userPinyinMap.get(pinyin).get(CacheConstants.ACH_USER_MAP_DEPTIDS).add(deptId);
                }
            }

            RedisUtils.setCacheMap(CacheConstants.ACH_USER_MAP_KEY, userPinyinMap);
        }
    }

    public void addUserToCache(SysUserEvent user) {
        if (user == null || StringUtils.isBlank(user.getNickName())) {
            return;
        }

        if (!user.getNickName().matches("[\\u4e00-\\u9fa5]+")) {
            return; // 非中文名跳过
        }

        Set<String> pinyinSet = NameUtil.nameToEN(user.getNickName());
        List<Long> userIds = List.of(user.getUserId());
        List<Long> deptIds = List.of(user.getDeptId());

        for (String pinyin : pinyinSet) {
            Map<String, List<Long>> map = RedisUtils.getCacheMapValue(CacheConstants.ACH_USER_MAP_KEY, pinyin);
            if (map == null) {
                map = new HashMap<>();
                map.put(CacheConstants.ACH_USER_MAP_USERIDS, userIds);
                map.put(CacheConstants.ACH_USER_MAP_DEPTIDS, deptIds);
            }

            if (!map.get(CacheConstants.ACH_USER_MAP_USERIDS).isEmpty()) {
                map.get(CacheConstants.ACH_USER_MAP_USERIDS).add(user.getUserId());
            }
            if (!map.get(CacheConstants.ACH_USER_MAP_DEPTIDS).isEmpty()) {
                map.get(CacheConstants.ACH_USER_MAP_DEPTIDS).add(user.getDeptId());
            }

            RedisUtils.setCacheMapValue(CacheConstants.ACH_USER_MAP_KEY, pinyin, map);
        }

        log.info("已将用户 {} 的拼音添加到缓存中", user.getNickName());
    }

    public void removeUserFromCache(SysUserEvent user) {
        if (user == null || StringUtils.isBlank(user.getNickName())) {
            return;
        }

        if (!user.getNickName().matches("[\\u4e00-\\u9fa5]+")) {
            return; // 非中文名跳过
        }

        Set<String> pinyinSet = NameUtil.nameToEN(user.getNickName());

        for (String pinyin : pinyinSet) {
            Map<String, List<Long>> map = RedisUtils.getCacheMapValue(CacheConstants.ACH_USER_MAP_KEY, pinyin);
            if (map != null) {
                List<Long> userIds = map.getOrDefault(CacheConstants.ACH_USER_MAP_USERIDS, new ArrayList<>());
                List<Long> deptIds = map.getOrDefault(CacheConstants.ACH_USER_MAP_DEPTIDS, new ArrayList<>());
                if(!userIds.isEmpty())
                    userIds.remove(user.getUserId());
                if(!deptIds.isEmpty())
                    deptIds.remove(user.getDeptId());
                // 如果两个都清空了，说明这个拼音没有绑定的用户了，可以删掉整个 entry
                if (userIds.isEmpty() && deptIds.isEmpty()) {
                    RedisUtils.delCacheMapValue(CacheConstants.ACH_USER_MAP_KEY, pinyin);
                } else {
                    // 否则重新更新
                    map.put(CacheConstants.ACH_USER_MAP_USERIDS, userIds);
                    map.put(CacheConstants.ACH_USER_MAP_DEPTIDS, deptIds);
                    RedisUtils.setCacheMapValue(CacheConstants.ACH_USER_MAP_KEY, pinyin, map);
                }
            }
        }

        log.info("已将用户 {} 的拼音从缓存中移除", user.getNickName());
    }




}
