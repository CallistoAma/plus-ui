package org.dromara.achievement.domain.dto;

import com.alibaba.excel.annotation.ExcelIgnore;
import lombok.Data;

import java.util.List;

/**
 * @author Xing
 */
@Data
public class ListStandardDto {

    private List<Long> ids;

    /**
     * 类型
     */
    private String type;

    /**
     * 标准名
     */
    private String name;

    /**
     * 起草单位
     */
    private String organization;

    /**
     * 起草人
     */
    private String draftsman;



    private Integer claimState;


}
