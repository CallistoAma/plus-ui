package org.dromara.achievement.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.dromara.achievement.domain.Curriculum;
import org.dromara.achievement.domain.Extra;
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
import org.dromara.achievement.domain.bo.ExtraBo;
import org.dromara.achievement.domain.vo.ExtraVo;
import org.dromara.achievement.domain.Extra;
import org.dromara.achievement.mapper.ExtraMapper;
import org.dromara.achievement.service.ExtraService;

import java.util.List;
import java.util.Map;
import java.util.Collection;
import java.util.stream.Collectors;

/**
 * 课外教学Service业务层处理
 *
 * @author Lion Li
 * @date 2025-02-24
 */
@RequiredArgsConstructor
@Service
public class ExtraServiceImpl implements ExtraService {

    private final ExtraMapper baseMapper;
    private final SysOssServiceImpl ossMapper;

    /**
     * 查询课外教学
     *
     * @param id 主键
     * @return 课外教学
     */
    @Override
    public ExtraVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询课外教学列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 课外教学分页列表
     */
    @Override
    public TableDataInfo<ExtraVo> queryPageList(ExtraBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<Extra> lqw = buildQueryWrapper(bo);
        Page<ExtraVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的课外教学列表
     *
     * @param bo 查询条件
     * @return 课外教学列表
     */
    @Override
    public List<ExtraVo> queryList(ExtraBo bo) {
        LambdaQueryWrapper<Extra> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    @Override
    public List<ExtraVo> listDataByids(List<Long> ids) {
        return baseMapper.selectVoByIds(ids);
    }

    private LambdaQueryWrapper<Extra> buildQueryWrapper(ExtraBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<Extra> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getJobContent()), Extra::getJobContent, bo.getJobContent());
        lqw.eq(StringUtils.isNotBlank(bo.getJobType()), Extra::getJobType, bo.getJobType());
        lqw.eq(StringUtils.isNotBlank(bo.getAttachment()), Extra::getAttachment, bo.getAttachment());
        return lqw;
    }

    /**
     * 新增课外教学
     *
     * @param bo 课外教学
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(ExtraBo bo) {
        Extra add = MapstructUtils.convert(bo, Extra.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改课外教学
     *
     * @param bo 课外教学
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(ExtraBo bo) {
        Extra update = MapstructUtils.convert(bo, Extra.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(Extra entity){
        //TODO 做一些数据校验,如唯一约束
        LambdaQueryWrapper<Extra> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(entity.getJobContent()), Extra::getJobContent, entity.getJobContent());
        List<Extra> result = baseMapper.selectList(lqw);
        if(!result.isEmpty())
            throw new ServiceException("该教学工作量已存在");
    }

    /**
     * 校验并批量删除课外教学信息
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
            .map(Extra::getAttachment)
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
        return baseMapper.update(null, new LambdaUpdateWrapper<Extra>()
            .set(Extra::getState, 1) // 需要修改的字段
            .in(Extra::getId, ids)) > 0;
    }

    @Override
    public Boolean auditFailByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
        }
        return baseMapper.update(null, new LambdaUpdateWrapper<Extra>()
            .set(Extra::getState, 2) // 需要修改的字段
            .in(Extra::getId, ids)) > 0;
    }
    @Override
    public Boolean auditPassByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
        }
        return baseMapper.update(null, new LambdaUpdateWrapper<Extra>()
            .set(Extra::getState, 3) // 需要修改的字段
            .in(Extra::getId, ids)) > 0;
    }
}
