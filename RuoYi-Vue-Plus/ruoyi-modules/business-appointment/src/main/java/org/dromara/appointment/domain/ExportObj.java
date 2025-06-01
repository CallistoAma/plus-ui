package org.dromara.appointment.domain;

import org.dromara.achievement.domain.Curriculum;
import org.dromara.achievement.domain.Extra;
import org.dromara.achievement.domain.Other;
import org.dromara.achievement.domain.po.AwardPo;

import java.util.List;

public class ExportObj {

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getWork() {
        return work;
    }

    public void setWork(String work) {
        this.work = work;
    }

    public String work;
    public String getBirth() {
        return birth;
    }

    public void setBirth(String birth) {
        this.birth = birth;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getHhh() {
        return hhh;
    }

    public void setHhh(String hhh) {
        this.hhh = hhh;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getIdtype() {
        return idtype;
    }

    public void setIdtype(String idtype) {
        this.idtype = idtype;
    }

    public String getIdnubmer() {
        return idnubmer;
    }

    public void setIdnubmer(String idnubmer) {
        this.idnubmer = idnubmer;
    }

    public String getMinzu() {
        return minzu;
    }

    public void setMinzu(String minzu) {
        this.minzu = minzu;
    }

    public String getZzmm() {
        return zzmm;
    }

    public void setZzmm(String zzmm) {
        this.zzmm = zzmm;
    }

    public String getByyx() {
        return byyx;
    }

    public void setByyx(String byyx) {
        this.byyx = byyx;
    }

    public String getZgxl() {
        return zgxl;
    }

    public void setZgxl(String zgxl) {
        this.zgxl = zgxl;
    }

    public String getZgxw() {
        return zgxw;
    }

    public void setZgxw(String zgxw) {
        this.zgxw = zgxw;
    }

    public String getSxzy() {
        return sxzy;
    }

    public void setSxzy(String sxzy) {
        this.sxzy = sxzy;
    }

    public String getSzks() {
        return szks;
    }

    public void setSzks(String szks) {
        this.szks = szks;
    }

    public String getTxdz() {
        return txdz;
    }

    public void setTxdz(String txdz) {
        this.txdz = txdz;
    }

    public String getXzzw() {
        return xzzw;
    }

    public void setXzzw(String xzzw) {
        this.xzzw = xzzw;
    }

    public String getXzyjszw() {
        return xzyjszw;
    }

    public void setXzyjszw(String xzyjszw) {
        this.xzyjszw = xzyjszw;
    }

    public String getQbsj() {
        return qbsj;
    }

    public void setQbsj(String qbsj) {
        this.qbsj = qbsj;
    }

    public String getJxzc() {
        return jxzc;
    }

    public void setJxzc(String jxzc) {
        this.jxzc = jxzc;
    }

    public String getJxzcsj() {
        return jxzcsj;
    }

    public void setJxzcsj(String jxzcsj) {
        this.jxzcsj = jxzcsj;
    }

    public String getSelf1() {
        return self1;
    }

    public void setSelf1(String self1) {
        this.self1 = self1;
    }

    public String getSelf2() {
        return self2;
    }

    public void setSelf2(String self2) {
        this.self2 = self2;
    }

    public String getSelf3() {
        return self3;
    }

    public void setSelf3(String self3) {
        this.self3 = self3;
    }

    public String getSelf4() {
        return self4;
    }

    public void setSelf4(String self4) {
        this.self4 = self4;
    }

    public String getPromise1() {
        return promise1;
    }

    public void setPromise1(String promise1) {
        this.promise1 = promise1;
    }

    public String getPromise2() {
        return promise2;
    }

    public void setPromise2(String promise2) {
        this.promise2 = promise2;
    }

    public String getPromise3() {
        return promise3;
    }

    public void setPromise3(String promise3) {
        this.promise3 = promise3;
    }

    private String name;
    private String sex;
    private String birth;
    private String email;
    private String region;
    private String hhh;
    private String phone;
    private String idtype;
    private String idnubmer;

    public String getDegree() {
        return degree;
    }

    public void setDegree(String degree) {
        this.degree = degree;
    }

    private String degree;

    private String minzu;
    private String zzmm;
    private String byyx;
    private String zgxl;
    private String zgxw;
    private String sxzy;
    private String szks;
    private String txdz;
    private String xzzw;
    private String xzyjszw;
    private String qbsj;
    private String jxzc;

    public String getJg() {
        return jg;
    }

    public void setJg(String jg) {
        this.jg = jg;
    }

    private String jg;
    private String jxzcsj;
    private String self1;
    private String self2;
    private String self3;
    private String self4;
    private String promise1;
    private String promise2;
    private String promise3;

    private List<AwardPo> awardPoList;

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

    //课堂内工作
    private List<Curriculum> curricula;

    private List<Extra> extra;

    private List<Other> other;

    private SelfAppraise self;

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

    private Promise promise;
}
