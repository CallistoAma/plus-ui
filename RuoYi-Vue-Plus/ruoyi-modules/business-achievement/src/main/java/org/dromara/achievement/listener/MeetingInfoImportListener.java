package org.dromara.achievement.listener;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.po.MeetingInfoPo;
import org.dromara.achievement.domain.vo.MeetingInfoVo;
import org.dromara.achievement.service.IMeetingInfoService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.excel.core.ExcelListener;
import org.dromara.common.excel.core.ExcelResult;

import java.util.List;
import java.util.Map;

@Slf4j
public class MeetingInfoImportListener extends AnalysisEventListener<MeetingInfoVo> implements ExcelListener<MeetingInfoVo> {

    private final IMeetingInfoService meetingInfoService;
    private final Boolean isUpdateSupport;

    private int successNum = 0;
    private int failureNum = 0;
    private final StringBuilder successMsg = new StringBuilder();
    private final StringBuilder failureMsg = new StringBuilder();

    public MeetingInfoImportListener(Boolean updateSupport) {
        this.meetingInfoService = SpringUtils.getBean(IMeetingInfoService.class);
        this.isUpdateSupport = updateSupport;
    }

    @Override
    public void invokeHeadMap(Map<Integer, String> headMap, AnalysisContext context) {
        // 校验表头逻辑（略）
    }

    @Override
    public void invoke(MeetingInfoVo data, AnalysisContext analysisContext) {
        try {
            meetingInfoService.save(MapstructUtils.convert(data, MeetingInfoPo.class));
            successNum++;
            successMsg.append("<br/>").append(successNum).append("、会议信息 ").append(data.getMeetingName()).append(" 导入成功");
        } catch (Exception e) {
            failureNum++;
            String msg = "<br/>" + failureNum + "、科研平台 " + data.getMeetingName()  + " 导入失败：";
            failureMsg.append(msg).append(e.getMessage());
            log.error(msg, e);
        }
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {

    }

    @Override
    public ExcelResult<MeetingInfoVo> getExcelResult() {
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
            public List<MeetingInfoVo> getList() {
                return null;
            }

            @Override
            public List<String> getErrorList() {
                return null;
            }
        };
    }

}
