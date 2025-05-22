package org.dromara.achievement.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.RequiredArgsConstructor;
import org.dromara.achievement.domain.dto.AchUserQueryDto;
import org.dromara.achievement.domain.vo.*;
import org.dromara.achievement.service.IAchUserAllService;
import org.dromara.common.core.domain.R;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RequiredArgsConstructor
@RestController
@RequestMapping("/ach/user")
public class AchUserAllController {

    private final IAchUserAllService achUserAllService;

    /**
     * 获取标准列表
     * @param achUserQueryDto
     * @return
     */
    @PostMapping("/standard/list")
    public R<IPage<StandardVo>> queryStandardListByUser(@RequestBody AchUserQueryDto achUserQueryDto, PageQuery pageQuery) {
        return R.ok(achUserAllService.queryStandardListByUser(achUserQueryDto, pageQuery));
    }

    /**
     * 获取标准列表
     * @param achUserQueryDto
     * @return
     */
    @PostMapping("/patent/list")
    public R<IPage<PatentVo>> queryPatentListByUser(@RequestBody AchUserQueryDto achUserQueryDto, PageQuery pageQuery) {
        return R.ok(achUserAllService.queryPatentListByUser(achUserQueryDto, pageQuery));
    }
    /**
     * 获取标准列表
     * @param achUserQueryDto
     * @return
     */
    @PostMapping("/guideline/list")
    public R<IPage<GuidelineVo>> queryGuidelineListByUser(@RequestBody AchUserQueryDto achUserQueryDto, PageQuery pageQuery) {
        return R.ok(achUserAllService.queryGuidelineListByUser(achUserQueryDto, pageQuery));
    }
    /**
     * 获取标准列表
     * @param achUserQueryDto
     * @return
     */
    @PostMapping("/paper/list")
    public R<IPage<PaperHandleDataVo>> queryPaperListByUser(@RequestBody AchUserQueryDto achUserQueryDto, PageQuery pageQuery) {
        return R.ok(achUserAllService.queryPaperListByUser(achUserQueryDto, pageQuery));
    }
    /**
     * 获取标准列表
     * @param achUserQueryDto
     * @return
     */
    @PostMapping("/award/list")
    public R<IPage<AwardVo>> queryAwardListByUser(@RequestBody AchUserQueryDto achUserQueryDto, PageQuery pageQuery) {
        return R.ok(achUserAllService.queryAwardListByUser(achUserQueryDto, pageQuery));
    }

    /**
     * 获取专著列表
     * @param achUserQueryDto
     * @return
     */
    @PostMapping("/book/list")
    public R<IPage<BookInfoVo>> queryBookListByUser(@RequestBody AchUserQueryDto achUserQueryDto, PageQuery pageQuery) {
        return R.ok(achUserAllService.queryBookListByUser(achUserQueryDto, pageQuery));
    }

    /**
     * 根据用户ID获取各类成果的统计数
     * @param id
     * @return
     */
    @GetMapping("/count/{userId}")
    public R<Map<String, Integer>> getAchCountMap(@PathVariable("userId") Long id) {
        return R.ok(achUserAllService.getAchCountMapByuserId(id));
    }
}
