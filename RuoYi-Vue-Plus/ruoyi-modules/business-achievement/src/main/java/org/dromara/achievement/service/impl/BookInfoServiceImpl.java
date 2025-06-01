package org.dromara.achievement.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.compress.utils.Lists;
import org.dromara.achievement.domain.dto.BookInfoDto;
import org.dromara.achievement.domain.po.AchClaimPo;
import org.dromara.achievement.domain.po.AchUserPo;
import org.dromara.achievement.domain.po.AwardPo;
import org.dromara.achievement.domain.po.BookInfoPo;
import org.dromara.achievement.domain.vo.AwardVo;
import org.dromara.achievement.domain.vo.BookInfoVo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.annotation.AutoClaim;
import org.dromara.achievement.mapper.AchClaimMapper;
import org.dromara.achievement.mapper.AchUserMapper;
import org.dromara.achievement.mapper.BookInfoMapper;
import org.dromara.achievement.service.IAchDataScopeService;
import org.dromara.achievement.service.IBookInfoService;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.helper.DataPermissionHelper;
import org.dromara.output.service.IOutputService;
import org.springframework.beans.BeanUtils;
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
    private final AchClaimMapper achClaimMapper;
    private final IOutputService iOutputService;
    private final IAchDataScopeService achDataScopeService;


    @Override
    public TableDataInfo<BookInfoVo> queryPageList(BookInfoDto dto, PageQuery pageQuery) {
        LambdaQueryWrapper<BookInfoPo> lqw = buildQueryWrapper(dto);
        IPage<BookInfoVo> page = bookInfoMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(page);
    }

    private LambdaQueryWrapper<BookInfoPo> buildQueryWrapper(BookInfoDto dto) {
        List<Long> ids = achDataScopeService.getUserAchievementIds(AchievementTypeEnum.BOOK);
        LambdaQueryWrapper<BookInfoPo> lqw = new LambdaQueryWrapper<>();
        lqw.like(dto.getBookName() != null, BookInfoPo::getBookName, dto.getBookName())
            .like(dto.getAuthor() != null, BookInfoPo::getAuthor, dto.getAuthor())
            .like(dto.getPublisher() != null, BookInfoPo::getPublisher, dto.getPublisher())
            .eq(dto.getClaimState() != null, BookInfoPo::getClaimState, dto.getClaimState())
            .in(ids!=null&&!ids.isEmpty(), BookInfoPo::getId, ids)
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
    @Transactional(rollbackFor = Exception.class)
    @AutoClaim(AchievementTypeEnum.BOOK)
    public Map<String, Long> add(BookInfoDto bookInfoDto) {
        // 校验书号是否存在
        BookInfoPo po = this.getOne(Wrappers.<BookInfoPo>lambdaQuery()
            .eq(BookInfoPo::getIsbn, bookInfoDto.getIsbn()));
        if (null != po) {
            throw new ServiceException("当前书号数据已存在");
        }
        BookInfoPo bookInfoPo = MapstructUtils.convert(bookInfoDto, BookInfoPo.class);
        bookInfoMapper.insert(bookInfoPo);
        return Map.of("id", bookInfoPo.getId());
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

    @Override
    @Transactional
    public void removeAllData(List<Long> ids) {
        bookInfoMapper.deleteByIds(ids);
        achClaimMapper.delete(Wrappers.<AchClaimPo>lambdaQuery().in(AchClaimPo::getOriginDataId, ids));
        achUserMapper.delete(Wrappers.<AchUserPo>lambdaQuery().in(AchUserPo::getOriginDataId, ids));
        iOutputService.delete(AchievementTypeEnum.BOOK.getCode(),ids);
    }

    @Override
    public List<BookInfoVo> listDataByids(List<Long> ids) {
        List<BookInfoPo> page = this.listByIds(ids);
        List<BookInfoVo> resultPage = new ArrayList<>();

        List<BookInfoVo> resultList = Lists.newArrayList();
        page.forEach(po -> {
            BookInfoVo vo = new BookInfoVo();
            BeanUtils.copyProperties(po, vo);
            resultList.add(vo);
        });
        return resultList;
    }
}
