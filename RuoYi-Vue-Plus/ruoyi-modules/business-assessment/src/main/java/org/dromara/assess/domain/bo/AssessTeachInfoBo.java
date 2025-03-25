package org.dromara.assess.domain.bo;

import com.alibaba.fastjson.JSON;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.assess.domain.AssessTable;
import org.dromara.assess.domain.AssessTeachInfo;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.BaseEntity;

import java.util.Date;

/**
 * 教学工作量填写单业务对象 assess_teach_info
 *
 * @author
 * @date 2025-03-03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = AssessTeachInfo.class, reverseConvertGenerate = false)
public class AssessTeachInfoBo extends BaseEntity {

    /**
     * 序号
     */
    @NotNull(message = "序号不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 考核id
     */
    @NotNull(message = "考核id不能为空", groups = { EditGroup.class })
    private Long assessId;

    /**
     * 用户id
     */
    @NotNull(message = "用户id不能为空", groups = { EditGroup.class })
    private Long userId;

    /**
     * 课堂教学
     */
    private JSON curriculum;

    /**
     * 课外教学
     */
    private JSON extra;

    /**
     * 其他教学
     */
    private JSON other;
}
