package org.dromara.achievement.domain.po;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
@TableName("ach_meeting_info")
public class MeetingInfoPo {
    @TableId
    private Long id; // 主键
    private String meetingTime; // 会议时间
    private String locationCountry; // 会议国家
    private String locationCity; // 会议城市
    private String meetingName; // 会议名称
    private Integer isInternational; // 是否国际会议
    private String meetingMode; // 线上/线下
    private String meetingType; // 会议类型
    private String organizer; // 主办单位
    private String undertaker; // 承办单位
    private Integer participantsNumber; // 参会人数
    private String attendeeName; // 姓名
    private String reportTitle; // 报告题目

    private String filler; // 填写人
    private String coOrganizer; // 协办单位
    private Integer ClaimState;


    private String remarks; // 备注
}
