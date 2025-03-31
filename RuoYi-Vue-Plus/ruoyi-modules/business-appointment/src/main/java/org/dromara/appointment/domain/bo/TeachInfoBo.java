package org.dromara.appointment.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Getter;
import org.dromara.appointment.domain.TeachInfo;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 教学信息业务对象
 *
 * @author
 * @date 2025-03-08
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = TeachInfo.class, reverseConvertGenerate = false)
public class TeachInfoBo extends BaseEntity {

    /**
     * id 字段，作为主键，自增整数类型
     */
    private Integer id;

    /**
     * 用户 ID
     */
    @Getter
    private Long userid;

    /**
     * 职位 ID
     */
    @Getter
    private Integer positionid;

    /**
     * 课堂教学，使用 JSON 类型存储相关数据
     */
    private String info1;

    /**
     * 课堂内教学，使用 JSON 类型存储相关数据
     */
    private String info2;

    /**
     * 其他教学，使用 JSON 类型存储相关数据
     */
    private String info3;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 扩展 JSON 数据
     */
    private String extJson;

    /**
     * 备用字段 1
     */
    private String standby1;

    /**
     * 备用字段 2
     */
    private String standby2;

    public void setUserid(Long userid) {
        this.userid = userid;
    }

    public void setPositionid(Integer positionid) {
        this.positionid = positionid;
    }
}
