package org.dromara.common.mybatis.history.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 *
 * </p>
 *
 * @author Liu Yang
 * @since 2024-08-16
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@AutoMapper(target = AchEditHistoryPo.class)
public class AchEditHistoryVo implements Serializable {

    private static final long serialVersionUID = 1L;
    @TableId
    private Long id;

    private String tableName;

    private Long rowId;

    private Long editorId;

    private String editorName;

    private String operation;

    private Boolean recordStatus;

    private String changedData;

    private LocalDateTime editTime;

    private Long costMs;

}
