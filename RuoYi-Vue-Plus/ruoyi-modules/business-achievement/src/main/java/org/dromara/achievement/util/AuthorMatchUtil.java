package org.dromara.achievement.util;

import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.po.AchUserPo;
import org.dromara.common.core.constant.CacheConstants;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.satoken.utils.LoginHelper;

import java.util.*;

/**
 * @Author : Randy Yan
 * @create 2025/4/22 18:59
 * @Description:
 */
@Slf4j
public class AuthorMatchUtil {
    /**
     * 根据作者列表和缓存，构建 AchUserPo 中的 userIds 和 deptIds 字段
     * @param authors 作者列表
     * @param relation 需要填充的 AchUserPo 实例
     * @param relationList 关系列表容器（用于批量插入）
     */
    public static void fillUserInfoAndAddRelation(List<String> authors, AchUserPo relation, List<AchUserPo> relationList,Map<String, Map<String, List<Long>>> cacheMap) {
        List<Long> userIds = new ArrayList<>();
        Set<Long> deptIds = new HashSet<>(); // 避免重复
        boolean allUnmatched = true;
        for (String author : authors) {
            Map<String, List<Long>> userInfo = cacheMap.get(author);
            if (userInfo != null && !userInfo.isEmpty()) {
                userIds.addAll(userInfo.getOrDefault(CacheConstants.ACH_USER_MAP_USERIDS, Collections.emptyList()));
                deptIds.addAll(userInfo.getOrDefault(CacheConstants.ACH_USER_MAP_DEPTIDS, Collections.emptyList()));
                allUnmatched = false;
            } else {
                log.warn("未找到匹配的用户: {}", author);
            }
        }
        if (allUnmatched) {
            deptIds.add(LoginHelper.getDeptId());
        }

        relation.setUserIds(userIds);
        relation.setDeptIds(new ArrayList<>(deptIds));
        relationList.add(relation);
    }


    /**
     * 将用顿号分割的用户字符串分割拆解为用户list
     *
     * @param authorFullNames 作者全名字段，多个作者以顿号分隔
     * @return 用户list
     */
    public static List<String> getMatchingAuthors(String authorFullNames) {
        List<String> authorResults = new ArrayList<>();
        if (StringUtils.isNotEmpty(authorFullNames)) {
            // 按照中文顿号分隔多个作者姓名
            String[] authors = authorFullNames.split("、");
            for (String author : authors) {
                String trimmedAuthor = author.trim();
                authorResults.add(trimmedAuthor);
            }
        }
        return authorResults;
    }
}
