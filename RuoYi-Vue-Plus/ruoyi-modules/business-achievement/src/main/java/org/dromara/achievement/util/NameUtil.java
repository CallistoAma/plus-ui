package org.dromara.achievement.util;

import com.github.houbb.pinyin.constant.enums.PinyinStyleEnum;
import com.github.houbb.pinyin.util.PinyinHelper;

import java.util.*;

public class NameUtil {

    // 定义了一组常见的复姓
    private static final HashSet<String> COMPOUND_LAST_NAME_SET = new HashSet<>(Arrays.asList(
        "欧阳", "太史", "上官", "端木", "司马", "东方", "独孤", "南宫", "万俟", "闻人", "夏侯", "诸葛", "尉迟", "公羊",
        "赫连", "澹台", "皇甫", "宗政", "濮阳", "公冶", "太叔", "申屠", "公孙", "慕容", "仲孙", "钟离", "长孙", "宇文",
        "司徒", "鲜于", "司空", "闾丘", "子车", "亓官", "司寇", "巫马", "公西", "颛孙", "壤驷", "公良", "漆雕", "乐正",
        "宰父", "谷梁", "拓跋", "夹谷", "轩辕", "令狐", "段干", "百里", "呼延", "东郭", "南门", "羊舌", "微生", "公户",
        "公玉", "公仪", "梁丘", "公仲", "公上", "公门", "公山", "公坚", "左丘", "公伯", "西门", "公祖", "第五", "公乘",
        "贯丘", "公皙", "南荣", "东里", "东宫", "仲长", "子书", "子桑", "即墨", "达奚", "褚师", "吴铭"));

    // 将字符串的首字母大写
    private static String capitalizeFirstLetter(String fieldName) {
        char[] chars = fieldName.toCharArray();
        chars[0] ^= 32; // 对首字母进行大小写转换
        return String.valueOf(chars);
    }

    // 将单个汉字字符转换为拼音
    private static Set<String> characterToPinyin(char c) {
        if (String.valueOf(c).matches("[\\u4E00-\\u9FA5]")) { // 判断是否为汉字
            return new HashSet<>(PinyinHelper.toPinyinList(c, PinyinStyleEnum.INPUT));
        }
        return new HashSet<>(Collections.singletonList(String.valueOf(c))); // 非汉字直接返回
    }

    // 将一个中文名（可能包含复姓）转换为拼音集合
    private static Set<String> nameCNToPinyin(String nameCN) {
        Set<String> res = new HashSet<>();
        // 判断是否为复姓，确定姓氏的结束位置
        int pos = COMPOUND_LAST_NAME_SET.contains(nameCN.substring(0, 2)) ? 2 : 1;

        char[] chars = nameCN.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            Set<String> set = characterToPinyin(chars[i]);
            if (res.isEmpty()) {
                res.addAll(set);
            } else {
                String split = (i == pos ? ", " : " "); // 在姓氏和名字之间添加逗号
                Set<String> temp = new HashSet<>();
                for (String s1 : res) {
                    for (String s2 : set) {
                        temp.add(s1 + split + s2);
                    }
                }
                res = temp;
            }
        }
        return res;
    }

    // 将拼音转换为简单格式的英文名
    private static String pinyinToNameENSimple(String pinyin) {
        int pos = pinyin.indexOf(',');
        String[] lastNameSplit = pinyin.substring(0, pos).trim().split(" ");
        String[] firstNameSplit = pinyin.substring(pos + 1).trim().split(" ");

        // 构造姓
        StringBuilder lastNameBuilder = new StringBuilder(capitalizeFirstLetter(lastNameSplit[0]));
        for (int i = 1; i < lastNameSplit.length; i++) {
            lastNameBuilder.append(lastNameSplit[i]);
        }
        String lastName = lastNameBuilder.toString();

        // 构造名
        StringBuilder firstName = new StringBuilder(capitalizeFirstLetter(firstNameSplit[0]));
        for (int i = 1; i < firstNameSplit.length; i++) {
            firstName.append(firstNameSplit[i]);
        }
        return lastName + " " + firstName;
    }

    // 将拼音转换为多种格式的英文名
    private static Set<String> pinyinToNameEN(String pinyin) {
        int pos = pinyin.indexOf(',');
        String[] lastNameSplit = pinyin.substring(0, pos).trim().split(" ");
        String[] firstNameSplit = pinyin.substring(pos + 1).trim().split(" ");

        Set<String> res = new HashSet<>();

        // 构造姓
        StringBuilder lastNameBuilder = new StringBuilder(capitalizeFirstLetter(lastNameSplit[0]));
        for (int i = 1; i < lastNameSplit.length; i++) {
            lastNameBuilder.append(lastNameSplit[i]);
        }
        String lastName = lastNameBuilder.toString();

        // 构造名
        StringBuilder firstName;

        // Wang Xiaoming
        firstName = new StringBuilder(capitalizeFirstLetter(firstNameSplit[0]));
        for (int i = 1; i < firstNameSplit.length; i++) {
            firstName.append(firstNameSplit[i]);
        }
        res.add(lastName + " " + firstName);

        // WANG Xiaoming
        res.add(lastName.toUpperCase() + " " + firstName);

        // Wang, Xiaoming
        res.add(lastName + ", " + firstName);

        // WANG, Xiaoming
        res.add(lastName.toUpperCase() + ", " + firstName);

        // Wang, Xiao-Ming
        firstName = new StringBuilder(capitalizeFirstLetter(firstNameSplit[0]));
        for (int i = 1; i < firstNameSplit.length; i++) {
            firstName.append("-").append(capitalizeFirstLetter(firstNameSplit[i]));
        }
        res.add(lastName + ", " + firstName);

        // Wang, Xiao Ming
        firstName = new StringBuilder(capitalizeFirstLetter(firstNameSplit[0]));
        for (int i = 1; i < firstNameSplit.length; i++) {
            firstName.append(" ").append(capitalizeFirstLetter(firstNameSplit[i]));
        }
        res.add(lastName + ", " + firstName);

        // Wang XM
        firstName = new StringBuilder();
        for (String s : firstNameSplit) {
            firstName.append((char) (s.charAt(0) ^ 32));
        }
        res.add(lastName + " " + firstName);
        res.add(firstName + " " + lastName);

        // Wang, XM
        res.add(lastName + ", " + firstName);
        res.add(firstName + ", " + lastName);

        // Wang, X-M
        firstName = new StringBuilder("" + (char) (firstNameSplit[0].charAt(0) ^ 32));
        for (int i = 1; i < firstNameSplit.length; i++) {
            firstName.append("-").append((char) (firstNameSplit[i].charAt(0) ^ 32));
        }
        res.add(lastName + ", " + firstName);

        // Wang, X. M.
        firstName = new StringBuilder((char) (firstNameSplit[0].charAt(0) ^ 32) + ".");
        for (int i = 1; i < firstNameSplit.length; i++) {
            firstName.append(" ").append((char) (firstNameSplit[i].charAt(0) ^ 32)).append(".");
        }
        res.add(lastName + ", " + firstName);

        // Wang, X. -M
        firstName = new StringBuilder((char) (firstNameSplit[0].charAt(0) ^ 32) + ".");
        for (int i = 1; i < firstNameSplit.length; i++) {
            firstName.append(" -").append((char) (firstNameSplit[i].charAt(0) ^ 32)).append(".");
        }
        res.add(lastName + ", " + firstName);

        return res;
    }

    // 将一个名字转换为简单格式的英文名集合
    public static Set<String> nameToENSimple(String name) {
        Set<String> set = new HashSet<>();
        if (name.matches(".*[\\u4E00-\\u9FA5].*")) { // 判断是否包含汉字
            Set<String> pinyinSet = nameCNToPinyin(name);
            for (String pinyin : pinyinSet) {
                set.add(pinyinToNameENSimple(pinyin));
            }
        } else {
            set.add(name); // 如果没有汉字，直接返回原名
        }
        return set;
    }

    // 将一个名字转换为多种格式的英文名集合
    public static Set<String> nameToEN(String name) {
        Set<String> set = new HashSet<>();
        set.add(name); // 添加原始名字
        if (name.matches(".*[\\u4E00-\\u9FA5].*")) { // 判断是否包含汉字
            Set<String> pinyinSet = nameCNToPinyin(name);
            for (String pinyin : pinyinSet) {
                set.addAll(pinyinToNameEN(pinyin));
            }
        } else {
            set.addAll(pinyinNameToEN(name)); // 添加拼音名字的多种格式
        }
        return set;
    }

    // 将拼音名字转换为多种格式的英文名集合
    private static Set<String> pinyinNameToEN(String name) {
        Set<String> res = new HashSet<>();
        // 处理拼音名字的姓和名
        String[] parts = name.split("(?<=\\p{Ll})(?=\\p{Lu})");
        String lastName = parts[0];
        String firstName = name.substring(lastName.length());

        // 构造名的缩写形式
        StringBuilder firstNameInitials = new StringBuilder();
        for (String s : parts) {
            if (s.length() > 0) {
                firstNameInitials.append(s.charAt(0));
            }
        }

        // 生成各种格式的英文名
        String lastNameCap = capitalizeFirstLetter(lastName);
        String firstNameCap = capitalizeFirstLetter(firstName);
        String firstNameInitialsStr = firstNameInitials.toString().toUpperCase();

        res.add(lastNameCap + " " + firstNameCap);
        res.add(lastNameCap.toUpperCase() + " " + firstNameCap);
        res.add(lastNameCap + ", " + firstNameCap);
        res.add(lastNameCap.toUpperCase() + ", " + firstNameCap);
        res.add(lastNameCap + ", " + firstNameCap.replaceAll("(?<=\\p{Lu})(?=\\p{Lu})", "-"));
        res.add(lastNameCap + ", " + firstNameCap.replaceAll("(?<=\\p{Lu})(?=\\p{Lu})", " "));
        res.add(lastNameCap + " " + firstNameInitialsStr.replaceAll("(.)", "$1 "));
        res.add(firstNameInitialsStr + " " + lastNameCap);
        res.add(firstNameCap + " " + lastNameCap);
        res.add(firstNameCap.toUpperCase() + " " + lastNameCap);
        res.add(lastNameCap + ", " + firstNameInitialsStr);
        res.add(firstNameInitialsStr + ", " + lastNameCap);
        res.add(lastNameCap + ", " + firstNameInitialsStr.replaceAll("(.)", "$1-").replaceAll("-$", ""));
        res.add(lastNameCap + ", " + firstNameInitialsStr.replaceAll("(.)", "$1. ").replaceAll(" $", "."));
        res.add(lastNameCap + ", " + firstNameInitialsStr.replaceAll("(.)", "$1. -").replaceAll(" -$", "."));
        res.add(firstNameCap + " " + lastNameCap.toUpperCase());
        res.add(firstNameCap.toUpperCase() + ", " + lastNameCap.toUpperCase());
        res.add(firstNameInitialsStr + ", " + lastNameCap.toUpperCase());
        res.add(firstNameInitialsStr.replaceAll("(.)", "$1.") + " " + lastNameCap.toUpperCase());
        res.add(firstNameInitialsStr.replaceAll("(.)", "$1. ") + lastNameCap.toUpperCase());
        res.add(firstNameCap + "-" + lastNameCap);
        res.add(firstNameCap.replaceAll("(?<=\\p{Ll})(?=\\p{Lu})", " ") + " " + lastNameCap);
        res.add(lastNameCap + ", " + firstNameCap.replaceAll("(?<=\\p{Lu})(?=\\p{Lu})", "-"));
        res.add(lastNameCap + " " + firstNameCap.replaceAll("(?<=\\p{Lu})(?=\\p{Lu})", "-"));
        res.add(lastNameCap.toUpperCase() + " " + firstNameCap.toUpperCase());

        return res;
    }

    // 将英文名中的字母全部转换为小写
    public static String lowercase(String name) {
        if (name.matches(".*[\\u4E00-\\u9FA5].*")) { // 如果包含汉字，直接返回
            return name;
        }
        StringBuilder res = new StringBuilder();
        for (char c : name.toCharArray()) {
            if (Character.isLetter(c)) {
                res.append(Character.toLowerCase(c)); // 将字母转换为小写
            }
        }
        return res.toString();
    }

    // 将英文名中的字母全部转换为小写，保留特定的转义字符
    public static String lowercase(String name, char escape) {
        if (name.matches(".*[\\u4E00-\\u9FA5].*")) { // 如果包含汉字，直接返回
            return name;
        }
        StringBuilder res = new StringBuilder();
        for (char c : name.toCharArray()) {
            if (Character.isLetter(c)) {
                res.append(Character.toLowerCase(c)); // 将字母转换为小写
            } else if (c == escape) {
                res.append(c); // 保留转义字符
            }
        }
        return res.toString();
    }

    // 将列表中的每个英文名都转换为小写
    public static List<String> lowercase(List<String> list) {
        list.replaceAll(NameUtil::lowercase);
        return list;
    }

    // 将列表中的每个英文名都转换为小写，保留特定的转义字符
    public static List<String> lowercase(List<String> list, char escape) {
        list.replaceAll(name -> lowercase(name, escape));
        return list;
    }

    // 测试
//    public static void main(String[] args) {
//        Set<String> strings = nameToEN("ZhuYongsheng");
//        strings.forEach(System.out::println);
//    }
}
