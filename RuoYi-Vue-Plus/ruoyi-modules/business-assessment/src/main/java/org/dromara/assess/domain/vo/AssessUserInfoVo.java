package org.dromara.assess.domain.vo;


import org.dromara.assess.domain.AssessPersonInfo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;



@Data
@AutoMapper(target = AssessPersonInfo.class)
public class AssessUserInfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 序号
     */
    private Long id;

    /**
     * 考核id
     */
    private Long assessId;

    /**
     * 用户id
     */
    private Long userId;


    /**
     * 考核详情id
     */
    private Long detailId;

    /**
     * 教工号
     */
    private String staffId;

    /**
     * 考核状态
     */
    private Long assessStatus;

    /**
     * 单位
     */
    private String organization;


    /**
     * 姓名
     */
    private String name;

    /**
     * 性别
     */
    private Long Gender ;


    /**
     * 受聘临床教师职务
     */
    private String teachingPosition ;


}
