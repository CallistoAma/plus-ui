package org.dromara.achievement.util;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.vo.AuthorVo;
import org.dromara.achievement.domain.vo.PaperHandleDataVo;
import org.dromara.achievement.domain.vo.PaperOriginDataVo;
import org.dromara.achievement.enums.PaperAuthorType;
import org.dromara.achievement.mapper.DictTopJournalMapper;
import org.dromara.achievement.mapper.DictUniversityMapper;
import org.dromara.achievement.service.impl.DictJCRServiceImpl;
import org.dromara.common.core.constant.CacheConstants;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.redis.utils.RedisUtils;
import org.dromara.system.domain.SysUser;
import org.dromara.system.mapper.SysUserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.*;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Slf4j
@Component
@RequiredArgsConstructor
public class PaperConverterUtil {

    private static DictJCRServiceImpl jcrService;
    private static DictUniversityMapper dictUniversityMapper;
    private static DictTopJournalMapper topJournalMapper;
    private static SysUserMapper sysUserMapper;

    protected static final Map<String, Map<String, List<Long>>> cacheMap = RedisUtils.getCacheMap(CacheConstants.ACH_USER_MAP_KEY);

    public static final String UNIVERSITY_MAP_KEY = "university_zh";

    @Autowired
    public PaperConverterUtil(DictJCRServiceImpl jrcService,
                              DictUniversityMapper dictUniversityMapper,
                              DictTopJournalMapper topJournalMapper,
                              SysUserMapper sysUserMapper) {
        PaperConverterUtil.jcrService = jrcService;
        PaperConverterUtil.dictUniversityMapper = dictUniversityMapper;
        PaperConverterUtil.topJournalMapper = topJournalMapper;
        PaperConverterUtil.sysUserMapper = sysUserMapper;
    }

    /**
     * 将 PaperHandleDataPo 转换为 PaperOriginDataPo
     *
     * @param po PaperHandleDataVo
     * @return PaperOriginDataVo
     */
    public static PaperHandleDataVo paperDataOriginToHandle(PaperOriginDataVo po) {
        if (ObjectUtils.isNull(po)) {
            return null;
        }
        PaperHandleDataVo vo = new PaperHandleDataVo();

        vo.setPaperId(po.getId());

        // 设置单位，如果 po.getUnit() 为 null，则设置为空字符串
        vo.setUnit(Optional.ofNullable(po.getUnit()).orElse(""));

        // 设置部门中心，如果 po.getDepartmentCenter() 为 null，则设置为空字符串
        vo.setDepartmentCenter(Optional.ofNullable(po.getDepartmentCenter()).orElse(""));

        // 设置论文标题，如果 po.getPaperTitle() 为 null，则设置为空字符串
        vo.setPaperTitle(Optional.ofNullable(po.getPaperTitle()).orElse(""));

        // 设置期刊名称（sourceTitle 是期刊名称），如果 po.getSourceTitle() 为 null，则设置为空字符串
        vo.setJournalName(Optional.ofNullable(po.getSourceTitle()).orElse(""));

        // 设置期刊类型（publicationType 是期刊类型），如果 po.getPublicationType() 为 null，则设置为空字符串
        vo.setJournalType(Optional.ofNullable(po.getPublicationType()).orElse(""));

        // 检查是否顶级期刊，从发表的期刊或者刊物名称来判断
        vo.setIsTopJournal(checkIfTopJournal(po.getSourceTitle()));

        // 获取 JCR 分类，并设置结果
        vo.setJcrCategory(determineJcrCategory(po.getSourceTitle(), po.getIssn()));

        // 获取影响因子，并设置结果
        vo.setImpactFactor(getImpactFactor(po.getSourceTitle(), po.getIssn()));

        // 设置文档类型，如果 po.getDocumentType() 为 null，则设置为空字符串
        vo.setDocumentType(Optional.ofNullable(po.getDocumentType()).orElse(""));

        // 设置是否由研究生发表，默认值为 false
        vo.setIsGraduatePublished(false); // 可根据需要调整为实际的判断逻辑

        // 设置论文的第一单位是否为厦门大学，从 affiliations 判断
        vo.setIsFirstUnitXmu(isFirstUnitXmu(po.getAffiliations()));

        // 设置第一单位是否包含厦门大学医学院，默认值为 false
        vo.setIsFirstUnitXmuMedical(isFirstUnitXmuMedical(po.getUnit()));

        // 设置论文的第一单位内有几个校内共同通讯单位，默认值为 0
        vo.setFirstUnitInternalCorrespondingCount(0); // 可根据需要调整为实际的逻辑

        // 设置是否厦门大学为唯一通讯单位
        vo.setIsXmuOnlyCorrespondingUnit(isXmuOnlyCorrespondingUnit(po.getReprintAddresses()));

        // 设置是否与境外机构合作，默认值为 false
        vo.setIsInternationalCollaboration(isInternationalCollaboration(po.getAddresses()));

        // 设置第一作者，如果 po.getAuthorFullNames() 为 null，则设置为空字符串
        vo.setFirstAuthors(getFirstAuthor(po.getAuthorFullNames()));

        // 设置第一作者的第一单位，如果 po.getAddresses() 或 po.getAffiliations() 为 null，则设置为空字符串
        vo.setFirstAuthorsUnits(getFirstAuthorUnit(po.getAddresses(), po.getAffiliations()));

        // 设置通讯作者，通讯作者在 po 的 reprintAddresses 中
        vo.setCorrespondingAuthors(getCorrespondingAuthors(po.getReprintAddresses(), po.getAuthors(), po.getAuthorFullNames()));

        // 设置通讯作者的第一单位，如果 po.getReprintAddresses() 为 null，则设置为空字符串
        vo.setCorrespondingAuthorsUnits(getCorrespondingAuthorsUnits(po.getReprintAddresses()));

        // 设置所有作者的姓名，如果 po.getAuthorFullNames() 为 null，则设置为空字符串
        vo.setAllAuthors(Optional.ofNullable(po.getAuthorFullNames()).orElse(""));

        // 设置论文发表的年度，如果 po.getPublicationYear() 为 null，则保持 null
        vo.setPublicationYear(getPublicationYear(String.valueOf(po.getPublicationYear())));

        // 设置论文发表的月份，如果 po.getPublicationDate() 为 null，则设置为 null
        vo.setPublicationMonth(String.valueOf(getPublicationMonth(po.getPublicationDate())));

        // 设置论文所在期刊的卷数，如果 po.getVolume() 为 null，则设置为空字符串
        vo.setVolume(Optional.ofNullable(po.getVolume()).orElse(""));

        // 设置论文所在期刊的期数，如果 po.getIssue() 为 null，则设置为空字符串
        vo.setIssue(Optional.ofNullable(po.getIssue()).orElse(""));

        // 设置论文的起始页码，如果 po.getStartPage() 为 null，则设置为“未找到”
        vo.setStartPage(po.getStartPage() != null ? po.getStartPage() : "");

        // 设置论文的结束页码，如果 po.getEndPage() 为 null，则设置为“未找到”
        vo.setEndPage(po.getEndPage() != null ? po.getEndPage() : "");

        // 设置论文的唯一标识 DOI，如果 po.getDoi() 为 null，则设置为空字符串
        vo.setDoi(Optional.ofNullable(po.getDoi()).orElse(""));

        // 设置 Web of Science 的编号，如果 po.getUniqueWosId() 为 null，则设置为空字符串
        vo.setWos(Optional.ofNullable(po.getUniqueWosId()).orElse(""));

        // 设置期刊的国际标准刊号，如果 po.getIssn() 为 null，则设置为空字符串
        vo.setIssn(Optional.ofNullable(po.getIssn()).orElse(""));

        // 设置其他备注信息
        vo.setRemarks(po.getRemarks());

        //设置作者身份列表信息（手动新增）
        vo.setAuthorsJson(Optional.ofNullable(po.getAuthorsJson()).orElse(getAuthorsList(po.getReprintAddresses(), po.getAuthors(), po.getAuthorFullNames(), po.getAddresses())));

        return vo;
    }

    /**
     * 通过论文全名获取作者身份列表信息
     *
     * @param authorFullNames  作者全名
     * @param reprintAddresses 通讯地址
     * @return 作者身份列表信息
     */
    private static String getAuthorsList(String reprintAddresses, String authorName, String authorFullNames, String addressFields) {

        String[] correspondingAuthors = getCorrespondingAuthors(reprintAddresses, authorName, authorFullNames).split(";");
        String firstAuthor = getFirstAuthor(authorFullNames);  // 第一作者
        String[] authors = Optional.ofNullable(authorFullNames).orElse("").split(";");
//        Map<String,SysUser> authorIdMap = getAuthorIdMap(authorFullNames);// 获取作者名和对应的用户id
        Map<String, String> stringStringMap = extractAuthorsAndAddresses(addressFields);
        List<AuthorVo> authorVoList = new ArrayList<>();
        for (String author : authors) {
            //每个作者前后空格去掉
            author = author.trim();
            AuthorVo authorVo = new AuthorVo();
            authorVo.setName(author);
            authorVo.setLocation(0); // 默认不是厦门大学

            Map<String, List<Long>> userInfo = cacheMap.get(author);
            if (userInfo != null && !userInfo.isEmpty()) {
                List<Long> orDefault = userInfo.getOrDefault(CacheConstants.ACH_USER_MAP_USERIDS, Collections.emptyList());
                if(!orDefault.isEmpty()){
                    authorVo.setSysUserId(orDefault.get(0).toString());
                }
            }

            if (firstAuthor.equals(author)) {
                authorVo.setAuthorCategory(new String[]{PaperAuthorType.FIRST_AUTHOR.getDisplayName()});
            } else {
                authorVo.setAuthorCategory(new String[]{PaperAuthorType.PARTICIPATING_AUTHOR.getDisplayName()});
            }
            for (String correspondingAuthor : correspondingAuthors) {
                if (correspondingAuthor.equals(author)) {
                    authorVo.setAuthorCategory(new String[]{PaperAuthorType.CORRESPONDING_AUTHOR.getDisplayName()});
                }
            }
            String finalAuthor = author;
            StringBuilder finalAddress = new StringBuilder();
            // 标记是否已经处理过第一个包含 "Xiamen Univ" 的地址
            final boolean[] isFirstAddress = {true};
            stringStringMap.forEach((k, v) -> {
                //每一个名字可能存在多个地址 所以需要原有基础上添加新的地址用;隔开
                //每一个名字匹配到的第一个地址我需要做判断里面是否包含Xiamen University
                if (k.contains(finalAuthor)) {
                    // 如果是第一个地址并且包含 "Xiamen Univ"
                    if (isFirstAddress[0]) {
                        // 拼接第一个地址
                        finalAddress.append(v).append(";");
                        // 如果地址包含 "Xiamen Univ"，设置位置
                        if (v.contains("Xiamen Univ")) {
                            authorVo.setLocation(1);
                        }
                        // 处理完第一个地址后，标记为已处理
                        isFirstAddress[0] = false;
                    } else {
                        // 后续的地址不需要判断 "Xiamen Univ"，直接拼接
                        finalAddress.append(v).append(";");
                    }
                }
            });
            authorVo.setAddress(finalAddress.toString());
            authorVoList.add(authorVo);
        }
        return JSONObject.toJSONString(authorVoList);
    }

//    /**
//     * 根据所有作者的姓名 匹配 系统对应的用户id 返回每个姓名和对应的用户id
//     */
//    public static Map<String, SysUser> getAuthorIdMap(String authorFullNames) {
//        String[] authors = Optional.ofNullable(authorFullNames).orElse("").split(";");
//        List<SysUser> sysUsers = sysUserMapper.selectList(null); // 获取所有用户信息
//        Map<Set<String>, SysUser> userMap = sysUsers.stream()
//            .filter(sysUser -> sysUser.getNickName() != null && !sysUser.getNickName().isEmpty())
//            .filter(sysUser -> sysUser.getNickName().matches("[\\u4e00-\\u9fa5]+")) // 确保 nickname 是中文字符
//            .collect(Collectors.toMap(
//                sysUser -> NameUtil.nameToEN(sysUser.getNickName()),
//                Function.identity(),
//                (existing, replacement) -> existing
//            ));
//
//        Map<String, SysUser> authorIdMap = new HashMap<>();
//        for (String author : authors) {
//            userMap.forEach((k, v) -> {
//                if (k.contains(author.trim())) {
//                    authorIdMap.put(author.trim(), v);
//                }
//            });
//        }
//        log.info("authorIdMap: {}", authorIdMap);
//        return authorIdMap;
//    }

    /**
     * 检查论文是否发表在顶级期刊
     *
     * @param sourceTitle 期刊名称
     * @return Boolean 顶级期刊判断结果
     */
    private static Boolean checkIfTopJournal(String sourceTitle) {
        if (ObjectUtils.isEmpty(sourceTitle)) {
            return null;
        }
        Integer journal = topJournalMapper.isTopJournal(sourceTitle);
        return ObjectUtils.isNotNull(journal);
    }

    /**
     * 获取期刊的 JCR 分类
     *
     * @param sourceTitle 期刊名称
     * @param issn        期刊 ISSN
     * @return JCR 分类字符串
     */
    private static String determineJcrCategory(String sourceTitle, String issn) {
        String jcrData = StringUtils.isNotEmpty(issn) ? jcrService.getJCRBySourceIssn(issn) : jcrService.getJCRBySourceTitle(sourceTitle);
        return Optional.ofNullable(jcrData).orElse("无分类");
    }

    /**
     * 获取期刊的影响因子
     *
     * @param sourceTitle 期刊名称
     * @param issn        期刊 ISSN
     * @return 期刊的影响因子
     */
    private static BigDecimal getImpactFactor(String sourceTitle, String issn) {
        return StringUtils.isNotEmpty(issn) ? jcrService.getImpactFactorByIssn(issn) : jcrService.getImpactFactorBySourceTitle(sourceTitle);
    }

    /**
     * 判断论文的第一单位是否为厦门大学
     *
     * @param affiliations 论文的单位信息
     * @return Boolean 判断结果
     */
    private static Boolean isFirstUnitXmu(String affiliations) {
        return affiliations != null && affiliations.contains("Xiamen University");
    }

    /**
     * 判断论文的第一单位是否为厦门大学医学院
     *
     * @param unit 论文的单位信息
     * @return Boolean 判断结果
     */
    private static boolean isFirstUnitXmuMedical(String unit) {
        return unit != null && unit.contains("厦门大学医学院");
    }

    /**
     * 获取论文的第一作者
     *
     * @param authorName 作者全名
     * @return 第一个作者的名字
     */
    private static String getFirstAuthor(String authorName) {
        return Optional.ofNullable(authorName)
            .map(name -> name.split(";")[0].trim())
            .orElse("");
    }

    /**
     * 获取第一作者的单位信息
     *
     * @param address     地址信息
     * @param authorUnits 作者单位信息
     * @return 第一作者的单位
     */
    private static String getFirstAuthorUnit(String address, String authorUnits) {
        // 提取第一作者的单位信息
        return Optional.ofNullable(authorUnits)
            .map(units -> units.split(";")[0].trim())
            .orElse("") + ", " + extractAddressUnit(address);
    }

    /**
     * 提取地址中的单位信息
     *
     * @param address 地址字符串
     * @return 提取的单位信息
     */
    private static String extractAddressUnit(String address) {
        if (StringUtils.isEmpty(address)) {
            return "";
        }
        String[] parts = address.split("; \\[");
        if (parts.length > 1) {
            String[] addressParts = parts[1].split("]");
            if (addressParts.length > 1) {
                return addressParts[1].split(",")[0].trim();
            }
        }
        return "";
    }

    /**
     * 获取论文的通讯作者
     *
     * @param reprintAddresses 通讯地址
     * @param name             作者姓名缩写
     * @param fullName         作者全名
     * @return 通讯作者的全名
     */
    public static String getCorrespondingAuthors(String reprintAddresses, String name, String fullName) {
        if (StringUtils.isEmpty(reprintAddresses)) {
            return "";
        }
        Map<String, String> nameMap = getNameMap(name, fullName);
        // 使用 Set 去重
        // 转回 Stream 进行后续操作
        return String.join(";", Arrays.stream(reprintAddresses.split(";"))
            .map(addr -> {
                // 如果包含 "(通讯作者)"，提取通讯作者名称并映射
                if (addr.contains("(通讯作者)")) {
                    return addr.substring(0, addr.indexOf(" (通讯作者)")).trim();
                }
                // 如果不包含 "(通讯作者)"，直接提取作者名称
                return addr.trim();
            })
//            .filter(addr -> addr.contains("(通讯作者)"))
//            .map(addr -> addr.substring(0, addr.indexOf(" (通讯作者)")).trim())
            .map(nameMap::get)
            .filter(Objects::nonNull)
            .collect(Collectors.toSet()));
    }

    /**
     * 提取作者名和地址字段
     *
     * @param addressFields 地址字段
     * @return 作者名和地址字段的映射
     */
    public static Map<String, String> extractAuthorsAndAddresses(String addressFields) {
        String addressField = Optional.ofNullable(addressFields).orElse("");
        //把地址[]中的内容提取出来 每一个[]算一个数组
        Pattern pattern = Pattern.compile("\\[([^\\]]+)\\]");
        // 创建一个列表用于存储每个匹配的数组
        List<String> result = new ArrayList<>();
        // 使用 Matcher 来匹配输入文本
        Matcher matcher = pattern.matcher(addressField);

        // 找到所有匹配的内容
        while (matcher.find()) {
            log.info("Found Author Address: {}", matcher.group(1));
            result.add(matcher.group(1));
        }

        // 提取地址部分，即去掉 [] 中的内容后剩余的部分
        String cleanedAddress = addressField.replaceAll("\\[([^\\]]+)\\]", "").trim();

        // 按分号拆分地址，得到多个地址部分
        List<String> addresses = Arrays.stream(cleanedAddress.split(";"))
            .map(String::trim)
            .filter(address -> !address.isEmpty())
            .collect(Collectors.toList());
//        // 创建一个 Map，将作者和地址按顺序匹配
        Map<String, String> authorAddressMap = new LinkedHashMap<>();
        int index = 0;

        // 遍历作者和地址的列表，构建映射关系
        for (String author : result) {
            if (index < addresses.size()) {
                authorAddressMap.put(author.trim(), addresses.get(index).trim());
                index++;
            }
        }
        log.info("authorAddressMap: {}", authorAddressMap);
        return authorAddressMap;
    }

    /**
     * 获取通讯作者的单位
     *
     * @param reprintAddresses 通讯地址
     * @return 通讯作者单位信息
     */
    private static String getCorrespondingAuthorsUnits(String reprintAddresses) {
        if (StringUtils.isEmpty(reprintAddresses)) {
            return "";
        }
        return Arrays.stream(reprintAddresses.split(";"))
            .filter(addr -> addr.contains("通讯作者"))
            .map(addr -> addr.split("，")[1].split(",")[0].trim())
            .collect(Collectors.joining("/"));
    }

    /**
     * 判断是否仅厦门大学为唯一通讯单位
     *
     * @param reprintAddresses 通讯地址
     * @return Boolean 判断结果
     */
    private static Boolean isXmuOnlyCorrespondingUnit(String reprintAddresses) {
        if (StringUtils.isEmpty(reprintAddresses)) {
            return null;
        }
        return Arrays.stream(reprintAddresses.split(";"))
            .allMatch(addr -> addr.contains("厦门大学"));
    }

    /**
     * 判断论文是否与境外机构合作
     *
     * @param address 地址信息
     * @return Boolean 判断结果
     */
    private static Boolean isInternationalCollaboration(String address) {
        if (StringUtils.isEmpty(address)) {
            return null;
        }
        Pattern pattern = Pattern.compile(" (\\w*); \\[");
        Matcher matcher = pattern.matcher(address);
        while (matcher.find()) {
            if (!matcher.group(1).contains("China")) {
                return true;
            }
        }
        return !address.trim().endsWith("China");
    }

    /**
     * 获取论文的发表年份
     *
     * @param year 发表年份字符串
     * @return 处理后的年份字符串
     */
    private static String getPublicationYear(String year) {
        return Optional.ofNullable(year)
            .map(y -> y.contains(".") ? y.split("\\.")[0] : y)
            .orElse(null);
    }

    /**
     * 获取论文的发表月份
     *
     * @param publicationDate 发表日期字符串
     * @return 发表月份的数字表示
     */
    private static Integer getPublicationMonth(String publicationDate) {
        if (StringUtils.isEmpty(publicationDate)) {
            return null;
        }

        // 使用 Map.ofEntries 定义月份缩写与对应月份数字的映射
        Map<String, Integer> monthMap = Map.ofEntries(
            Map.entry("JAN", 1),
            Map.entry("FEB", 2),
            Map.entry("MAR", 3),
            Map.entry("APR", 4),
            Map.entry("MAY", 5),
            Map.entry("JUN", 6),
            Map.entry("JUL", 7),
            Map.entry("AUG", 8),
            Map.entry("SEP", 9),
            Map.entry("OCT", 10),
            Map.entry("NOV", 11),
            Map.entry("DEC", 12)
        );

        // 使用正则表达式提取月份缩写
        Pattern pattern = Pattern.compile("\\b(JAN|FEB|MAR|APR|MAY|JUN|JUL|AUG|SEP|OCT|NOV|DEC)\\b", Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(publicationDate);

        // 查找并转换月份
        if (matcher.find()) {
            String monthAbbreviation = matcher.group(1).toUpperCase();
            return monthMap.getOrDefault(monthAbbreviation, null);
        }

        // 返回 null 表示未找到匹配的月份
        return null;
    }

    /**
     * 获取作者名的缩写与全名的映射
     *
     * @param name     作者名缩写
     * @param fullName 作者全名
     * @return 缩写与全名的映射关系
     */
    private static Map<String, String> getNameMap(String name, String fullName) {
        if (StringUtils.isEmpty(name) || StringUtils.isEmpty(fullName)) {
            return Collections.emptyMap();
        }
        List<String> names = Arrays.stream(name.split(";")).map(String::trim).toList();
        List<String> fullNames = Arrays.stream(fullName.split(";")).map(String::trim).toList();
        return IntStream.range(0, Math.min(names.size(), fullNames.size()))
            .boxed()
            .collect(Collectors.toMap(
                names::get,
                fullNames::get,
                (existing, replacement) -> existing  // 如果发生冲突，保留现有值（即按照顺序保留前一个元素）
            ));
    }


//    /**
//     * 把 Page<PaperHandleDataPo> 转成 Page<PaperOriginDataPo>
//     *
//     * @param poPage Page<PaperHandleDataPo>
//     * @return {@code Page<PaperOriginDataPo> }
//     */
//    public Page<PaperOriginDataPo> convertPage(Page<PaperHandleDataPo> poPage) {
//        if (ObjectUtils.isNull(poPage)) {
//            return null;
//        }
//        Page<PaperOriginDataPo> voPage = new Page<>();
//        voPage.setCurrent(poPage.getCurrent())
//            .setSize(poPage.getSize())
//            .setTotal(poPage.getTotal())
//            .setPages(poPage.getPages())
//            .setRecords(poPage.getRecords().stream()
//                .map(this::paperDataPoToVo)
//                .collect(Collectors.toList()));
//        return voPage;
//    }

}
