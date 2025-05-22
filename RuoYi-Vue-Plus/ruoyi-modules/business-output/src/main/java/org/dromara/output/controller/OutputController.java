package org.dromara.output.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.output.dto.ListAchDto;
import org.dromara.output.dto.ListBusinessAchDto;
import org.dromara.output.dto.ListBusinessDto;
import org.dromara.output.service.IOutputService;
import org.dromara.output.vo.AchBusinessVo;
import org.dromara.output.vo.AchVo;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 成果产出模块
 * @author Xing
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/output")
public class OutputController {

    private final IOutputService IOutputService;

    /**
     * 获取审核通过的成果数据
     * @param listAchDto
     * @return
     */
    @PostMapping("/ach/list")
    public R<List<AchVo>> listAch(@Validated(AddGroup.class) @RequestBody ListAchDto listAchDto) {
        return R.ok(IOutputService.listAch(listAchDto));
    }

    /**
     * 获取成果关联的业务
     * @param listBusinessDto
     * @return
     */
    @PostMapping("/business/list")
    public R<List<AchBusinessVo>> listBusiness(@Validated(AddGroup.class) @RequestBody ListBusinessDto listBusinessDto) {
        return R.ok(IOutputService.listBusiness(listBusinessDto));
    }

    /**
     * 获取业务对象绑定各类成果的统计数
     * @param userId
     * @param businessModule
     * @param businessId
     * @return
     */
    @GetMapping("/count/{userId}/{businessModule}/{businessId}")
    public R<Map<String, Integer>> getOutputCountMap(@PathVariable("userId") Long userId,
                                                     @PathVariable("businessModule") Integer businessModule,
                                                     @PathVariable("businessId") Long businessId) {
        return R.ok(IOutputService.getOutputCountMapByUserId(userId, businessModule, businessId));
    }

    /**
     * 获取业务对象绑定各类成果
     * @param listBusinessAchDto
     * @param pageQuery
     * @return
     */
    @PostMapping("/business/ach/list")
    public R<IPage<Object>> listBusinessAch(@Validated(AddGroup.class) @RequestBody ListBusinessAchDto listBusinessAchDto,
                                            PageQuery pageQuery) {
        return R.ok(IOutputService.listBusinessAch(listBusinessAchDto, pageQuery));
    }

    /**
     * 解除成果关联
     * @param userId
     * @param businessModule
     * @param businessId
     * @param achType
     * @param originalId
     * @return
     */
    @DeleteMapping("/delete/{userId}/{businessModule}/{businessId}/{achType}/{originalId}")
    public R<Void> delete(@PathVariable("userId") Long userId,
                          @PathVariable("businessModule") Integer businessModule, @PathVariable("businessId") Long businessId,
                          @PathVariable Integer achType, @PathVariable Long originalId) {
        IOutputService.delete(userId, businessModule, businessId, achType, originalId);
        return R.ok();
    }

}
