package org.dromara.achievement.listener;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.dto.DictTopJournalDto;
import org.dromara.achievement.domain.po.DictTopJournalPo;
import org.dromara.achievement.service.IDictTopJournalService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.excel.core.ExcelListener;
import org.dromara.common.excel.core.ExcelResult;

import java.util.List;
import java.util.Map;

@Slf4j
public class TopJournalListener extends AnalysisEventListener<DictTopJournalDto> implements ExcelListener<DictTopJournalDto> {

    private final IDictTopJournalService topService;
    private final Boolean isUpdateSupport;

    private int successNum = 0;
    private int failureNum = 0;
    private final StringBuilder successMsg = new StringBuilder();
    private final StringBuilder failureMsg = new StringBuilder();

    public TopJournalListener(Boolean updateSupport) {
        this.topService = SpringUtils.getBean(IDictTopJournalService.class);
        this.isUpdateSupport = updateSupport;
    }

    @Override
    public void invokeHeadMap(Map<Integer, String> headMap, AnalysisContext context) {
        // 校验表头逻辑（略）
    }

    @Override
    public void invoke(DictTopJournalDto data, AnalysisContext context) {
        //先通过期刊获取期刊信息
        DictTopJournalDto dto = this.topService.selectJournalName(data.getJournalName());
        try {
            if (ObjectUtil.isNull(dto)) {
                DictTopJournalDto topJournalDto = new DictTopJournalDto();
                topJournalDto.setJournalName(data.getJournalName());
                topJournalDto.setPublisher(data.getPublisher());
                topJournalDto.setIssn(data.getIssn());
                topService.save(MapstructUtils.convert(topJournalDto, DictTopJournalPo.class));
                successNum++;
                successMsg.append("<br/>").append(successNum).append("、期刊名称 ").append(data.getJournalName()).append(" 导入成功");
            } else {
                if (isUpdateSupport) {
                    DictTopJournalDto topJournalDto = new DictTopJournalDto();
                    topJournalDto.setId(dto.getId());
                    topJournalDto.setJournalName(data.getJournalName());
                    topJournalDto.setPublisher(data.getPublisher());
                    topJournalDto.setIssn(data.getIssn());
                    topService.updateById(MapstructUtils.convert(topJournalDto, DictTopJournalPo.class));
                    successNum++;
                    successMsg.append("<br/>").append(successNum).append("、期刊名称 ").append(data.getJournalName()).append(" 更新成功");
                } else {
                    failureNum++;
                    failureMsg.append("<br/>").append(failureNum).append("、期刊名称 ").append(data.getJournalName()).append(" 已存在");
                }
            }
        } catch (Exception e) {
            failureNum++;
            String msg = "<br/>" + failureNum + "、期刊名称 " + data.getJournalName() + " 导入失败：";
            failureMsg.append(msg).append(e.getMessage());
            log.error(msg, e);
        }

    }


    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {

    }

    @Override
    public ExcelResult<DictTopJournalDto> getExcelResult() {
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
            public List<DictTopJournalDto> getList() {
                return null;
            }

            @Override
            public List<String> getErrorList() {
                return null;
            }
        };
    }

}
