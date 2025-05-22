package org.dromara.achievement.domain.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.dromara.achievement.domain.po.SocialPositionPo;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;

import java.util.Date;
import java.util.List;

/**
 * @Author : Randy Yan
 * @create 2024/11/16 14:54
 * @Description:
 */
@Data
@AutoMapper(target = SocialPositionPo.class, reverseConvertGenerate = false)
public class SocialPositionDto implements IClaimableDto{

    private Long id;

//    @NotBlank(message = "单位不能为空", groups = {AddGroup.class, EditGroup.class})
    private String unit;

//    @NotBlank(message = "任职类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private String type;

    private String nameCn;

    private String nameEn;

    private String primarySociety;

    private String secondarySociety;

    private String department;

    private String electionTime;

    private String electionTerm;

    private String societyPosition;

    private String journalType;

    private String journalName;

    private String issn;

    private String eissn;

    private String positionEn;

    private String researchDirection;

    private String officialLink;

    private String termStartTime;

    private String termEndTime;

    private Integer claimState;

    private String remarks;

    @Override
    public String getAchTitle() {
        return nameCn;
    }

    @Override
    public String getAllAuthors() {
        return nameCn;
    }
}

