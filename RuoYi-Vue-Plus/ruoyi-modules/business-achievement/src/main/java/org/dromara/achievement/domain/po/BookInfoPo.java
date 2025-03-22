package org.dromara.achievement.domain.po;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
@TableName("ach_book_info")
public class BookInfoPo {
    @TableId
    private Long id; // 主键ID
    private String unit; // 单位
    private String bookName; // 著作名称
    private String author; // 作者
    private String authorJson; // 作者
    private String authorAffiliation; // 作者署名单位
    private String category; // 类别（主编、副主编、编委、编写等）
    private Integer totalWords; // 著作总字数（千字）
    private Integer personalWords; // 本人撰写字数（千字）
    private String bookType; // 著作类别（专著、教科书、编著）
    private String publisher; // 出版社
    private String publishLocation; // 出版地
    private String isbn; // 书号
    private String publishDate; // 出版日期
    private String remarks; // 备注
      // 认领状态
    private Integer claimState;

    private Long file;
}
