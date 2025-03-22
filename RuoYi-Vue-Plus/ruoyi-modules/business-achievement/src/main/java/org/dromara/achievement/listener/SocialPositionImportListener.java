package org.dromara.achievement.listener;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.po.SocialPositionPo;
import org.dromara.achievement.domain.vo.SocialPositionVo;
import org.dromara.achievement.service.ISocialPositionService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.excel.core.ExcelListener;
import org.dromara.common.excel.core.ExcelResult;

import java.util.List;
import java.util.Map;

@Slf4j
public class SocialPositionImportListener extends AnalysisEventListener<SocialPositionVo> implements ExcelListener<SocialPositionVo> {

    private final ISocialPositionService socialPositionService;
    private final Boolean isUpdateSupport;

    private int successNum = 0;
    private int failureNum = 0;
    private final StringBuilder successMsg = new StringBuilder();
    private final StringBuilder failureMsg = new StringBuilder();

    public SocialPositionImportListener(Boolean updateSupport) {
        this.socialPositionService = SpringUtils.getBean(ISocialPositionService.class);
        this.isUpdateSupport = updateSupport;
    }

    @Override
    public void invokeHeadMap(Map<Integer, String> headMap, AnalysisContext context) {
        // 校验表头逻辑（略）
    }

    @Override
    public void invoke(SocialPositionVo data, AnalysisContext analysisContext) {
        try {
            socialPositionService.save(MapstructUtils.convert(data, SocialPositionPo.class));
            successNum++;
            successMsg.append("<br/>").append(successNum).append("、社会任职 ").append(data.getExpertNameCn()).append(" 导入成功");
        } catch (Exception e) {
            failureNum++;
            String msg = "<br/>" + failureNum + "、社会任职 " + data.getExpertNameCn() + " 导入失败：";
            failureMsg.append(msg).append(e.getMessage());
            log.error(msg, e);
        }
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {

    }

    @Override
    public ExcelResult<SocialPositionVo> getExcelResult() {
        return new ExcelResult<>() {
            @Override
            public String getAnalysis() {
                if (failureNum > 0) {
                    failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
                    throw new RuntimeException(failureMsg.toString());
                } else {
                    successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
                }
                return successMsg.toString();
            }

            @Override
            public List<SocialPositionVo> getList() {
                return null;
            }

            @Override
            public List<String> getErrorList() {
                return null;
            }
        };
    }

}
