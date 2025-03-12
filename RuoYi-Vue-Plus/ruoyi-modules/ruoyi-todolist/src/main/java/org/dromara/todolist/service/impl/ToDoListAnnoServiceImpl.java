package org.dromara.todolist.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.dromara.todolist.domain.bo.ToDoListAnnoBo;
import org.dromara.todolist.domain.vo.ToDoListAnnoVo;
import org.dromara.todolist.domain.ToDoListAnno;
import org.dromara.todolist.mapper.ToDoListAnnoMapper;
import org.dromara.todolist.service.IToDoListAnnoService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 公告Service业务层处理
 *
 * @author YangRong Lan
 * @date 2025-02-23
 */
@RequiredArgsConstructor
@Service
public class ToDoListAnnoServiceImpl implements IToDoListAnnoService {

    private final ToDoListAnnoMapper baseMapper;

    /**
     * 查询公告
     *
     * @param id 主键
     * @return 公告
     */
    @Override
    public ToDoListAnnoVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询公告列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 公告分页列表
     */
    @Override
    public TableDataInfo<ToDoListAnnoVo> queryPageList(ToDoListAnnoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ToDoListAnno> lqw = buildQueryWrapper(bo);
        Page<ToDoListAnnoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的公告列表
     *
     * @param bo 查询条件
     * @return 公告列表
     */
    @Override
    public List<ToDoListAnnoVo> queryList(ToDoListAnnoBo bo) {
        LambdaQueryWrapper<ToDoListAnno> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ToDoListAnno> buildQueryWrapper(ToDoListAnnoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ToDoListAnno> lqw = Wrappers.lambdaQuery();
        return lqw;
    }

    /**
     * 新增公告
     *
     * @param bo 公告
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(ToDoListAnnoBo bo) {
        ToDoListAnno add = MapstructUtils.convert(bo, ToDoListAnno.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改公告
     *
     * @param bo 公告
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(ToDoListAnnoBo bo) {
        ToDoListAnno update = MapstructUtils.convert(bo, ToDoListAnno.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ToDoListAnno entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除公告信息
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
