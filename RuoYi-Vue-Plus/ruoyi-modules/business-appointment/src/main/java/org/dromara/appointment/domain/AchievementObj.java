package org.dromara.appointment.domain;

public class AchievementObj {
    // 成果类型
    private String achievementType;
    // 成果内容
    private String achievementContent;
    // 具体描述
    private String description;
    // 获得时间
    private String obtainTime;
    // 认定等级
    private String recognitionLevel;

    // 无参构造方法
    public AchievementObj() {
    }

    // 全参构造方法
    public AchievementObj(String achievementType, String achievementContent, String description, String obtainTime, String recognitionLevel) {
        this.achievementType = achievementType;
        this.achievementContent = achievementContent;
        this.description = description;
        this.obtainTime = obtainTime;
        this.recognitionLevel = recognitionLevel;
    }

    // Getter 和 Setter 方法
    public String getAchievementType() {
        return achievementType;
    }

    public void setAchievementType(String achievementType) {
        this.achievementType = achievementType;
    }

    public String getAchievementContent() {
        return achievementContent;
    }

    public void setAchievementContent(String achievementContent) {
        this.achievementContent = achievementContent;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getObtainTime() {
        return obtainTime;
    }

    public void setObtainTime(String obtainTime) {
        this.obtainTime = obtainTime;
    }

    public String getRecognitionLevel() {
        return recognitionLevel;
    }

    public void setRecognitionLevel(String recognitionLevel) {
        this.recognitionLevel = recognitionLevel;
    }

}
