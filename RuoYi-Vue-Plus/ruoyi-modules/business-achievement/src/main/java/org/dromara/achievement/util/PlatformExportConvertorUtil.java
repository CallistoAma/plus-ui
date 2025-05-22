package org.dromara.achievement.util;

import com.alibaba.fastjson.JSON;
import org.springframework.beans.BeanUtils;
import org.dromara.achievement.domain.vo.ResearchPlatformVo;
import org.dromara.common.core.utils.StringUtils;

import java.util.*;

/**
 * @Author : Randy Yan
 * @create 2025/4/22 15:09
 * @Description:
 */
public class PlatformExportConvertorUtil {
    public static List<ResearchPlatformVo> convert(List<ResearchPlatformVo> entityList) {
        List<ResearchPlatformVo> result = new ArrayList<>();
        for (ResearchPlatformVo entity : entityList) {
            // 先复制基础字段
            ResearchPlatformVo base = copyBaseFields(entity);
            String assessmentJson = entity.getAssessment(); // JSON 字符串
            List<Map<String, Object>> assessments;
            try {
                assessments = JSON.parseObject(assessmentJson, List.class);
            } catch (Exception e) {
                assessments = Collections.emptyList();
            }
            if (assessments != null && !assessments.isEmpty()) {
                for (Map<String, Object> ass : assessments) {
                    ResearchPlatformVo vo = new ResearchPlatformVo();
                    BeanUtils.copyProperties(base, vo); // 浅复制基础字段
                    vo.setAssessmentYear(String.valueOf(ass.get("year")));
                    vo.setAssessmentResult(String.valueOf(ass.get("result")));
                    result.add(vo);
                }
            } else {
                // 无考核数据也导出一条
                base.setAssessmentYear("");
                base.setAssessmentResult("");
                result.add(base);
            }
        }

        return result;
    }


    private static ResearchPlatformVo copyBaseFields(ResearchPlatformVo entity) {
        ResearchPlatformVo vo = new ResearchPlatformVo();
        vo.setName(entity.getName());
        vo.setAffiliatedUnit(entity.getAffiliatedUnit());
        vo.setDepartment(entity.getDepartment());
        vo.setApprovalDepartment(entity.getApprovalDepartment());
        vo.setLeader(entity.getLeader());
        vo.setApprovalDate(entity.getApprovalDate());
        vo.setClaimState(entity.getClaimState());
        vo.setRemarks(entity.getRemarks());
        // 拼接：依托单位 + 所在院系所（用分号）
        String unit = Optional.ofNullable(entity.getAffiliatedUnit()).orElse("");
        String dept = Optional.ofNullable(entity.getDepartment()).orElse("");
        vo.setAffiliatedInfo(unit + (StringUtils.isNotBlank(dept) ? ";" + dept : ""));
        return vo;
    }
}
