package org.dromara.achievement.domain.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;
import org.dromara.achievement.typehandler.StringToLongListTypeHandler;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;


@Data
@TableName("ach_user")
@Accessors(chain = true)
public class AchUserPo implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long Id;  // 认领唯一标识

    private Long originDataId;

    private Integer achType;

    @TableField(value = "user_ids",typeHandler = StringToLongListTypeHandler.class) // 数据库中 user_ids 字段为逗号分隔的字符串
    private List<Long> userIds;

    @TableField(value =  "dept_ids",typeHandler = StringToLongListTypeHandler.class) // 数据库中 dept_ids 字段为逗号分隔的字符串
    private List<Long> deptIds;

    private Integer dataSource;

    private String allAuthors;

    private String achTitle;

}
