package org.dromara.achievement.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.achievement.domain.dto.BookInfoDto;
import org.dromara.achievement.domain.po.BookInfoPo;
import org.dromara.achievement.domain.vo.AwardVo;
import org.dromara.achievement.domain.vo.BookInfoVo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;

import java.util.List;
import java.util.Map;

public interface IBookInfoService extends IService<BookInfoPo> {

    TableDataInfo<BookInfoVo> queryPageList(BookInfoDto dto, PageQuery pageQuery);

    BookInfoVo queryById(Long id);

    boolean updateBookInfo(BookInfoDto dto);

    Map<String, Long> add(BookInfoDto bookInfoDto);

    List<BookInfoDto> exportList(BookInfoDto dto);

    void removeAllData(List<Long> ids);

    List<BookInfoVo> listDataByids(List<Long> ids);
}
