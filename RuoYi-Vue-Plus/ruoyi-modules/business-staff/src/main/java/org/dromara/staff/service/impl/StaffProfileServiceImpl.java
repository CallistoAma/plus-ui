package org.dromara.staff.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.dromara.staff.domain.bo.StaffProfileBo;
import org.dromara.staff.domain.vo.StaffProfileVo;
import org.dromara.staff.domain.StaffProfile;
import org.dromara.staff.mapper.StaffProfileMapper;
import org.dromara.staff.service.IStaffProfileService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 教工卡信息Service业务层处理
 *
 * @author YangRong Lan
 * @date 2025-03-17
 */
@RequiredArgsConstructor
@Service
public class StaffProfileServiceImpl implements IStaffProfileService {

    private final StaffProfileMapper baseMapper;

    /**
     * 查询教工卡信息
     *
     * @param userId 主键
     * @return 教工卡信息
     */
    @Override
    public StaffProfileVo queryById(Long userId){
        return baseMapper.selectVoById(userId);
    }

    /**
     * 分页查询教工卡信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 教工卡信息分页列表
     */
    @Override
    public TableDataInfo<StaffProfileVo> queryPageList(StaffProfileBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<StaffProfile> lqw = buildQueryWrapper(bo);
        Page<StaffProfileVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的教工卡信息列表
     *
     * @param bo 查询条件
     * @return 教工卡信息列表
     */
    @Override
    public List<StaffProfileVo> queryList(StaffProfileBo bo) {
        LambdaQueryWrapper<StaffProfile> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<StaffProfile> buildQueryWrapper(StaffProfileBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<StaffProfile> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getName()), StaffProfile::getName, bo.getName());
        lqw.eq(StringUtils.isNotBlank(bo.getPhone()), StaffProfile::getPhone, bo.getPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getEmail()), StaffProfile::getEmail, bo.getEmail());
        lqw.eq(StringUtils.isNotBlank(bo.getDepartment()), StaffProfile::getDepartment, bo.getDepartment());
        lqw.eq(StringUtils.isNotBlank(bo.getStaffNumber()), StaffProfile::getStaffNumber, bo.getStaffNumber());
        return lqw;
    }

    /**
     * 新增教工卡信息
     *
     * @param bo 教工卡信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(StaffProfileBo bo) {
        StaffProfile add = MapstructUtils.convert(bo, StaffProfile.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setUserId(add.getUserId());
        }
        return flag;
    }

    /**
     * 修改教工卡信息
     *
     * @param bo 教工卡信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(StaffProfileBo bo) {
        StaffProfile update = MapstructUtils.convert(bo, StaffProfile.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(StaffProfile entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除教工卡信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }
}
