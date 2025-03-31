package org.dromara.achievement.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.compress.utils.Lists;
import org.dromara.achievement.domain.bo.CurriculumBo;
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
import org.dromara.achievement.domain.vo.CurriculumVo;
import org.dromara.achievement.domain.Curriculum;
import org.dromara.achievement.mapper.CurriculumMapper;
import org.dromara.achievement.service.CurriculumService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Collection;
import java.util.stream.Collectors;

/**
 * 课堂教学Service业务层处理
 *
 * @author Lion Li
 * @date 2025-02-23
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class CurriculumServiceImpl implements CurriculumService {

    private final CurriculumMapper baseMapper;
    private final SysOssServiceImpl ossMapper;

    /**
     * 查询课堂教学
     *
     * @param id 主键
     * @return 课堂教学
     */
    @Override
    public CurriculumVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询课堂教学列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 课堂教学分页列表
     */
    @Override
    public TableDataInfo<CurriculumVo> queryPageList(CurriculumBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<Curriculum> lqw = buildQueryWrapper(bo);
        Page<CurriculumVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的课堂教学列表
     *
     * @param bo 查询条件
     * @return 课堂教学列表
     */
    @Override
    public List<CurriculumVo> queryList(CurriculumBo bo) {
        LambdaQueryWrapper<Curriculum> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    /**
     * 批量查询课堂教学列表
     *
     * @param ids id集合
     * @return 课堂教学列表
     */
    @Override
    public List<CurriculumVo> listDataByids(List<Long> ids) {
        return baseMapper.selectVoByIds(ids);
    }

    private LambdaQueryWrapper<Curriculum> buildQueryWrapper(CurriculumBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<Curriculum> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getCourseName()), Curriculum::getCourseName, bo.getCourseName());
        lqw.eq(StringUtils.isNotBlank(bo.getCourseMajor()), Curriculum::getCourseMajor, bo.getCourseMajor());
        lqw.eq(StringUtils.isNotBlank(bo.getCourseType()), Curriculum::getCourseType, bo.getCourseType());
        lqw.eq(StringUtils.isNotBlank(bo.getCourseSemester()), Curriculum::getCourseSemester, bo.getCourseSemester());
        return lqw;
    }

    /**
     * 新增课堂教学
     *
     * @param bo 课堂教学
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(CurriculumBo bo) {
        Curriculum add = MapstructUtils.convert(bo, Curriculum.class);
        validEntityBeforeSave(add);
        log.info("对象值"+add.toString());
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        log.info("返回的id"+add.toString());
        return flag;
    }

    /**
     * 修改课堂教学
     *
     * @param bo 课堂教学
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(CurriculumBo bo) {
        Curriculum update = MapstructUtils.convert(bo, Curriculum.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(Curriculum entity){
        //TODO 做一些数据校验,如唯一约束
        LambdaQueryWrapper<Curriculum> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(entity.getCourseName()), Curriculum::getCourseName, entity.getCourseName());
        lqw.eq(StringUtils.isNotBlank(entity.getCourseSemester()), Curriculum::getCourseSemester, entity.getCourseSemester());
        List<Curriculum> result = baseMapper.selectList(lqw);
        if(!result.isEmpty())
            throw new ServiceException("该课程已存在");
    }

    /**
     * 校验并批量删除课堂教学信息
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
            .map(Curriculum::getAttachment)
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
        return baseMapper.update(null, new LambdaUpdateWrapper<Curriculum>()
            .set(Curriculum::getState, 1) // 需要修改的字段
            .in(Curriculum::getId, ids)) > 0;
    }

    @Override
    public Boolean auditFailByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
        }
        return baseMapper.update(null, new LambdaUpdateWrapper<Curriculum>()
            .set(Curriculum::getState, 2) // 需要修改的字段
            .in(Curriculum::getId, ids)) > 0;
    }
    @Override
    public Boolean auditPassByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
        }
        return baseMapper.update(null, new LambdaUpdateWrapper<Curriculum>()
            .set(Curriculum::getState, 3) // 需要修改的字段
            .in(Curriculum::getId, ids)) > 0;
    }
}
