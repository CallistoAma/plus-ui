package org.dromara.assess.domain.bo;

import com.alibaba.fastjson.JSON;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.achievement.domain.Curriculum;
import org.dromara.achievement.domain.Extra;
import org.dromara.achievement.domain.Other;
import org.dromara.assess.domain.AssessTable;
import org.dromara.assess.domain.AssessTeachInfo;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.BaseEntity;

import java.util.Date;
import java.util.List;

/**
 * 教学工作量填写单业务对象 assess_teach_info
 *
 * @author
 * @date 2025-03-03
 */
@Data
public class AssessTeachInfoBo {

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
    private List<Curriculum> curriculum;

    /**
     * 课外教学
     */
    private List<Extra> extra;

    /**
     * 其他教学
     */
    private List<Other> other;
}
