package org.dromara.achievement.domain.vo;

import lombok.Data;

/**
 * @Author : Randy Yan
 * @create 2024/12/3 14:51
 * @Description:
 */
@Data
public class AuthorVo {
    private String name;
    private String[] identity;
    private String sysUserId;
    private String sysUserNickName;
    private String[] authorCategory;
    private Integer location; //作者第一单位是否是本单位 1是 0否
    private String address;
    private String category;
    private Integer personalWords;
}
