package org.dromara.achievement.mapper;


import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.dromara.achievement.domain.po.DictJcrPo;
import org.dromara.achievement.domain.vo.DictJcrVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;


/**
 * JCR映射表
 */

@Mapper
@InterceptorIgnore(dataPermission = "false", tenantLine = "true")
public interface DictJCRMapper extends BaseMapperPlus<DictJcrPo, DictJcrVo> {

    int insert(DictJcrPo record);

    /**
     * 根据靶标期刊查影响因子
     *
     * @param journal
     * @return
     */
    @Select("SELECT impact_factor FROM jcr_if WHERE journal = #{journal}")
    Float getImpactFactorBySourceTitle(@Param("journal") String journal);

    /**
     * 根据issn查影响因子
     *
     * @param issn
     * @return
     */
    @Select("SELECT impact_factor FROM jcr_if WHERE issn = #{issn}")
    Float getImpactFactorByIssn(@Param("issn") String issn);

    /**
     * 根据journal查JCR信息
     * 也可以在JRCMapper.xml文件中添加对应的SQL查询
     *
     * @param journal
     * @return
     */
    @Select("SELECT if_quartile FROM jcr_if WHERE journal = #{journal}")
    String getJCRBySourceTitle(@Param("journal") String journal);

    @Select("SELECT if_quartile FROM jcr_if WHERE issn = #{issn}")
    String getJCRByIssn(@Param("issn") String issn);


}
