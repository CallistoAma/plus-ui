package org.dromara.appointment.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.appointment.domain.TeachInfo;

import java.util.Date;

/**
 * 教学信息值对象
 *
 * @author
 * @date 2025-03-08
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = TeachInfo.class)
public class TeachInfoVo {

    /**
     * id 字段，作为主键，自增整数类型
     */
    private Integer id;

    /**
     * 用户 ID
     */
    private Integer userid;

    /**
     * 职位 ID
     */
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
     * 创建者
     */
    private Long createBy;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新者
     */
    private Long updateBy;

    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 删除标志
     */
    private Integer delFlag;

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
}
