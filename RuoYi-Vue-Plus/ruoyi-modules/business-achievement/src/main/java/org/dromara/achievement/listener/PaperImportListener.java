package org.dromara.achievement.listener;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.dto.PaperOriginDataDto;
import org.dromara.achievement.domain.po.PaperOriginDataPo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.service.IPaperOriginDataService;
import org.dromara.achievement.util.PaperConverterUtil;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.core.utils.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.*;

@Slf4j
public class PaperImportListener extends  AbstractAchImportListener<PaperOriginDataDto>{
    private final IPaperOriginDataService paperOriginDataService;

    // 构造函数注入需要的服务
    public PaperImportListener() {
        this.paperOriginDataService = SpringUtils.getBean(IPaperOriginDataService.class);
    }

    @Override
    protected void doExtraProcessing(Object domain, PaperOriginDataDto dto) {
        PaperOriginDataPo paperOriginDataPo = (PaperOriginDataPo) domain;
        PaperOriginDataPo one = paperOriginDataService.getOne(new LambdaQueryWrapper<PaperOriginDataPo>()
            .eq(PaperOriginDataPo::getPaperTitle, dto.getPaperTitle())
            .eq(PaperOriginDataPo::getDoi, dto.getDoi()));
        if (one != null) {
            throw new RuntimeException("论文已存在");
        }
    }

    @Override
    protected Class<PaperOriginDataDto> getImportDtoClass() {
        return PaperOriginDataDto.class;
    }

    @Override
    protected Object convertToDomain(PaperOriginDataDto dto) {
        return MapstructUtils.convert(dto, PaperOriginDataPo.class);
    }

    @Override
    protected void saveDomain(Object domain) {
        paperOriginDataService.save((PaperOriginDataDto) domain);
    }

    @Override
    protected Long getDomainId(Object domain) {
        return ((PaperOriginDataDto) domain).getId();
    }

    @Override
    protected String getAllAuthors(PaperOriginDataDto dto) {
        return dto.getAuthorFullNames();
    }

    @Override
    protected List<String> getRelationAuthors(PaperOriginDataDto dto) {
        String firstAuthor = getFirstAuthor(dto.getAuthorFullNames()); //第一作者
        // 获取通讯作者
        String[] correspondingAuthors = PaperConverterUtil.getCorrespondingAuthors(dto.getReprintAddresses(), dto.getAuthors(), dto.getAuthorFullNames()).split(";");
        // 第一作者 和 通讯作者 合并
        List<String> authors = new ArrayList<>();
        authors.add(firstAuthor);
        authors.addAll(Arrays.asList(correspondingAuthors));
        return authors;
    }

    @Override
    protected String getTitle(PaperOriginDataDto dto) {
        return dto.getPaperTitle();
    }

    @Override
    protected int getAchType() {
        return AchievementTypeEnum.PAPER.getCode();
    }

    /**
     * 获取论文的第一作者
     *
     * @param authorFullNames 作者全名字段
     * @return 第一个作者姓名
     */
    private String getFirstAuthor(String authorFullNames) {
        if (StringUtils.isNotEmpty(authorFullNames)) {
            // 包含多个作者姓名，用分号分隔
            String[] authors = authorFullNames.split(";");
            // 获取第一个作者，去除首尾空格
            String firstAuthor = authors[0].trim();
            return firstAuthor;
        }
        return "";
    }
}
