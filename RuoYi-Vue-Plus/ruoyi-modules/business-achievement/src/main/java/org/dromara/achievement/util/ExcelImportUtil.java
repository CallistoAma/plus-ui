package org.dromara.achievement.util;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.context.AnalysisContext;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.importdto.PrRegistrationImportDto;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @Author : Randy Yan
 * @create 2025/4/21 15:46
 * @Description:
 */
@Slf4j
public class ExcelImportUtil {

    /**
     * 获取类上的 Excel 表头字段名
     */
    private static List<String> getExcelHeaders(Class<?> clazz) {
        List<String> headers = new ArrayList<>();
        for (Field field : clazz.getDeclaredFields()) {
            ExcelProperty excelProperty = field.getAnnotation(ExcelProperty.class);
            if (excelProperty != null && excelProperty.value().length > 0) {
                headers.add(excelProperty.value()[0]);
            }
        }
        return headers;
    }

    /**
     * 验证实际表头是否与期望表头一致
     */
    private static boolean isValidHeader(List<String> expectedHeaders, List<String> actualHeaders) {
        if (actualHeaders.size() != expectedHeaders.size()) {
            return false;
        }
        for (int i = 0; i < expectedHeaders.size(); i++) {
            if (!expectedHeaders.get(i).equals(actualHeaders.get(i))) {
                return false;
            }
        }
        return true;
    }

    /**
     * 一键校验方法，验证失败会抛异常
     */
    public static void validateHeader(Class<?> clazz, Map<Integer, String> headMap) {
        List<String> expectedHeaders = getExcelHeaders(clazz);
        log.info("预期表头: {}", expectedHeaders);
        List<String> actualHeaders = new ArrayList<>(headMap.values());
        log.info("实际表头: {}", actualHeaders);

        if (!isValidHeader(expectedHeaders, actualHeaders)) {
            String errMsg = "Excel 表头格式不正确，请使用正确的模板！";
            log.error(errMsg);
            throw new IllegalArgumentException(errMsg); // 抛出异常终止解析
        }
        log.debug("表头校验通过: {}", actualHeaders);
    }
}
