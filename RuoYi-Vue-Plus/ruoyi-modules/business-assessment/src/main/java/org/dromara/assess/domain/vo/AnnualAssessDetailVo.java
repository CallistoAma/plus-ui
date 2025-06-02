package org.dromara.assess.domain.vo;


import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.assess.domain.entity.*;

import java.io.Serial;
import java.io.Serializable;


@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = AnnualAssessDetail.class)
public class AnnualAssessDetailVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 序号
     */
    private Long id;

    /**
     * 考核id
     */
    private Long assessId;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 考核状态
     */
    private Long assessStatus;

    //仍需转换
    /**
     * 教学工作量表
     */
    private Teaching teaching;

    /**
     * 教学成果表
     */
    private TeachingAch teachingAch;

    /**
     * 科研成果表
     */
    private Research research;

    /**
     * 平台建设及人才计划表
     */
    private Platform platform;

    /**
     * 公共服务表
     */
    private Service service;

}
