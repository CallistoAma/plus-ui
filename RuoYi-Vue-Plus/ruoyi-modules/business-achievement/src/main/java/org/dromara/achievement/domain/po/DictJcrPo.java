package org.dromara.achievement.domain.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("jcr_if")
public class DictJcrPo implements Serializable {
    @Serial
    private static final long serialVersionUID=1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    private String journal;

    private String country;


    private String issn;


    private String eissn;


    private String webOfScience;

    private Float impactFactor;

    private String category;

    //    JCR分区
    private String ifQuartile;

    private String categoryRank;
}
