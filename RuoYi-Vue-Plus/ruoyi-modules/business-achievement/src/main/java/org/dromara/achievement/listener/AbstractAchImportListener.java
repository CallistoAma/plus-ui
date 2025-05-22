package org.dromara.achievement.listener;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.po.AchUserPo;
import org.dromara.achievement.mapper.AchUserMapper;
import org.dromara.achievement.util.AuthorMatchUtil;
import org.dromara.achievement.util.ExcelImportUtil;
import org.dromara.common.core.constant.CacheConstants;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.core.utils.ValidatorUtils;
import org.dromara.common.excel.core.ExcelListener;
import org.dromara.common.excel.core.ExcelResult;
import org.dromara.common.redis.utils.RedisUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @Author : Randy Yan
 * @create 2025/4/22 19:05
 * @Description:
 */
@Slf4j
public abstract class AbstractAchImportListener<T> extends AnalysisEventListener<T> implements ExcelListener<T> {

    protected final List<AchUserPo> relationList = new ArrayList<>();
    protected int successNum = 0;
    protected int failureNum = 0;
    protected final StringBuilder successMsg = new StringBuilder();
    protected final StringBuilder failureMsg = new StringBuilder();

    protected final Map<String, Map<String, List<Long>>> cacheMap = RedisUtils.getCacheMap(CacheConstants.ACH_USER_MAP_KEY);

    @Override
    public void invokeHeadMap(Map<Integer, String> headMap, AnalysisContext context) {
        ExcelImportUtil.validateHeader(getImportDtoClass(), headMap);
    }

    @Override
    public void invoke(T data, AnalysisContext context) {
        try {
            ValidatorUtils.validate(data);

            Object domain = convertToDomain(data);
            doExtraProcessing(domain, data); //钩子函数 做额外处理
            saveDomain(domain);

            AchUserPo relation = new AchUserPo();
            relation.setOriginDataId(getDomainId(domain))
                .setAchType(getAchType())
                .setAllAuthors(getAllAuthors(data))
                .setAchTitle(getTitle(data));

            List<String> authors = getRelationAuthors(data);
            AuthorMatchUtil.fillUserInfoAndAddRelation(authors, relation, relationList, cacheMap);

            successNum++;
            successMsg.append("<br/>").append(successNum).append("、").append(getTitle(data)).append(" 导入成功");

        } catch (Exception e) {
            failureNum++;
            String msg = "<br/>" + failureNum + "、" + getTitle(data) + " 导入失败：";
            failureMsg.append(msg).append(e.getMessage());
            log.error(msg, e);
        }
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {
        if (!relationList.isEmpty()) {
            SpringUtils.getBean(AchUserMapper.class).insert(relationList);
        }
    }

    @Override
    public ExcelResult<T> getExcelResult() {
        return new ExcelResult<>() {
            @Override
            public String getAnalysis() {
                if (failureNum > 0) {
                    failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条错误，详情如下：");
                    throw new RuntimeException(failureMsg.toString());
                } else {
                    successMsg.insert(0, "恭喜您，导入成功！共 " + successNum + " 条，详情如下：");
                }
                return successMsg.toString();
            }

            @Override public List<T> getList() { return null; }
            @Override public List<String> getErrorList() { return null; }
        };
    }

    protected abstract void doExtraProcessing(Object domain, T dto);
    protected abstract Class<T> getImportDtoClass();
    protected abstract Object convertToDomain(T dto);
    protected abstract void saveDomain(Object domain);
    protected abstract Long getDomainId(Object domain);
    protected abstract String getAllAuthors(T dto);
    protected abstract List<String> getRelationAuthors(T dto);
    protected abstract String getTitle(T dto);
    protected abstract int getAchType();
}

