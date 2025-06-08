package org.dromara.appointment.domain;

import org.dromara.achievement.domain.Curriculum;
import org.dromara.achievement.domain.Extra;
import org.dromara.achievement.domain.Other;
import org.dromara.achievement.domain.po.AwardPo;
import org.dromara.appointment.domain.vo.AcademicPositionVo;
import org.dromara.appointment.domain.vo.ClinicalExperienceVo;
import org.dromara.appointment.domain.vo.EduExperienceVo;
import org.dromara.appointment.domain.vo.WorkExperienceVo;

import java.util.List;

public class ExportObj {
    public PersonInfo getPersonInfo() {
        return personInfo;
    }

    public void setPersonInfo(PersonInfo personInfo) {
        this.personInfo = personInfo;
    }

    public List<AwardPo> getAwardPoList() {
        return awardPoList;
    }

    public void setAwardPoList(List<AwardPo> awardPoList) {
        this.awardPoList = awardPoList;
    }

    public List<Curriculum> getCurricula() {
        return curricula;
    }

    public void setCurricula(List<Curriculum> curricula) {
        this.curricula = curricula;
    }

    public String getHospitalApprove() {
        return hospitalApprove;
    }

    public void setHospitalApprove(String hospitalApprove) {
        this.hospitalApprove = hospitalApprove;
    }

    public String getHospitalMessage() {
        return hospitalMessage;
    }

    public void setHospitalMessage(String hospitalMessage) {
        this.hospitalMessage = hospitalMessage;
    }

    public String getHospitalDate() {
        return hospitalDate;
    }

    public void setHospitalDate(String hospitalDate) {
        this.hospitalDate = hospitalDate;
    }

    public String getAcaApprove() {
        return acaApprove;
    }

    public void setAcaApprove(String acaApprove) {
        this.acaApprove = acaApprove;
    }

    public String getAcaMessage() {
        return acaMessage;
    }

    public void setAcaMessage(String acaMessage) {
        this.acaMessage = acaMessage;
    }

    public String getAcaDate() {
        return acaDate;
    }

    public void setAcaDate(String acaDate) {
        this.acaDate = acaDate;
    }

    public String getSchoolApprove() {
        return schoolApprove;
    }

    public void setSchoolApprove(String schoolApprove) {
        this.schoolApprove = schoolApprove;
    }

    public String getSchoolMessage() {
        return schoolMessage;
    }

    public void setSchoolMessage(String schoolMessage) {
        this.schoolMessage = schoolMessage;
    }

    public String getSchoolDate() {
        return schoolDate;
    }

    public void setSchoolDate(String schoolDate) {
        this.schoolDate = schoolDate;
    }
    public List<Extra> getExtra() {
        return extra;
    }

    public void setExtra(List<Extra> extra) {
        this.extra = extra;
    }

    public List<Other> getOther() {
        return other;
    }

    public void setOther(List<Other> other) {
        this.other = other;
    }

    public SelfAppraise getSelf() {
        return self;
    }

    public void setSelf(SelfAppraise self) {
        this.self = self;
    }

    public Promise getPromise() {
        return promise;
    }

    public void setPromise(Promise promise) {
        this.promise = promise;
    }

    public List<AchievementObj> getAch() {
        return ach;
    }

    public void setAch(List<AchievementObj> ach) {
        this.ach = ach;
    }

    public void setWorkExperienceList(List<WorkExperienceVo> workExperienceList) {
        this.workExperienceList = workExperienceList;
    }

    public List<ClinicalExperienceVo> getClinicalExperienceList() {
        return clinicalExperienceList;
    }

    public void setClinicalExperienceList(List<ClinicalExperienceVo> clinicalExperienceList) {
        this.clinicalExperienceList = clinicalExperienceList;
    }

    public List<AcademicPositionVo> getAcademicPositionList() {
        return academicPositionList;
    }

    public void setAcademicPositionList(List<AcademicPositionVo> academicPositionList) {
        this.academicPositionList = academicPositionList;
    }

    public List<EduExperienceVo> getEduExperienceList() {
        return eduExperienceList;
    }

    public void setEduExperienceList(List<EduExperienceVo> eduExperienceList) {
        this.eduExperienceList = eduExperienceList;
    }
    private PersonInfo personInfo;

    private String hospitalApprove; // 医院审核人
    private String hospitalMessage; //医院审核意见
    private String hospitalDate; //医院审核时间

    private String acaApprove; // 学院审核人
    private String acaMessage; //学院审核意见



    private String acaDate; //学院审核时间

    private String schoolApprove; // 学校审核人
    private String schoolMessage; //学校审核意见
    private String schoolDate; //学校审核时间

    private List<AwardPo> awardPoList;


    //课堂内工作
    private List<Curriculum> curricula;


    private List<Extra> extra;

    private List<Other> other;


    private List<AchievementObj> ach;

    private SelfAppraise self;


    private Promise promise;

    public List<WorkExperienceVo> getWorkExperienceList() {
        return workExperienceList;
    }



    private List<EduExperienceVo> eduExperienceList;
    private List<WorkExperienceVo> workExperienceList;

    /**
     * 临床研究经历
     */
    private List<ClinicalExperienceVo> clinicalExperienceList;

    /**
     * 学术任职
     */
    private List<AcademicPositionVo> academicPositionList;
}
