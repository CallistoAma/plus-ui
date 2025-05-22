package org.dromara.achievement.domain.vo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.achievement.domain.po.AchClaimPo;
import org.dromara.achievement.domain.po.DictTopJournalPo;


@Data
@AutoMapper(target = DictTopJournalPo.class)
public class DictTopJournalVo {
    private Long id;

    private String journalName;

    private String publisher;

    private String issn;

    private String year;

}
