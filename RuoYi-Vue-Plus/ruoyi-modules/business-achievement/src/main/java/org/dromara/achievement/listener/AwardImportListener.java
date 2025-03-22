package org.dromara.achievement.listener;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.alibaba.fastjson.JSONObject;
import lombok.extern.slf4j.Slf4j;
import org.dromara.achievement.domain.dto.AwardDto;
import org.dromara.achievement.domain.po.AchUserPo;
import org.dromara.achievement.domain.po.AwardPo;
import org.dromara.achievement.domain.po.StandardPo;
import org.dromara.achievement.domain.vo.AuthorVo;
import org.dromara.achievement.enums.AchievementTypeEnum;
import org.dromara.achievement.enums.ClaimStateEnum;
import org.dromara.achievement.mapper.AchUserMapper;
import org.dromara.achievement.service.IAwardService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.core.utils.ValidatorUtils;
import org.dromara.common.excel.core.ExcelListener;
import org.dromara.common.excel.core.ExcelResult;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.SysUser;
import org.dromara.system.mapper.SysUserMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Slf4j
public class AwardImportListener extends AnalysisEventListener<AwardDto> implements ExcelListener<AwardDto> {

    private final IAwardService awardService;
    private final AchUserMapper achUserMapper; // 用于插入 AchUserPo
    private final SysUserMapper sysUserMapper; // 用于获取系统用户信息

    private Boolean isReview; // 是否需要审核

    private List<SysUser> sysUsers; // 缓存所有用户信息
    private Map<String, SysUser> userMap; // 用于快速查找用户信息
    private final List<AchUserPo> relationList = new ArrayList<>(); // 存储关联关系数据
    private final Long operUserId;

    private int successNum = 0;
    private int failureNum = 0;
    private final StringBuilder successMsg = new StringBuilder();
    private final StringBuilder failureMsg = new StringBuilder();
    private final List<AwardPo> awardList = new ArrayList<>();

    public AwardImportListener(Boolean isReview) {
        this.awardService = SpringUtils.getBean(IAwardService.class);
        this.achUserMapper = SpringUtils.getBean(AchUserMapper.class); // 获取 AchUserMapper 实例
        this.sysUserMapper = SpringUtils.getBean(SysUserMapper.class); // 获取 SysUserMapper 实例
        this.operUserId = LoginHelper.getUserId();
        this.isReview = isReview;
    }

    @Override
    public void invokeHeadMap(Map<Integer, String> headMap, AnalysisContext context) {
        // 校验表头逻辑（略）
    }

    @Override
    public void invoke(AwardDto awardDto, AnalysisContext context) {
        try {
             // 数据校验
            ValidatorUtils.validate(awardDto);
            // 如果不需要审核，直接导入数据
            if (!isReview) {
                AwardPo convert = MapstructUtils.convert(awardDto, AwardPo.class);
                assert convert != null;
                convert.setClaimState(ClaimStateEnum.ADMIN.getCode()); // 设置认领状态为管理员导入
                awardService.save(convert); // 直接保存数据
                successNum++;
                successMsg.append("<br/>").append(successNum).append("、获奖 ").append(awardDto.getProjectName()).append(" 导入成功");
                return;
            }

            // 在解析的第一行数据时，动态获取 userMap
            if (userMap == null) {
                sysUsers = sysUserMapper.selectList(null); // 获取所有用户信息
                userMap = sysUsers.stream()
                        .collect(Collectors.toMap(SysUser::getNickName, Function.identity(), (existing, replacement) -> existing));
            }

            // 插入到数据库中并获取ID
            AwardPo awardPo = MapstructUtils.convert(awardDto, AwardPo.class);

            // 获取用户列表
            assert awardPo != null;
            List<String> authors = getMatchingAuthors(awardPo.getPrimaryContributors());

            List<AuthorVo> authorVos = new ArrayList<>();
            for (String author : authors) {
                AuthorVo authorVo = new AuthorVo();
                authorVo.setName(author);
                authorVos.add(authorVo);
            }
            //将所有作者转为json 保存到相应的字段中
            String jsonString = JSONObject.toJSONString(authorVos);
            awardPo.setPrimaryContributorsJson(jsonString);
            awardService.save(awardPo); // 保存获奖数据

            boolean isAdded = false; // 标记是否已添加操作者所在部门的记录
            AchUserPo relation = new AchUserPo();
            relation.setOriginDataId(awardPo.getId());
            relation.setAchType(AchievementTypeEnum.AWARD.getCode());
            relation.setAllAuthors(awardPo.getPrimaryContributors()).setAchTitle(awardPo.getProjectName());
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
            successMsg.append("<br/>").append(successNum).append("、获奖 ").append(awardDto.getProjectName()).append(" 导入成功");
        } catch (Exception e) {
            failureNum++;
            String msg = "<br/>" + failureNum + "、获奖 " + awardDto.getProjectName() + " 导入失败：";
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
    public ExcelResult<AwardDto> getExcelResult() {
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
            public List<AwardDto> getList() {
                return null; // 此处返回实际处理的获奖数据列表
            }

            @Override
            public List<String> getErrorList() {
                return null; // 返回错误信息列表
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
}
