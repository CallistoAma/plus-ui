package org.dromara.achievement.listener;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.dto.PaperHandleDataDto;
import org.dromara.achievement.domain.po.AchClaimPo;
import org.dromara.achievement.domain.po.PaperHandleDataPo;
import org.dromara.achievement.domain.po.PaperOriginDataPo;
import org.dromara.achievement.domain.vo.AuthorVo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.enums.ClaimStateEnum;
import org.dromara.achievement.enums.ClaimTypeEnum;
import org.dromara.achievement.enums.PaperAuthorType;
import org.dromara.achievement.service.IAchClaimService;
import org.dromara.achievement.service.IPaperHandleDataService;
import org.dromara.achievement.service.IPaperOriginDataService;
import org.dromara.common.core.constant.CacheConstants;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.redis.utils.RedisUtils;
import org.dromara.common.satoken.utils.LoginHelper;

import java.util.*;

@Slf4j
public class PaperHandleImportListener extends AbstractAchImportListener<PaperHandleDataDto>{
    private final IPaperHandleDataService paperHandleDataService;
    private final IPaperOriginDataService paperOriginDataService;
    private final IAchClaimService achClaimService;

    protected final Map<String, Map<String, List<Long>>> cacheMap = RedisUtils.getCacheMap(CacheConstants.ACH_USER_MAP_KEY);


    // 构造函数注入需要的服务
    public PaperHandleImportListener() {
        this.paperHandleDataService = SpringUtils.getBean(IPaperHandleDataService.class);
        this.paperOriginDataService = SpringUtils.getBean(IPaperOriginDataService.class);
        this.achClaimService = SpringUtils.getBean(IAchClaimService.class);
    }

    @Override
    protected void doExtraProcessing(Object domain, PaperHandleDataDto dto) {
        PaperHandleDataPo paperHandleDataPo = (PaperHandleDataPo) domain;
        PaperOriginDataPo originOne = paperOriginDataService
            .getOne(new LambdaQueryWrapper<PaperOriginDataPo>()
                .eq(PaperOriginDataPo::getPaperTitle, dto.getPaperTitle())
                .eq(PaperOriginDataPo::getDoi, dto.getDoi()));
        if(originOne != null){
            throw new RuntimeException("论文已存在");
        }
        PaperHandleDataPo handleOne = paperHandleDataService.getOne(new LambdaQueryWrapper<PaperHandleDataPo>()
            .eq(PaperHandleDataPo::getPaperTitle, dto.getPaperTitle())
            .eq(PaperHandleDataPo::getDoi, dto.getDoi()));
        if(handleOne != null){
            throw new RuntimeException("论文已存在");
        }
        // 设置论文原始数据ID
        // 获取当前时间戳
        long currentTimeMillis = System.currentTimeMillis();
        long uniqueId = currentTimeMillis * 1000000 + successNum;  // 使用递增计数器避免冲突
        paperHandleDataPo.setPaperId(uniqueId);
        paperHandleDataPo.setAuthorsJson(getHandleAfterAuthorsList(paperHandleDataPo.getAllAuthors(),
            paperHandleDataPo.getFirstAuthors(),paperHandleDataPo.getFirstAuthorsUnits(),
            paperHandleDataPo.getCorrespondingAuthors(),paperHandleDataPo.getCorrespondingAuthorsUnits()));
        AchClaimPo achClaimPo = new AchClaimPo();
        achClaimPo.setAchTitle(dto.getPaperTitle()).setAchType(AchievementTypeEnum.PAPER.getCode())
            .setOriginDataId(uniqueId).setClaimType(ClaimTypeEnum.UNIT_CLAIM.getCode()).setStatus(ClaimStateEnum.FINISH.getDescription())
                .setUnitId(LoginHelper.getDeptId());
        achClaimService.save(achClaimPo);
    }

    @Override
    protected Class<PaperHandleDataDto> getImportDtoClass() {
        return PaperHandleDataDto.class;
    }

    @Override
    protected Object convertToDomain(PaperHandleDataDto dto) {
        return MapstructUtils.convert(dto, PaperHandleDataPo.class);
    }

    @Override
    protected void saveDomain(Object domain) {
        paperHandleDataService.save((PaperHandleDataPo) domain);
    }

    @Override
    protected Long getDomainId(Object domain) {
        return ((PaperHandleDataPo) domain).getPaperId();
    }

    @Override
    protected String getAllAuthors(PaperHandleDataDto dto) {
        return dto.getAllAuthors();
    }

    @Override
    protected List<String> getRelationAuthors(PaperHandleDataDto dto) {
        return getAllAuthorName(dto.getFirstAuthors(),dto.getCorrespondingAuthors());
    }

    @Override
    protected String getTitle(PaperHandleDataDto dto) {
        return dto.getPaperTitle();
    }

    @Override
    protected int getAchType() {
        return AchievementTypeEnum.PAPER.getCode();
    }


    // 只需要第一作者和通讯作者关联
    private List<String> getAllAuthorName(String firstAuthors, String correspondingAuthors) {
        Set<String> authorSet = new LinkedHashSet<>();
        String delimiterRegex = "[、/,，]+";
        if (firstAuthors != null && !firstAuthors.trim().isEmpty()) {
            String[] firstArray = firstAuthors.split(delimiterRegex);
            for (String author : firstArray) {
                if (!author.trim().isEmpty()) {
                    authorSet.add(author.trim());
                }
            }
        }
        if (correspondingAuthors != null && !correspondingAuthors.trim().isEmpty()) {
            String[] corrArray = correspondingAuthors.split(delimiterRegex);
            for (String author : corrArray) {
                if (!author.trim().isEmpty()) {
                    authorSet.add(author.trim());
                }
            }
        }
        return new ArrayList<>(authorSet);
    }


    private String getHandleAfterAuthorsList(String allAuthors, String firstAuthors, String firstAuthorsUnits,
                                             String correspondingAuthors, String correspondingAuthorsUnits) {
        List<String> allAuthorNames = splitAuthors(allAuthors);
        List<String> firstAuthorNames = splitAuthors(firstAuthors);
        List<String> firstAuthorUnitsList = splitAuthors(firstAuthorsUnits);
        List<String> correspondingAuthorNames = splitAuthors(correspondingAuthors);
        List<String> correspondingAuthorUnitsList = splitAuthors(correspondingAuthorsUnits);
        List<AuthorVo> authorVoList = new ArrayList<>();

        for (String author : allAuthorNames) {
            AuthorVo vo = new AuthorVo();
            vo.setName(author);
            vo.setLocation(0);

            Map<String, List<Long>> userInfo = cacheMap.get(author);
            if (userInfo != null && !userInfo.isEmpty()) {
                List<Long> orDefault = userInfo.getOrDefault(CacheConstants.ACH_USER_MAP_USERIDS, Collections.emptyList());
                if (!orDefault.isEmpty()) {
                    vo.setSysUserId(orDefault.get(0).toString());
                }
            }

            if (firstAuthorNames.contains(author)) {
                vo.setAuthorCategory(new String[]{PaperAuthorType.FIRST_AUTHOR.getDisplayName()});
                int idx = firstAuthorNames.indexOf(author);
                if (idx >= 0 && idx < firstAuthorUnitsList.size()) {
                    vo.setAddress(firstAuthorUnitsList.get(idx));
                    if (vo.getAddress().contains("厦门大学")) {
                        vo.setLocation(1);
                    }
                }
            } else if (correspondingAuthorNames.contains(author)) {
                vo.setAuthorCategory(new String[]{PaperAuthorType.CORRESPONDING_AUTHOR.getDisplayName()});
                int idx = correspondingAuthorNames.indexOf(author);
                if (idx >= 0 && idx < correspondingAuthorUnitsList.size()) {
                    vo.setAddress(correspondingAuthorUnitsList.get(idx));
                    if (vo.getAddress().contains("厦门大学")) {
                        vo.setLocation(1);
                    }
                }
            } else {
                vo.setAuthorCategory(new String[]{PaperAuthorType.PARTICIPATING_AUTHOR.getDisplayName()});
            }

            authorVoList.add(vo);
        }
        return JSONObject.toJSONString(authorVoList);
    }
    // 通用安全拆分方法
    private List<String> splitAuthors(String raw) {
        if (raw == null || raw.trim().isEmpty()) return Collections.emptyList();
        return Arrays.stream(raw.split("[、/,;；,，\\s]+"))
            .map(String::trim)
            .filter(s -> !s.isEmpty())
            .toList();
    }

}
