package org.dromara.achievement.listener;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.dto.StandardDto;
import org.dromara.achievement.domain.po.AchUserPo;
import org.dromara.achievement.domain.po.StandardPo;
import org.dromara.achievement.domain.vo.AuthorVo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.enums.ClaimStateEnum;
import org.dromara.achievement.mapper.AchUserMapper;
import org.dromara.achievement.service.IStandardService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.core.utils.ValidatorUtils;
import org.dromara.common.excel.core.ExcelListener;
import org.dromara.common.excel.core.ExcelResult;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.SysUser;
import org.dromara.system.mapper.SysUserMapper;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Slf4j
public class StandardImportListener extends AnalysisEventListener<StandardDto> implements ExcelListener<StandardDto> {

    private final IStandardService standardService;
    private final AchUserMapper achUserMapper;
    private final SysUserMapper sysUserMapper; // 添加 SysUserMapper 的依赖
    private Boolean isReview; // 是否需要审核

    private List<SysUser> sysUsers; // 缓存所有用户信息
    private Map<String, SysUser> userMap; // 用于快速查找用户信息
    private final List<AchUserPo> relationList = new ArrayList<>();
    private final Long operUserId;

    private int successNum = 0;
    private int failureNum = 0;
    private final StringBuilder successMsg = new StringBuilder();
    private final StringBuilder failureMsg = new StringBuilder();

    // 构造函数注入需要的服务
    public StandardImportListener(Boolean isReview) {
        this.standardService = SpringUtils.getBean(IStandardService.class);
        this.achUserMapper = SpringUtils.getBean(AchUserMapper.class);
        this.sysUserMapper = SpringUtils.getBean(SysUserMapper.class);
        this.operUserId = LoginHelper.getUserId();
        this.isReview = isReview;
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
        List<String> expectedHeaders = getExcelHeaders(StandardDto.class);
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
    public void invoke(StandardDto data, AnalysisContext context) {
        try {
            // 数据校验
            ValidatorUtils.validate(data);
            // 如果不需要审核，直接导入数据
            if (!isReview) {
                StandardPo convert = MapstructUtils.convert(data, StandardPo.class);
                assert convert != null;
                convert.setDraftsmanJson(getAuthorsJson(data.getDraftsman())); // 保存作者信息
                convert.setClaimState(ClaimStateEnum.ADMIN.getCode()); // 设置认领状态为管理员导入
                standardService.save(convert); // 直接保存数据
                successNum++;
                successMsg.append("<br/>").append(successNum).append("、标准 ").append(data.getName()).append(" 导入成功");
                return;
            }
            // 首次调用时初始化 userMap
            if (userMap == null) {
                sysUsers = sysUserMapper.selectList(null); // 获取所有用户信息
                userMap = sysUsers.stream()
                    .collect(Collectors.toMap(SysUser::getNickName, Function.identity(), (existing, replacement) -> existing));
            }

            // 数据转换并保存
            StandardPo convert = MapstructUtils.convert(data, StandardPo.class);
            assert convert != null;
            convert.setDraftsmanJson(getAuthorsJson(data.getDraftsman())); // 保存作者信息
            standardService.save(convert);

            // 获取用户列表
            List<String> authors = getMatchingAuthors(data.getDraftsman());
            boolean isAdded = false; // 标记是否已添加操作者所在部门的记录
            // 遍历每个匹配的用户，处理与之关联的关系
            AchUserPo relation = new AchUserPo();
            relation.setOriginDataId(convert.getId());
            relation.setAchType(AchievementTypeEnum.STANDARD.getCode());
            relation.setAllAuthors(convert.getDraftsman());
            relation.setAchTitle(convert.getName());
            List<Long> userIds = new ArrayList<>();
            List<Long> deptIds = new ArrayList<>();
            // 遍历每个匹配的用户，处理与之关联的关系
            for (String author : authors) {
                SysUser matchedUser = userMap.get(author);
                if (matchedUser != null) {
                    userIds.add(matchedUser.getUserId());
                    deptIds.add(matchedUser.getDeptId());
                    relation.setUserIds(userIds);
                    relation.setDeptIds(deptIds);
                } else if (!isAdded) {
                    deptIds.add(LoginHelper.getDeptId());
                    relation.setDeptIds(deptIds);
                    isAdded = true; // 标记已添加，防止重复添加
                    log.warn("未找到匹配的用户: {}", author);
                }
            }
            relationList.add(relation);
            successNum++;
            successMsg.append("<br/>").append(successNum).append("、标准 ").append(data.getName()).append(" 导入成功");
        } catch (Exception e) {
            failureNum++;
            String msg = "<br/>" + failureNum + "、标准 " + data.getName() + " 导入失败：";
            failureMsg.append(msg).append(e.getMessage());
            log.error(msg, e);
        }
    }


    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {
        // 批量保存关联关系
        if (!relationList.isEmpty()) {
            achUserMapper.insert(relationList); // 批量保存关联关系
        }
        log.info("所有数据解析完成，共 {} 条成功，{} 条失败。", successNum, failureNum);
    }

    @Override
    public ExcelResult<StandardDto> getExcelResult() {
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
            public List<StandardDto> getList() {
                return null;
            }

            @Override
            public List<String> getErrorList() {
                return null;
            }
        };
    }

    /**
     * 获取匹配的系统用户
     *
     * @param authorFullNames 作者全名字段，多个作者以顿号分隔
     * @return 匹配到的系统用户列表
     */
    private List<String> getMatchingAuthors(String authorFullNames) {
        List<String> authorResults = new ArrayList<>();
        if (StringUtils.isNotEmpty(authorFullNames)) {
            // 按照中文顿号分隔多个作者姓名
            String[] authors = authorFullNames.split("、");
            for (String author : authors) {
                String trimmedAuthor = author.trim();
                authorResults.add(trimmedAuthor);
            }
        }
        return authorResults;
    }

    /**
     * 从authorFullNames中提取出用户信息保存成json返回
     */

    private static String getAuthorsJson(String authorFullNames) {
        // 创建 AuthorVo 对象列表
        List<AuthorVo> authorVoList = new ArrayList<>();
        // 如果输入为空，返回空的 JSON 数组
        if (authorFullNames == null || authorFullNames.trim().isEmpty()) {
            AuthorVo authorVo = new AuthorVo();
            authorVoList.add(authorVo);
            return JSON.toJSONString(authorVoList); // 输入为空，返回空的 JSON 数组
        }
        // 按逗号分割全名字符串
        String[] names = authorFullNames.split("、");

        for (String name : names) {
            AuthorVo author = new AuthorVo();
            author.setName(name.trim()); // 设置名称
            author.setIdentity(new String[]{}); // identity 为空数组
            author.setAuthorCategory(new String[]{}); // authorCategory 为空数组
            author.setAddress(""); // address 为空字符串
            authorVoList.add(author);
        }
        // 转换为 JSON 字符串
        return JSON.toJSONString(authorVoList);
    }

}
