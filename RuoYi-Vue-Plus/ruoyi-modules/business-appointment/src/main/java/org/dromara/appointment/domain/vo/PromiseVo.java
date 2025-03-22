package org.dromara.appointment.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.appointment.domain.Promise;

import java.util.Date;

/**
 * 申请承诺值对象
 *
 * @author
 * @date 2025-03-08
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = Promise.class)
public class PromiseVo {

    /**
     * 自增主键，用于唯一标识每条记录
     */
    private Integer id;

    /**
     * 用户id
     */
    private Integer userid;

    /**
     * 职位id
     */
    private Integer positionid;

    /**
     * 申请人姓名，最长 255 个字符
     */
    private String applicant;

    /**
     * 申请的职称，最长 255 个字符
     */
    private String appliedTitle;

    /**
     * 申请的学科，最长 255 个字符
     */
    private String appliedSubject;

    /**
     * 是否接受较低职称，使用布尔类型存储
     */
    private Boolean canAcceptLowerTitle;

    /**
     * 申请人签名，最长 255 个字符
     */
    private String applicantSignature;

    /**
     * 申请日期，使用日期类型存储
     */
    private Date applicationDate;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 扩展 JSON 数据
     */
    private String extJson;

    /**
     * 备用字段1
     */
    private String standby1;

    /**
     * 备用字段2
     */
    private String standby2;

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
}
