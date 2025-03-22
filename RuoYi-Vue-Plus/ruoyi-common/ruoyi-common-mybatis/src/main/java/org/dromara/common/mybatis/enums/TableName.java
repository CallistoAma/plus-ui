package org.dromara.common.mybatis.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/**
 * 表名枚举类，使用Map保存映射关系
 *
 * @author Liu Yang
 * @date 2024-09-23
 */
@Getter
@AllArgsConstructor
public enum TableName {

    ACH_PAPER_HANDLE(0,"ach_paper_handle"),
    ACH_STANDARD(1,"ach_standard"),
    ACH_PATENT(2,"ach_patent"),
    ACH_AWARD(3,"ach_award"),
    ACH_GUIDELINE(4,"ach_guideline"),
    ACH_BOOK_INFO(4,"ach_book_info"),
    ;

    public static final HashSet<String> TABLES = new HashSet<>();
    private static final Map<Integer, TableName> ENUM_MAP = new HashMap<>();

    static {
        for (TableName item : TableName.values()) {
            ENUM_MAP.put(item.getValue(), item);
            TABLES.add(item.table);
        }
    }

    /**
     * 编号
     */
    private final Integer value;
    /**
     * 表名
     */
    private final String table;

    // 从value得到枚举
    public static TableName getEnum(Integer value) {
        TableName tableName = ENUM_MAP.get(value);
        if (tableName == null) {
            throw new RuntimeException("无效值");
        }
        return tableName;
    }

    // 从value得到table
    public static String getTable(Integer value) {
        TableName tableName = ENUM_MAP.get(value);
        if (tableName == null) {
            return null;
        }
        return tableName.getTable();
    }

    @Override
    public String toString() {
        return table.toUpperCase();
    }
}
