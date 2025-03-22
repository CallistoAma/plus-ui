package org.dromara.achievement.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.achievement.domain.dto.MeetingInfoDto;
import org.dromara.achievement.domain.po.MeetingInfoPo;
import org.dromara.achievement.domain.vo.MeetingInfoVo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;

import java.util.List;

public interface IMeetingInfoService extends IService<MeetingInfoPo> {
    TableDataInfo<MeetingInfoVo> queryPageList(MeetingInfoDto dto, PageQuery pageQuery);

    MeetingInfoVo queryById(Long id);

    boolean updateMeetingInfo(MeetingInfoDto dto);

    Long addMeetingInfo(MeetingInfoDto dto);

    boolean deleteMeetingInfo(Long id);

    List<MeetingInfoVo> queryList(MeetingInfoDto dto);
}
