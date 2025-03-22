package org.dromara.achievement.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.achievement.domain.dto.AchClaimDto;
import org.dromara.achievement.domain.po.AchClaimPo;
import org.dromara.achievement.domain.vo.AchClaimVo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;

public interface IAchClaimService extends IService<AchClaimPo> {
    TableDataInfo<AchClaimVo> queryPageList(AchClaimDto paperClaimDataDto , PageQuery pageQuery);
}
