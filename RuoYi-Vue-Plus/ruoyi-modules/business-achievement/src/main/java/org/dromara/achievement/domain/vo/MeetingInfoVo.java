package org.dromara.achievement.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.achievement.domain.po.MeetingInfoPo;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.annotation.ExcelEnumFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;

@Data
@AutoMapper(target = MeetingInfoPo.class)
public class MeetingInfoVo {
    @ExcelIgnore
    private Long id;

    @ExcelProperty("会议时间")
    private String meetingTime;

    @ExcelProperty("会议地点")
    private String locationCountry;

    @ExcelProperty("会议城市")
    private String locationCity;

    @ExcelProperty("会议名称")
    private String meetingName;

    @ExcelProperty(value ="是否国际会议", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "ach_is_international")
    private Integer isInternational;

    @ExcelProperty("线上/线下")
    private String meetingMode;

    @ExcelProperty("会议类型")
    private String meetingType;

    @ExcelProperty("主办单位")
    private String organizer;

    @ExcelProperty("承办单位")
    private String undertaker;

    @ExcelProperty("填写人")
    private String filler; // 填写人

    @ExcelProperty("协办单位")
    private String coOrganizer; // 协办单位

    @ExcelProperty("参会人数")
    private Integer participantsNumber;

    @ExcelProperty("参会人")
    private String attendeeName;

    @ExcelProperty("报告题目")
    private String reportTitle;

    @ExcelProperty("备注")
    private String remarks;

    @ExcelProperty(value="认领状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "ach_claim_status")
    private Integer claimState;

}
