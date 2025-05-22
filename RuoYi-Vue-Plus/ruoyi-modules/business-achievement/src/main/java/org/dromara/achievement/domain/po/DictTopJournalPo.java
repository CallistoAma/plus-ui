package org.dromara.achievement.domain.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 *
 * </p>
 *
 * @author Liu Yang
 * @since 2024-07-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("dict_top_journal")
public class DictTopJournalPo implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;
    @TableId(type = IdType.AUTO)
    private Long id;

    private String journalName;

    private String publisher;

    private String issn;

    private String year;
}
