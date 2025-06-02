package org.dromara.assess.domain.vo;


import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.assess.domain.entity.AssessAchievementInfo;

import java.io.Serial;
import java.io.Serializable;


@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = AssessAchievementInfo.class)
public class AssessAchievementInfoVo implements Serializable {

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
     * 获奖成果
     */
    @ExcelProperty(value = "获奖成果")
    private String awardAchievements;

    /**
     * 项目课题
     */
    @ExcelProperty(value = "项目课题")
    private String projectTopics;

    /**
     * 论文著作
     */
    @ExcelProperty(value = "论文著作")
    private String papersWorks;

    /**
     * 平台建设
     */
    @ExcelProperty(value = "平台建设")
    private String platformConstruction;

    /**
     * 知识产权
     */
    @ExcelProperty(value = "知识产权")
    private String intellectualProperty;

    /**
     * 学会任职
     */
    @ExcelProperty(value = "学会任职")
    private String societyPositions;

    /**
     * 重要科研成果
     */
    @ExcelProperty(value = "重要科研成果")
    private String importantScientificAchievements;
}
