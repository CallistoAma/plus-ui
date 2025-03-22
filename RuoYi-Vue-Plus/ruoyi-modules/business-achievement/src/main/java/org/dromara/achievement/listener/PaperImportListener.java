package org.dromara.achievement.listener;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.dto.PaperOriginDataDto;
import org.dromara.achievement.domain.po.PaperOriginDataPo;
import org.dromara.achievement.domain.po.AchUserPo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.mapper.AchUserMapper;
import org.dromara.achievement.service.IPaperOriginDataService;
import org.dromara.achievement.util.NameUtil;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.core.utils.ValidatorUtils;
import org.dromara.common.excel.core.ExcelListener;
import org.dromara.common.excel.core.ExcelResult;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.SysUser;
import org.dromara.system.mapper.SysUserMapper;
import com.alibaba.excel.annotation.ExcelProperty;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Slf4j
public class PaperImportListener extends AnalysisEventListener<PaperOriginDataDto> implements ExcelListener<PaperOriginDataDto> {

    private final IPaperOriginDataService paperOriginDataService;
    private final AchUserMapper paperUserMapper;
    private final SysUserMapper sysUserMapper; // 添加 SysUserMapper 的依赖

    private List<SysUser> sysUsers; // 缓存所有用户信息
    private Map<Set<String>, SysUser> userMap; // 用于快速查找用户信息
    private final List<AchUserPo> relationList = new ArrayList<>();
    private final Long operUserId;

    private int successNum = 0;
    private int failureNum = 0;
    private final StringBuilder successMsg = new StringBuilder();
    private final StringBuilder failureMsg = new StringBuilder();

    // 构造函数注入需要的服务
    public PaperImportListener() {
        this.paperOriginDataService = SpringUtils.getBean(IPaperOriginDataService.class);
        this.paperUserMapper = SpringUtils.getBean(AchUserMapper.class);
        this.sysUserMapper = SpringUtils.getBean(SysUserMapper.class);
        this.operUserId = LoginHelper.getUserId();
    }

    /**
     * 获取 DTO 类中所有使用了 @ExcelProperty 注解的字段名
     */
    private List<String> getExcelHeaders(Class<?> clazz) {
        List<String> headers = new ArrayList<>();
        for (Field field : clazz.getDeclaredFields()) {
            ExcelProperty excelProperty = field.getAnnotation(ExcelProperty.class);
            if (excelProperty != null && excelProperty.value().length > 0) {
                headers.add(excelProperty.value()[0]); // 获取注解中的表头名称
            }
        }
        return headers;
    }

    @Override
    public void invokeHeadMap(Map<Integer, String> headMap, AnalysisContext context) {
        // 获取 DTO 类中的动态表头
        List<String> expectedHeaders = getExcelHeaders(PaperOriginDataDto.class);
        log.info("预期表头: {}", expectedHeaders);
        // 获取实际表头
        List<String> actualHeaders = new ArrayList<>(headMap.values());
        log.info("实际表头: {}", actualHeaders);

        // 校验表头
        if (!isValidHeader(expectedHeaders, actualHeaders)) {
            String errMsg = "Excel 表头格式不正确，请使用正确的模板！";
            log.error(errMsg);
            failureMsg.append(errMsg);
            throw new RuntimeException(errMsg); // 抛出异常终止解析
        }
        log.debug("表头校验通过: {}", actualHeaders);
    }

    // 验证表头是否与预期表头一致
    private boolean isValidHeader(List<String> expectedHeaders, List<String> actualHeaders) {
        if (actualHeaders.size() != expectedHeaders.size()) {
            return false; // 列数不一致
        }
        for (int i = 0; i < expectedHeaders.size(); i++) {
            if (!expectedHeaders.get(i).equals(actualHeaders.get(i))) {
                return false; // 列名不一致
            }
        }
        return true; // 所有列名和顺序都一致
    }

    @Override
    public void invoke(PaperOriginDataDto paperData, AnalysisContext context) {
        try {
            // 在解析的第一行数据时，动态获取 userMap
            if (userMap == null) {
                sysUsers = sysUserMapper.selectList(null); // 获取所有用户信息
                userMap = sysUsers.stream()
                    .filter(sysUser -> sysUser.getNickName() != null && !sysUser.getNickName().isEmpty())
                    .filter(sysUser -> sysUser.getNickName().matches("[\\u4e00-\\u9fa5]+")) // 确保 nickname 是中文字符
                    .collect(Collectors.toMap(
                        sysUser -> NameUtil.nameToEN(sysUser.getNickName()),
                        Function.identity(),
                        (existing, replacement) -> existing
                    ));
            }

            // 数据校验
            ValidatorUtils.validate(paperData);

            // 插入到数据库中并获取ID
            PaperOriginDataPo dataPo = MapstructUtils.convert(paperData, PaperOriginDataPo.class);
            PaperOriginDataPo one = paperOriginDataService.getOne(new LambdaQueryWrapper<PaperOriginDataPo>().eq(PaperOriginDataPo::getPaperTitle, paperData.getPaperTitle())
                .eq(PaperOriginDataPo::getDoi, paperData.getDoi()));
            if (one != null) {
                throw new RuntimeException("论文已存在");
            }
            paperOriginDataService.save(dataPo); // 保存论文原始数据

            // 获取第一作者
            String author = getFirstAuthor(paperData.getAuthorFullNames());

            // 尝试匹配用户（检查第一作者是否在某个用户的拼音变形集合中）
            SysUser matchedUser = userMap.entrySet().stream()
                .filter(entry -> entry.getKey().contains(author))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElse(null);  // 如果没有找到匹配的用户，返回 null


            AchUserPo relation = new AchUserPo();
            relation.setOriginDataId(dataPo.getId());
            relation.setAchType(AchievementTypeEnum.PAPER.getCode())
                .setAllAuthors(paperData.getAuthorFullNames())
                .setAchTitle(paperData.getPaperTitle());
            List<Long> userIds = new ArrayList<>();
            List<Long> deptIds = new ArrayList<>();
            if (matchedUser != null) {
                userIds.add(matchedUser.getUserId());
                deptIds.add(matchedUser.getDeptId());
                relation.setUserIds(userIds);
                relation.setDeptIds(deptIds);
            } else {
                deptIds.add(LoginHelper.getDeptId());
                relation.setDeptIds(deptIds);
                log.warn("未找到匹配的用户: {}", author);
            }

            relationList.add(relation);
            successNum++;
            successMsg.append("<br/>").append(successNum).append("、论文 ").append(paperData.getPaperTitle()).append(" 导入成功");
        } catch (Exception e) {
            failureNum++;
            String msg = "<br/>" + failureNum + "、论文 " + paperData.getPaperTitle() + " 导入失败：";
            failureMsg.append(msg).append(e.getMessage());
            log.error(msg, e);
        }
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {
        // 批量保存关联关系
        if (!relationList.isEmpty()) {
            paperUserMapper.insert(relationList); // 批量保存关联关系
        }
        log.info("所有数据解析完成，共 {} 条成功，{} 条失败。", successNum, failureNum);
    }

    @Override
    public ExcelResult<PaperOriginDataDto> getExcelResult() {
        return new ExcelResult<>() {
            @Override
            public String getAnalysis() {
                if (failureNum > 0) {
                    failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
                    throw new RuntimeException(failureMsg.toString());
                } else {
                    successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
                }
                return successMsg.toString();
            }

            @Override
            public List<PaperOriginDataDto> getList() {
                return null; // 此处返回实际处理的论文数据列表
            }

            @Override
            public List<String> getErrorList() {
                return null; // 返回错误信息列表
            }
        };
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
            // 去除姓和名中的多余空格，比如 "Zhu, Yongsheng" -> "Zhu,Yongsheng"
            String[] nameParts = firstAuthor.split(",");
            if (nameParts.length == 2) {
                // 去除姓和名中的空格，并合并成 "Zhu,Yongsheng" 的格式
                String lastName = nameParts[0].trim(); // 姓
                String firstName = nameParts[1].trim(); // 名
                return lastName + firstName;
            } else {
                // 如果不符合预期格式，直接返回原始字符串
                return firstAuthor;
            }
        }
        return "";
    }
}
