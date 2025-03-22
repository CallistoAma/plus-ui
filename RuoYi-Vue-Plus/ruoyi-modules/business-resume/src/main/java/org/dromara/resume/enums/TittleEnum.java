package org.dromara.resume.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 职称枚举类
 * @author Xing
 */
@Getter
@AllArgsConstructor
public enum TittleEnum {

    HIGHEST_TITLE("0", "最高职称"),
    ASSOCIATE_RESEARCH_LIBRARIAN("1", "副研究馆员"),
    ASSOCIATE_RESEARCHER("2", "副研究员"),
    ASSOCIATE_CHIEF_NURSE("3", "副主任护师"),
    ASSOCIATE_CHIEF_TECHNICIAN("4", "副主任技师"),
    ASSOCIATE_CHIEF_PHARMACIST("5", "副主任药师"),
    ASSOCIATE_CHIEF_PHYSICIAN("6", "副主任医师"),
    SENIOR_ENGINEER("7", "高级工程师"),
    SENIOR_ACCOUNTANT("8", "高级会计师"),
    SENIOR_ECONOMIST("9", "高级经济师"),
    ENGINEER("10", "工程师"),
    LIBRARIAN("11", "馆员"),
    NURSE_PRACTITIONER("12", "护师"),
    NURSE("13", "护士"),
    ACCOUNTANT("14", "会计师"),
    JUNIOR_ACCOUNTANT("15", "会计员"),
    TECHNICIAN("16", "技师"),
    ASSISTANT_TECHNICIAN("17", "技士"),
    PROFESSOR("18", "教授"),
    SENIOR_PROFESSOR_ACCOUNTANT("19", "教授、研究员级高级会计师"),
    ECONOMIST("20", "经济师"),
    STATISTICIAN("21", "统计师"),
    PRIMARY_HEALTH_ADMINISTRATION("22", "卫生管理（初级师）"),
    RESEARCH_TRAINEE("23", "研究实习员"),
    RESEARCHER("24", "研究员"),
    PHARMACIST("25", "药师"),
    JUNIOR_PHARMACIST("26", "药士"),
    PHYSICIAN("27", "医师"),
    JUNIOR_PHYSICIAN("28", "医士"),
    HOSPITAL_ADMINISTRATOR("29", "医院管理（中级）"),
    HEAD_NURSE("30", "主管护师"),
    HEAD_TECHNICIAN("31", "主管技师"),
    HEAD_PHARMACIST("32", "主管药师"),
    CHIEF_NURSE("33", "主任护师"),
    CHIEF_TECHNICIAN("34", "主任技师"),
    CHIEF_PHARMACIST("35", "主任药师"),
    CHIEF_PHYSICIAN("36", "主任医师"),
    ATTENDING_PHYSICIAN("37", "主治医师"),
    ASSISTANT_ENGINEER("38", "助理工程师"),
    ASSISTANT_LIBRARIAN("39", "助理馆员"),
    ASSISTANT_ACCOUNTANT("40", "助理会计师"),
    ASSISTANT_RESEARCHER("41", "助理研究员");

    private final String value;
    private final String desc;

    private final static Map<String, String> MAP = new ConcurrentHashMap<>(TittleEnum.values().length);

    static {
        for (TittleEnum enums : TittleEnum.values()) {
            MAP.put(enums.getValue(), enums.getDesc());
        }
    }

    public static String getDescByValue(String value) {
        return MAP.get(value);
    }
}
