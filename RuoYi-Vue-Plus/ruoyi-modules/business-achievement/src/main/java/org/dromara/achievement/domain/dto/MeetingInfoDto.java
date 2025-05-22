package org.dromara.achievement.domain.dto;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.dromara.achievement.domain.po.MeetingInfoPo;
import org.dromara.achievement.enums.MeetingInfoType;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;

@Data
@AutoMapper(target = MeetingInfoPo.class, reverseConvertGenerate = false)
public class MeetingInfoDto implements IClaimableDto{
    @NotNull(message = "主键不能为空", groups = {EditGroup.class})
    private Long id;

//    @NotBlank(message = "会议时间不能为空", groups = {AddGroup.class, EditGroup.class})
    private String meetingTime;

//    @NotBlank(message = "会议国家不能为空", groups = {AddGroup.class, EditGroup.class})
    private String locationCountry;

//    @NotBlank(message = "会议城市不能为空", groups = {AddGroup.class, EditGroup.class})
    private String locationCity;

//    @NotBlank(message = "会议名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String meetingName;

//    @NotNull(message = "是否国际会议不能为空", groups = {AddGroup.class, EditGroup.class})
    private Integer isInternational;

//    @NotBlank(message = "会议模式不能为空", groups = {AddGroup.class, EditGroup.class})
    private String meetingMode;

//    @NotBlank(message = "会议类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private String meetingType;

    private String organizer; // 主办单位
    private String undertaker; // 承办单位
    private Integer participantsNumber; // 参会人数
    private String attendeeName; // 姓名
    private String reportTitle; // 报告题目

    private String filler; // 填写人
    private String coOrganizer; // 协办单位
    private Integer ClaimState;
    private String remarks; // 备注

    @Override
    public String getAchTitle() {
        return meetingName;
    }

    @Override
    public String getAllAuthors() {
        return MeetingInfoType.PARTICIPANT.getLabel().equals(meetingType)?attendeeName:filler;
    }
}
