//package org.dromara.appointment.controller;
//
//import cn.dev33.satoken.annotation.SaIgnore;
//import lombok.RequiredArgsConstructor;
//import org.dromara.common.core.domain.R;
//import org.dromara.common.web.core.BaseController;
//import org.dromara.appointment.domain.Position;
//import org.dromara.appointment.domain.PositionQueryParam;
//import org.dromara.appointment.service.IPositionService;
//import org.dromara.common.mybatis.core.page.TableDataInfo;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.validation.annotation.Validated;
//import org.springframework.web.bind.annotation.*;
//
//import com.baomidou.mybatisplus.core.metadata.IPage;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.List;
//
//@Validated
//@RequiredArgsConstructor
//@RestController
//@RequestMapping("liujianmu/test")
//public class AppointmentController extends BaseController {
//
//    @Autowired
//    private IPositionService positionService;
//
//    /**
//     * 查询岗位信息列表
//     */
//    @SaIgnore
//    @GetMapping("/list")
//    public TableDataInfo list(PositionQueryParam param, Integer pageNum, Integer pageSize) {
//        Page<Position> page = new Page<>(pageNum == null ? 1 : pageNum, pageSize == null ? 10 : pageSize);
//        IPage<Position> positionPage = positionService.selectPositionList(page, param);
//        TableDataInfo rspData = new TableDataInfo();
//        rspData.setCode(200);
//        rspData.setMsg("查询成功");
//        rspData.setRows(positionPage.getRecords());
//        rspData.setTotal(positionPage.getTotal());
//        return rspData;
//    }
//
//    /**
//     * 根据职位 ID 查询岗位信息
//     * @param positionId 职位 ID
//     * @return 岗位信息
//     */
//    @GetMapping("/{positionId}")
//    public R<Position> getPositionById(@PathVariable Integer positionId) {
//        Position position = positionService.selectPositionById(positionId);
//        if (position != null) {
//            return R.ok(position);
//        } else {
//            return R.fail("未找到该岗位信息");
//        }
//    }
//
//    /**
//     * 添加岗位信息
//     * @param position 岗位信息实体
//     * @return 操作结果
//     */
//    @PostMapping
//    public R<Void> addPosition(@RequestBody Position position) {
//        int rows = positionService.insertPosition(position);
//        if (rows > 0) {
//            return R.ok("岗位信息添加成功");
//        } else {
//            return R.fail("岗位信息添加失败");
//        }
//    }
//
//    /**
//     * 修改岗位信息
//     * @param position 岗位信息实体
//     * @return 操作结果
//     */
//    @PutMapping
//    public R<Void> updatePosition(@RequestBody Position position) {
//        int rows = positionService.updatePosition(position);
//        if (rows > 0) {
//            return R.ok("岗位信息修改成功");
//        } else {
//            return R.fail("岗位信息修改失败");
//        }
//    }
//
//    /**
//     * 根据职位 ID 删除岗位信息
//     * @param positionId 职位 ID
//     * @return 操作结果
//     */
//    @DeleteMapping("/{positionId}")
//    public R<Void> deletePosition(@PathVariable Integer positionId) {
//        int rows = positionService.deletePositionById(positionId);
//        if (rows > 0) {
//            return R.ok("岗位信息删除成功");
//        } else {
//            return R.fail("岗位信息删除失败");
//        }
//    }
//}
//
package org.dromara.appointment.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.domain.model.LoginUser;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.ValidatorUtils;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.core.validate.QueryGroup;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.web.core.BaseController;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.excel.core.ExcelResult;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.appointment.domain.Position;
import org.dromara.appointment.domain.bo.PositionBo;
import org.dromara.appointment.domain.vo.PositionImportVo;
import org.dromara.appointment.domain.vo.PositionVo;
import org.dromara.appointment.service.IPositionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.*;
import java.util.concurrent.TimeUnit;

/**
 * 预约岗位Controller
 *
 * @author
 * @date 2025-02-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/appointment/positions")
public class AppointmentController extends BaseController {

    private final IPositionService positionService;

    /**
     * 查询预约岗位列表
     */
    @GetMapping("/list")
    public TableDataInfo<PositionVo> list(@Validated(QueryGroup.class) PositionBo bo, PageQuery pageQuery) {
        return positionService.queryPageList(bo, pageQuery);
    }

    /**
     * 自定义分页查询
     */
    @SaCheckPermission("appointment:positions:list")
    @GetMapping("/page")
    public TableDataInfo<PositionVo> page(@Validated(QueryGroup.class) PositionBo bo, PageQuery pageQuery) {
        return positionService.customPageList(bo, pageQuery);
    }

    /**
     * 导入数据
     *
     * @param file 导入文件
     */
    @Log(title = "预约岗位", businessType = BusinessType.IMPORT)
    @SaCheckPermission("appointment:positions:import")
    @PostMapping(value = "/importData", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public R<Void> importData(@RequestPart("file") MultipartFile file) throws Exception {
        ExcelResult<PositionImportVo> excelResult = ExcelUtil.importExcel(file.getInputStream(), PositionImportVo.class, true);
        List<Position> list = MapstructUtils.convert(excelResult.getList(), Position.class);
        positionService.saveBatch(list);
        return R.ok(excelResult.getAnalysis());
    }

    /**
     * 导出预约岗位列表
     */
    @SaCheckPermission("appointment:positions:export")
    @Log(title = "预约岗位", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(@Validated PositionBo bo, HttpServletResponse response) {
        List<PositionVo> list = positionService.queryList(bo);
        ExcelUtil.exportExcel(list, "预约岗位", PositionVo.class, response);
    }

    /**
     * 获取预约岗位详细信息
     *
     * @param positionId 岗位ID
     */
    @SaCheckPermission("appointment:positions:query")
    @GetMapping("/{positionId}")
    public R<PositionVo> getInfo(@NotNull(message = "主键不能为空")
                                             @PathVariable("positionId") Integer positionId) {
        return R.ok(positionService.queryById(positionId));
    }

    /**
     * 新增预约岗位
     */
    @SaCheckPermission("appointment:positions:add")
    @Log(title = "岗位", businessType = BusinessType.INSERT)
    @RepeatSubmit(interval = 2, timeUnit = TimeUnit.SECONDS, message = "{repeat.submit.message}")
    @PostMapping("/save")
    public R<Void> add(@RequestBody PositionBo bo) {
        ValidatorUtils.validate(bo, AddGroup.class);
        return toAjax(positionService.insertByBo(bo));
    }

    /**
     * 修改预约岗位
     */
    @SaCheckPermission("appointment:positions:edit")
    @Log(title = "岗位", businessType = BusinessType.UPDATE)
    @RepeatSubmit
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PositionBo bo) {
        return toAjax(positionService.updateByBo(bo));
    }

    /**
     * 删除预约岗位
     *
     * @param positionIds 岗位ID串
     */
    @SaCheckPermission("appointment:positions:remove")
    @Log(title = "预约岗位", businessType = BusinessType.DELETE)
    @DeleteMapping("/{positionIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Integer[] positionIds) {
        return toAjax(positionService.deleteWithValidByIds(Arrays.asList(positionIds), true));
    }
}
