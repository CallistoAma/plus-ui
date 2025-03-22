package org.dromara.achievement.controller;


import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaIgnore;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.dromara.achievement.domain.dto.AchEditHistoryDto;
import org.dromara.achievement.service.impl.AchEditHistoryServiceImpl;
import org.dromara.common.core.domain.R;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.history.domain.AchEditHistoryVo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 论文修改编辑历史管理接口 （对应表：paper-edit-history）
 *
 * @author Liu Yang
 * @date 2024-08-15
 */
@Tag(name = "编辑历史", description = "成果修改编辑历史管理接口")
@SaIgnore
@RestController
@RequestMapping("/ach/history")
@RequiredArgsConstructor
public class AchEditHistoryController {

    private final AchEditHistoryServiceImpl achEditHistoryService;

    /**
     * 获取最后编辑
     *
     */
    @SaCheckPermission("achievement:history:getLastEdit")
    @GetMapping("/last/{id}")
    public R<AchEditHistoryVo> getLastEdit(@PathVariable Long id,  String tableName) {
        return R.ok(achEditHistoryService.getLastOne(id, tableName));
    }

    /**
     * 获取当前成果所有修改记录列表
     *
     */
    @SaCheckPermission("achievement:history:retrieval")
    @GetMapping("/retrieval")
    public TableDataInfo<AchEditHistoryVo> retrievalList(PageQuery query, AchEditHistoryDto achEditHistoryDto) {
        return achEditHistoryService.retrievalList(query, achEditHistoryDto);
    }

    /**
     * 检索自己的修改记录
     *
     */
    @SaCheckPermission("achievement:history:retrievalSelf")
    @GetMapping("/myself")
    public TableDataInfo<AchEditHistoryVo> retrievalSelf(PageQuery query, AchEditHistoryDto achEditHistoryDto) {
        return achEditHistoryService.retrievalSelf(query, achEditHistoryDto);
    }

}

