package org.dromara.achievement.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import lombok.RequiredArgsConstructor;
import org.dromara.achievement.domain.dto.AchUserDto;
import org.dromara.achievement.domain.vo.AchUserVo;
import org.dromara.achievement.service.IAchUserService;
import org.dromara.common.core.domain.R;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.bo.SysUserBo;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * 成就用户管理控制器
 * 用于查看和分配数据权限
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ach/user")
public class AchUserController {

    private final IAchUserService achUserService;

    /**
     * 获取成果用户权限列表
     *
     * @param pageQuery 分页查询参数
     * @return 权限分页结果
     */
    @SaCheckPermission("achievement:achUser:list")
    @GetMapping("/list")
    public TableDataInfo<AchUserVo> listAchUsers(AchUserDto achUserDto, PageQuery pageQuery) {
        return achUserService.queryPageList(achUserDto, pageQuery);
    }

    /**
     * 查询某条成果数据的数据分配所属情况
     */
    @SaCheckPermission("achievement:achUser:query")
    @GetMapping("/{dataId}/{achType}")
    public R<AchUserVo> getAchUser(@PathVariable("dataId") Long dataId, @PathVariable("achType") Integer achType) {
        return R.ok(achUserService.getAchUser(dataId, achType));
    }

    /**
     * 修改成果关联信息
     *
     * @param achUserDto 用户成果分配请求数据
     * @return 操作结果
     */
    @SaCheckPermission("achievement:achUser:edit")
    @PutMapping("/update")
    public R<Void> updateAchUser(@RequestBody AchUserDto achUserDto) {
        if (achUserService.updateAchUser(achUserDto))
            return R.ok("数据关联项修改成功");
        return R.fail("数据关联项修改失败");
    }

    /**
     * 分析新增成员成果关联信息
     */
    @SaCheckPermission("achievement:achUser:analyse")
    @PostMapping("/analyse")
    public R<List<AchUserVo>> analyseAchUsers(@RequestBody List<SysUserBo> users) {
        return R.ok(achUserService.analyseAchUsers(users));
    }

    /**
     * 分析新增成员成果关联信息
     */
    @SaCheckPermission("achievement:achUser:add")
    @PostMapping("/add")
    public R<Void> addAchUsers(@RequestBody List<AchUserDto> achUserDtos) {
        if (achUserService.addAchUsers(achUserDtos)) {
            return R.ok("数据关联项添加成功");
        }
        return R.fail("数据关联项添加失败");
    }

}
