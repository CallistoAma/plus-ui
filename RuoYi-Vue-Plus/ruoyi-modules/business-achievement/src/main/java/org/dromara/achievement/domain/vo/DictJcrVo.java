package org.dromara.achievement.domain.vo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.achievement.domain.po.DictJcrPo;
import org.dromara.achievement.domain.po.DictTopJournalPo;


@Data
@AutoMapper(target = DictJcrPo.class)
public class DictJcrVo {
    private Long id;

    private String journal;

    private String country;


    private String issn;


    private String eissn;


    private String webOfScience;

    private Float impactFactor;

    private String category;

    private String ifQuartile;

    private String categoryRank;

}
