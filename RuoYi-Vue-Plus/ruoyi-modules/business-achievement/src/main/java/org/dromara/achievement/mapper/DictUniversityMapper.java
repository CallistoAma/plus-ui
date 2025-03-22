package org.dromara.achievement.mapper;


import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.dromara.achievement.domain.po.DictUniversityPo;
import org.springframework.data.repository.query.Param;

/**
 * <p>
 * Mapper 接口
 * </p>
 *
 * @author Liu Yang
 * @since 2024-07-11
 */
@Mapper
@InterceptorIgnore(dataPermission = "false", tenantLine = "true")
public interface DictUniversityMapper extends BaseMapper<DictUniversityPo> {
    @Select(value = "select zh from dict_university where en = #{en}")
    String selectZh(@Param("en") String en);

}
