package org.dromara.assess.domain.vo;


import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;
import org.dromara.achievement.domain.Curriculum;
import org.dromara.achievement.domain.Extra;
import org.dromara.achievement.domain.Other;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;


@Data
@ExcelIgnoreUnannotated
public class AssessTeachInfoVo implements Serializable {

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
     * 课堂教学
     */
    @ExcelProperty(value = "课堂教学")
    private List<Curriculum> curriculum;

    /**
     * 课外教学
     */
    @ExcelProperty(value = "课外教学")
    private List<Extra> extra;

    /**
     * 其他教学
     */
    @ExcelProperty(value = "其他教学")
    private List<Other> other;


}
