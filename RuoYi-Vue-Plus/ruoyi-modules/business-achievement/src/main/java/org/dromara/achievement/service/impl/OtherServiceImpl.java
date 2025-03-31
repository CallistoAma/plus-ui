package org.dromara.achievement.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.dromara.achievement.domain.Curriculum;
import org.dromara.achievement.domain.Other;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.system.service.impl.SysOssServiceImpl;
import org.springframework.stereotype.Service;
import org.dromara.achievement.domain.bo.OtherBo;
import org.dromara.achievement.domain.vo.OtherVo;
import org.dromara.achievement.domain.Other;
import org.dromara.achievement.mapper.OtherMapper;
import org.dromara.achievement.service.OtherService;

import java.util.List;
import java.util.Map;
import java.util.Collection;
import java.util.stream.Collectors;

/**
 * 其他教学工作Service业务层处理
 *
 * @author Lion Li
 * @date 2025-02-24
 */
@RequiredArgsConstructor
@Service
public class OtherServiceImpl implements OtherService {

    private final OtherMapper baseMapper;
    private final SysOssServiceImpl ossMapper;
    /**
     * 查询其他教学工作
     *
     * @param id 主键
     * @return 其他教学工作
     */
    @Override
    public OtherVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询其他教学工作列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 其他教学工作分页列表
     */
    @Override
    public TableDataInfo<OtherVo> queryPageList(OtherBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<Other> lqw = buildQueryWrapper(bo);
        Page<OtherVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的其他教学工作列表
     *
     * @param bo 查询条件
     * @return 其他教学工作列表
     */
    @Override
    public List<OtherVo> queryList(OtherBo bo) {
        LambdaQueryWrapper<Other> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    /**
     * 批量查询其他教学工作列表
     *
     * @param ids id集合
     * @return 其他教学工作列表
     */
    @Override
    public List<OtherVo> listDataByids(List<Long> ids) {
        return baseMapper.selectVoByIds(ids);
    }

    private LambdaQueryWrapper<Other> buildQueryWrapper(OtherBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<Other> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getJobType()), Other::getJobType, bo.getJobType());
        lqw.eq(StringUtils.isNotBlank(bo.getJobContent()), Other::getJobContent, bo.getJobContent());
        lqw.eq(StringUtils.isNotBlank(bo.getAttachment()), Other::getAttachment, bo.getAttachment());
        return lqw;
    }

    /**
     * 新增其他教学工作
     *
     * @param bo 其他教学工作
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(OtherBo bo) {
        Other add = MapstructUtils.convert(bo, Other.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改其他教学工作
     *
     * @param bo 其他教学工作
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(OtherBo bo) {
        Other update = MapstructUtils.convert(bo, Other.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(Other entity){
        //TODO 做一些数据校验,如唯一约束
        LambdaQueryWrapper<Other> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(entity.getJobContent()), Other::getJobContent, entity.getJobContent());
        lqw.eq(entity.getJobTime() != null, Other::getJobTime, entity.getJobTime());
        List<Other> result = baseMapper.selectList(lqw);
        if(!result.isEmpty())
            throw new ServiceException("该教学工作量已存在");
    }

    /**
     * 校验并批量删除其他教学工作信息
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
        List<Long> ossIds = baseMapper.selectByIds(ids)
            .stream()
            .map(Other::getAttachment)
            .map(Long::parseLong)
            .collect(Collectors.toList());
        if(!ossIds.isEmpty()){
            ossMapper.deleteWithValidByIds(ossIds,true);
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    @Override
    public Boolean submitByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
        }
        return baseMapper.update(null, new LambdaUpdateWrapper<Other>()
            .set(Other::getState, 1) // 需要修改的字段
            .in(Other::getId, ids)) > 0;
    }

    @Override
    public Boolean auditFailByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
        }
        return baseMapper.update(null, new LambdaUpdateWrapper<Other>()
            .set(Other::getState, 2) // 需要修改的字段
            .in(Other::getId, ids)) > 0;
    }
    @Override
    public Boolean auditPassByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
        }
        return baseMapper.update(null, new LambdaUpdateWrapper<Other>()
            .set(Other::getState, 3) // 需要修改的字段
            .in(Other::getId, ids)) > 0;
    }
}
