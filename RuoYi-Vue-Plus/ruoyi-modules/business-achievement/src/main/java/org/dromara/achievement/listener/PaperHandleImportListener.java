package org.dromara.achievement.listener;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.dto.PaperHandleDataDto;
import org.dromara.achievement.domain.po.PaperHandleDataPo;
import org.dromara.achievement.service.IPaperHandleDataService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.core.utils.ValidatorUtils;
import org.dromara.common.excel.core.ExcelListener;
import org.dromara.common.excel.core.ExcelResult;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Slf4j
public class PaperHandleImportListener extends AnalysisEventListener<PaperHandleDataDto> implements ExcelListener<PaperHandleDataDto> {

    private final IPaperHandleDataService paperHandleDataService;


    private int successNum = 0;
    private int failureNum = 0;
    private final StringBuilder successMsg = new StringBuilder();
    private final StringBuilder failureMsg = new StringBuilder();

    // 构造函数注入需要的服务
    public PaperHandleImportListener() {
        this.paperHandleDataService = SpringUtils.getBean(IPaperHandleDataService.class);
    }

    /**
     * 获取 DTO 类中所有使用了 @ExcelProperty 注解的字段名
     */
    private List<String> getExcelHeaders(Class<?> clazz) {
        List<String> headers = new ArrayList<>();
        for (Field field : clazz.getDeclaredFields()) {
            ExcelProperty excelProperty = field.getAnnotation(ExcelProperty.class);
            if (excelProperty != null && excelProperty.value().length > 0) {
                headers.add(excelProperty.value()[0]); // 获取注解中的表头名称
            }
        }
        return headers;
    }

    @Override
    public void invokeHeadMap(Map<Integer, String> headMap, AnalysisContext context) {
        // 获取 DTO 类中的动态表头
        List<String> expectedHeaders = getExcelHeaders(PaperHandleDataDto.class);
        log.info("预期表头: {}", expectedHeaders);
        // 获取实际表头
        List<String> actualHeaders = new ArrayList<>(headMap.values());
        log.info("实际表头: {}", actualHeaders);

        // 校验表头
        if (!isValidHeader(expectedHeaders, actualHeaders)) {
            String errMsg = "Excel 表头格式不正确，请使用正确的模板！";
            log.error(errMsg);
            failureMsg.append(errMsg);
            throw new RuntimeException(errMsg); // 抛出异常终止解析
        }
        log.debug("表头校验通过: {}", actualHeaders);
    }

    // 验证表头是否与预期表头一致
    private boolean isValidHeader(List<String> expectedHeaders, List<String> actualHeaders) {
        if (actualHeaders.size() != expectedHeaders.size()) {
            return false; // 列数不一致
        }
        for (int i = 0; i < expectedHeaders.size(); i++) {
            if (!expectedHeaders.get(i).equals(actualHeaders.get(i))) {
                return false; // 列名不一致
            }
        }
        return true; // 所有列名和顺序都一致
    }

    @Override
    public void invoke(PaperHandleDataDto paperData, AnalysisContext context) {
        try {
            // 数据校验
            ValidatorUtils.validate(paperData);
            PaperHandleDataPo dataPo = MapstructUtils.convert(paperData, PaperHandleDataPo.class);
            PaperHandleDataPo one = paperHandleDataService.getOne(new LambdaQueryWrapper<PaperHandleDataPo>().eq(PaperHandleDataPo::getPaperTitle, paperData.getPaperTitle())
                .eq(PaperHandleDataPo::getDoi, paperData.getDoi()));
            if(one != null){
                throw new RuntimeException("论文已存在");
            }
            assert dataPo != null;
            dataPo.setPaperId(-1L); // 设置论文原始数据ID -1表示是管理员直接导入的 无需认领 也没有原始论文数据
            paperHandleDataService.save(dataPo);
            successNum++;
            successMsg.append("<br/>").append(successNum).append("、论文 ").append(paperData.getPaperTitle()).append(" 导入成功");
        } catch (Exception e) {
            failureNum++;
            String msg = "<br/>" + failureNum + "、论文 " + paperData.getPaperTitle() + " 导入失败：";
            failureMsg.append(msg).append(e.getMessage());
            log.error(msg, e);
        }
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {
        log.info("所有数据解析完成，共 {} 条成功，{} 条失败。", successNum, failureNum);
    }

    @Override
    public ExcelResult<PaperHandleDataDto> getExcelResult() {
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
            public List<PaperHandleDataDto> getList() {
                return null; // 此处返回实际处理的论文数据列表
            }

            @Override
            public List<String> getErrorList() {
                return null; // 返回错误信息列表
            }
        };
    }
}
