package org.dromara.achievement.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.achievement.domain.po.BookInfoPo;
import org.dromara.achievement.domain.vo.BookInfoVo;
import org.dromara.common.mybatis.annotation.DataColumn;
import org.dromara.common.mybatis.annotation.DataPermission;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.util.List;

@Mapper
public interface BookInfoMapper extends BaseMapperPlus<BookInfoPo, BookInfoVo> {
    @DataPermission({
        @DataColumn(key = "dataOriginId", value = "id"),
        @DataColumn(key = "dataDeptOriginId", value = "id"),
    })
    List<BookInfoPo> selectList(IPage<BookInfoPo> page, @Param("ew") Wrapper<BookInfoPo> queryWrapper);
}
