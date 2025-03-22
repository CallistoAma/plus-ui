package org.dromara.achievement.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.achievement.domain.po.ResearchPlatformPo;

/**
 * 科研平台 VO 类
 */
@Data
@AutoMapper(target = ResearchPlatformPo.class)
public class ResearchPlatformVo {
    @ExcelIgnore
    private Long id; // 主键

    @ExcelProperty("机构名称")
    private String name; // 机构名称

    @ExcelProperty("依托单位")
    private String affiliatedUnit; // 依托单位

    @ExcelProperty("所在院系所")
    private String department; // 所在院系所

    @ExcelProperty("批准部门")
    private String approvalDepartment; // 批准部门

    @ExcelProperty("负责人")
    private String leader; // 负责人

    @ExcelProperty("批准时间")
    private String approvalDate; // 批准时间

    @ExcelIgnore
    private String assessment; // 考核情况

    @ExcelProperty("备注")
    private String remarks; // 备注
}
