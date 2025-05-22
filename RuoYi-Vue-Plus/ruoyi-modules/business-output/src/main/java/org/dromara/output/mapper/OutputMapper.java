package org.dromara.output.mapper;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.output.domain.OutputPo;
import org.dromara.output.dto.ListAchDto;
import org.dromara.output.dto.ListBusinessAchDto;
import org.dromara.output.vo.AchBusinessVo;
import org.dromara.output.vo.AchCountVo;
import org.dromara.output.vo.AchVo;

import java.util.List;

/**
 * @author Xing
 */
@Mapper
public interface OutputMapper extends BaseMapper<OutputPo> {

    List<AchVo> listAch(@Param("dto") ListAchDto listAchDto);

    List<AchBusinessVo> listBusiness(@Param("achType") Integer achType, @Param("originalId") Long originalId,
                                     @Param("businessModule") Integer businessModule);

    List<AchCountVo> getOutputCountMapByUserId(@Param("userId") Long userId, @Param("businessModule") Integer businessModule,
                                               @Param("businessId") Long businessId);

    IPage<JSONObject> listBusinessAchPaper(@Param("page") Page page, @Param("dto") ListBusinessAchDto listBusinessAchDto);

    IPage<JSONObject> listBusinessAch(@Param("page") Page page, @Param("dto") ListBusinessAchDto listBusinessAchDto,
                                      @Param("tableName") String tableName);
}
