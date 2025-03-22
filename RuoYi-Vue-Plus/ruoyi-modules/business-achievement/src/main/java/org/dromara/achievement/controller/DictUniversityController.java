package org.dromara.achievement.controller;


import cn.dev33.satoken.annotation.SaIgnore;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Hidden;
import lombok.RequiredArgsConstructor;
import org.dromara.achievement.domain.po.DictUniversityPo;
import org.dromara.achievement.service.IDictUniversityService;
import org.dromara.achievement.util.PaperConverterUtil;
import org.dromara.common.core.domain.R;
import org.dromara.common.redis.utils.RedisUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 字典管理 -- university
 *
 * @author Liu Yang
 * @since 2024-07-11
 */
@Hidden
@SaIgnore
@RestController
@RequestMapping("/dict/university")
@RequiredArgsConstructor
public class DictUniversityController {
    private final IDictUniversityService universityDictService;

    /**
     * 添加一个
     *
     * @param dictUniversityPo 大学字典
     * @return {@code R<Void> }
     */

    @PostMapping("")
    public R<Void> addOne(@RequestBody DictUniversityPo dictUniversityPo) {
        boolean save = universityDictService.saveOrUpdate(dictUniversityPo);
        if (save) {
//            RedisUtils.setCacheMapValue(PaperDataConverter.UNIVERSITY_MAP_KEY, dictUniversityPo.getEn(), dictUniversityPo.getZh());
            return R.ok();
        }
        return R.fail();
    }

    /**
     * 批量添加
     *
     * @param poList 列表
     * @return {@code R<Void> }
     */
    @PostMapping("/batch")
    public R<Void> addBatch(@RequestBody List<DictUniversityPo> poList) {
        boolean save = universityDictService.saveOrUpdateBatch(poList);
        if (save) {
//            Map<String, String> dict = poList.stream().collect(Collectors.toMap(DictUniversityPo::getEn, DictUniversityPo::getZh));
//            RedisUtils.setCacheMap(PaperDataConverter.UNIVERSITY_MAP_KEY, dict);
            return R.ok();
        }
        return R.fail();
    }

    /**
     * 删除一个
     *
     * @param id id
     * @return {@code R<Void> }
     */
    @DeleteMapping("/{id}")
    public R<Void> deleteOne(@PathVariable Long id) {
        DictUniversityPo po = universityDictService.getById(id);
        if (ObjectUtil.isNull(po)) {
            return R.fail();
        }
        String en = po.getEn();
        boolean b = universityDictService.removeById(id);
        if (b) {
            RedisUtils.delCacheMapValue(PaperConverterUtil.UNIVERSITY_MAP_KEY, en);
            return R.ok();
        }
        return R.fail();
    }

    /**
     * 批量删除
     *
     * @param ids id
     * @return {@code R<Void> }
     */
    @DeleteMapping("")
    public R<Void> deleteBatchIds(@RequestBody List<Long> ids) {
        List<DictUniversityPo> pos = universityDictService.listByIds(ids);
        if (ObjectUtil.isNull(pos)) {
            return R.fail();
        }
        List<String> list = pos.stream().map(DictUniversityPo::getEn).toList();
        boolean b = universityDictService.removeBatchByIds(ids);
        if (b) {
            list.forEach(x -> RedisUtils.delCacheMapValue(PaperConverterUtil.UNIVERSITY_MAP_KEY, x));
            return R.ok();
        }
        return R.fail();
    }

    /**
     * 更新一个
     *
     * @param id id
     * @param po
     * @return {@code R<Void> }
     */
    @PutMapping("/{id}")
    public R<Void> updateOne(@PathVariable Long id, @RequestBody DictUniversityPo po) {
        po.setId(id);
        boolean b = universityDictService.updateById(po);
        if (b) {
            RedisUtils.setCacheMapValue(PaperConverterUtil.UNIVERSITY_MAP_KEY, po.getEn(), po.getZh());
            return R.ok();
        }
        return R.fail();
    }

    /**
     * 按id查找
     *
     * @param id id
     * @return {@code R<DictUniversityPo> }
     */
    @GetMapping("/{id}")
    public R<DictUniversityPo> findById(@PathVariable Long id) {
        DictUniversityPo byId = universityDictService.getById(id);
        return R.ok(byId);
    }

    /**
     * 检索字典
     *
     * @param en
     * @param zh
     * @param currentPage 当前页面
     * @param pageSize    页面大小
     * @return {@code R<Page<DictUniversityPo>> }
     */
    @GetMapping("")
    public R<Page<DictUniversityPo>> retrieveDict(@RequestParam(defaultValue = "") String en,
                                                  @RequestParam(defaultValue = "") String zh,
                                                  @RequestParam(defaultValue = "0") Long currentPage,
                                                  @RequestParam(defaultValue = "10") Long pageSize) {
        Page<DictUniversityPo> dictPoPage = universityDictService.retrieveDict(en, zh, currentPage, pageSize);

        return R.ok(dictPoPage);
    }

}

