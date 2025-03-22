package org.dromara.common.mybatis.core.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;

/**
 * Created by zhangchen on 2020/3/29.
 */
@Data
public class IdField implements Serializable{

    private static final long serialVersionUID = -47787789784928184L;

    @TableId
    private Long id;
}
