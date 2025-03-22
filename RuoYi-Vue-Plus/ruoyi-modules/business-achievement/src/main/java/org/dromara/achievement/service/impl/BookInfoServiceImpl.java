package org.dromara.achievement.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.dto.BookInfoDto;
import org.dromara.achievement.domain.po.AchUserPo;
import org.dromara.achievement.domain.po.BookInfoPo;
import org.dromara.achievement.domain.vo.BookInfoVo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.mapper.AchUserMapper;
import org.dromara.achievement.mapper.BookInfoMapper;
import org.dromara.achievement.service.IBookInfoService;
import org.dromara.common.core.domain.event.ProcessEvent;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.helper.DataPermissionHelper;
import org.dromara.common.satoken.utils.LoginHelper;
import org.springframework.beans.BeanUtils;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class BookInfoServiceImpl extends ServiceImpl<BookInfoMapper, BookInfoPo> implements IBookInfoService {

    private final BookInfoMapper bookInfoMapper;
    private final AchUserMapper achUserMapper;
    private final ProcessHandlerService processHandlerService;


    @Override
    public TableDataInfo<BookInfoVo> queryPageList(BookInfoDto dto, PageQuery pageQuery) {
        DataPermissionHelper.setVariable("achType", AchievementTypeEnum.BOOK.getCode());
        LambdaQueryWrapper<BookInfoPo> lqw = buildQueryWrapper(dto);
        IPage<BookInfoVo> page = bookInfoMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(page);
    }

    private LambdaQueryWrapper<BookInfoPo> buildQueryWrapper(BookInfoDto dto) {
        LambdaQueryWrapper<BookInfoPo> lqw = new LambdaQueryWrapper<>();
        lqw.like(dto.getBookName() != null, BookInfoPo::getBookName, dto.getBookName())
            .like(dto.getAuthor() != null, BookInfoPo::getAuthor, dto.getAuthor())
            .like(dto.getPublisher() != null, BookInfoPo::getPublisher, dto.getPublisher())
            .eq(dto.getClaimState() != null, BookInfoPo::getClaimState, dto.getClaimState())
            .orderByDesc(BookInfoPo::getId);
        return lqw;
    }

    @Override
    public BookInfoVo queryById(Long id) {
        BookInfoPo bookInfoPo = this.getById(id);
        return MapstructUtils.convert(bookInfoPo, BookInfoVo.class);
    }

    @Override
    public boolean updateBookInfo(BookInfoDto dto) {
        BookInfoPo bookInfoPo = this.getById(dto.getId());
        if (null == bookInfoPo) {
            throw new ServiceException("未找到该书籍数据");
        }
        return bookInfoMapper.updateById(MapstructUtils.convert(dto, BookInfoPo.class)) > 0;
    }

    @Override
    public Map<String, Long> add(BookInfoDto bookInfoDto) {
        // 校验书号是否存在
        BookInfoPo po = this.getOne(Wrappers.<BookInfoPo>lambdaQuery()
            .eq(BookInfoPo::getIsbn, bookInfoDto.getIsbn()));
        if (null != po) {
            throw new ServiceException("当前书号数据已存在");
        }
        AchUserPo achUserPo = new AchUserPo();
        BookInfoPo bookInfoPo = MapstructUtils.convert(bookInfoDto, BookInfoPo.class);
        if (bookInfoMapper.insert(bookInfoPo) > 0) {
            assert bookInfoPo != null;
            List<Long> userIds = new ArrayList<>();
            List<Long> deptIds = new ArrayList<>();
            userIds.add(LoginHelper.getUserId());
            deptIds.add(LoginHelper.getDeptId());
            achUserPo.setAchType(AchievementTypeEnum.BOOK.getCode())
                .setOriginDataId(bookInfoPo.getId())
                .setUserIds(userIds)
                .setDeptIds(deptIds)
                .setAllAuthors(bookInfoPo.getAuthor())
                .setAchTitle(bookInfoPo.getBookName());
            achUserMapper.insert(achUserPo);
            return Map.of("id", bookInfoPo.getId());
        }
        return null;
    }

    @Override
    public List<BookInfoDto> exportList(BookInfoDto dto) {
        LambdaQueryWrapper<BookInfoPo> lqw = buildQueryWrapper(dto);
        List<BookInfoPo> bookInfoPos = bookInfoMapper.selectList(lqw);
        List<BookInfoDto> bookInfoDtos = new ArrayList<>();
        bookInfoPos.forEach(po -> {
            BookInfoDto bookInfoDto = new BookInfoDto();
            BeanUtils.copyProperties(po, bookInfoDto);
            bookInfoDtos.add(bookInfoDto);
        });
        return bookInfoDtos;
    }

    @Transactional
    @EventListener(condition = "#processEvent.key.startsWith('book_')")
    public void bookProcessHandler(ProcessEvent processEvent) {
        processHandlerService.handleProcess(processEvent, Long.valueOf(processEvent.getBusinessKey()), BookInfoPo.class);
    }
}
