package org.dromara.assess.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;


@Data
@TableName("annualassess_teaching_workload")
public class Teaching {
    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    private Long assessId;

    private Long userId;

    //课堂教学工作量
    private String teaching;

    //临床实习带教及临床工作量
    private String clinical;

    //本科生导师及毕业论文指导工作量
    private String mentorship;

    //听课工作量
    private String lectureAudit;

    //其他教学相关工作量
    private String otherTeaching;

}
