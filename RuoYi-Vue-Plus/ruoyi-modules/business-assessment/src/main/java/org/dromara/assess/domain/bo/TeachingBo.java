package org.dromara.assess.domain.bo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import jakarta.validation.Valid;
import lombok.Data;
import org.dromara.assess.domain.bo.teach.*;

import java.io.Serial;
import java.util.List;

@Data
public class TeachingBo {
    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    private Long assessId;

    private Long userId;

    //课堂教学工作量
    @Valid
    private ClassroomBo teaching;

    //临床实习带教及临床工作量
    @Valid
    private ClinicalBo clinical;

    //本科生导师及毕业论文指导工作量
    @Valid
    private List<SupervisionBo> mentorship;

    //听课工作量
    @Valid
    private List<CourseAuditBo> lectureAudit;

    //其他教学相关工作量
    @Valid
    private List<OtherTeachingBo> otherTeaching;
}
