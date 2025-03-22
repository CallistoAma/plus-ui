package org.dromara.resume.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.dromara.resume.domain.ResumePo;

import java.util.List;
import java.util.Map;

/**
 * @author Xing
 */
@Mapper
public interface ResumeMapper extends BaseMapper<ResumePo> {

    @Select("SELECT r.user_id as userId, o.url as url " +
        "FROM resume AS r " +
        "LEFT JOIN sys_oss AS o ON r.signature_oss_id = o.oss_id " +
        "WHERE r.user_id IN (${userIds})")
    List<Map<Long, String>> listSignature(@Param("userIds") String userIds);
}
