package org.dromara.achievement.domain.vo;

/**
 * @Author : Randy Yan
 * @create 2024/10/26 15:37
 * @Description:
 */

import com.baomidou.mybatisplus.annotation.TableField;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.achievement.domain.po.AchUserPo;
import org.dromara.achievement.typehandler.StringToLongListTypeHandler;

import java.util.List;

/**
 * 成就用户 VO
 */
@Data
@AutoMapper(target = AchUserPo.class)
public class AchUserVo {

    private Long id;

    private Long originDataId;

    private String achTitle;

    private List<Long> userIds;

    private List<Long> deptIds;

    private Long userId;

    private Long deptId;

    private List<String> userNames;

    private List<String> deptNames;

    private String allAuthors;

    private Integer achType;

    private String tempId; //仅作修改匹配数据使用

    private Integer dataSource;
}
