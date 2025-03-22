package org.dromara.achievement.domain.dto;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.common.mybatis.history.domain.AchEditHistoryPo;

import java.time.LocalDateTime;


@Data
@AutoMapper(target = AchEditHistoryPo.class, reverseConvertGenerate = false)
public class AchEditHistoryDto{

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
