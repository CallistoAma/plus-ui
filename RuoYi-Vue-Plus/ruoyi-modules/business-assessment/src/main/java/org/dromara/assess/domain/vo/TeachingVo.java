package org.dromara.assess.domain.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import jakarta.validation.Valid;
import lombok.Data;
import org.dromara.assess.domain.bo.teach.*;
import org.dromara.assess.domain.vo.teach.*;

import java.io.Serial;
import java.util.List;

@Data
public class TeachingVo {
    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    private Long assessId;

    private Long userId;

    //课堂教学工作量
    @Valid
    private ClassroomVo teaching;

    //临床实习带教及临床工作量
    @Valid
    private ClinicalVo clinical;

    //本科生导师及毕业论文指导工作量
    @Valid
    private List<SupervisionVo> mentorship;

    //听课工作量
    @Valid
    private List<CourseAuditVo> lectureAudit;

    //其他教学相关工作量
    @Valid
    private List<OtherTeachingVo> otherTeaching;
}
