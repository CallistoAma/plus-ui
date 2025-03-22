package org.dromara.achievement.controller;


import cn.dev33.satoken.annotation.SaCheckPermission;
import lombok.RequiredArgsConstructor;
import org.dromara.achievement.domain.dto.AchClaimDto;
import org.dromara.achievement.domain.vo.AchClaimVo;
import org.dromara.achievement.service.IAchClaimService;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author : Randy Yan
 * @create 2024/10/4 18:46
 * @Description: 成果认领状态
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ach/claim")
public class AchClaimStatusController {

    private final IAchClaimService achClaimService;
    /**
     * 获取认领成果状态
     */
    @SaCheckPermission("achievement:claim:list")
    @GetMapping("/list")
    public TableDataInfo<AchClaimVo> list(AchClaimDto paperClaimDataDto, PageQuery pageQuery) {
        return achClaimService.queryPageList(paperClaimDataDto,pageQuery);
    }
}
