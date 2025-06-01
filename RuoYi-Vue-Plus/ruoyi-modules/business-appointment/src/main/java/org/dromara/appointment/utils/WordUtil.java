package org.dromara.appointment.utils;

import cn.hutool.json.JSONArray;
import com.alibaba.fastjson.JSONObject;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.apache.ibatis.annotations.Mapper;
import org.dromara.achievement.domain.Curriculum;
import org.dromara.achievement.domain.Extra;
import org.dromara.achievement.domain.Other;
import org.dromara.achievement.domain.po.AwardPo;
import org.dromara.achievement.mapper.AwardMapper;
import org.dromara.achievement.mapper.CurriculumMapper;
import org.dromara.achievement.mapper.ExtraMapper;
import org.dromara.achievement.mapper.OtherMapper;
import org.dromara.appointment.domain.*;
import org.dromara.appointment.domain.vo.ClinicalExperienceVo;
import org.dromara.appointment.domain.vo.EduExperienceVo;
import org.dromara.appointment.domain.vo.PersonInfoVo;
import org.dromara.appointment.domain.vo.WorkExperienceVo;
import org.dromara.appointment.mapper.*;
import org.dromara.appointment.service.impl.PersonInfoServiceImpl;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.dromara.appointment.service.*;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Word文档工具类
 */
@RequiredArgsConstructor
@Service
public class WordUtil {

    private final Configuration configuration;

    private final AppointmentTableMapper baseMapper;
    private final PersonInfoMapper personInfoMapper ;
//    private final PersonInfoServiceImpl personInfoService ;

    private final AchievementInfoMapper achievementInfoMapper;

    private final AwardMapper awardMapper;

    private final TeachInfoMapper teachInfoMapper;

    private final CurriculumMapper curriculumMapper;
    private final ExtraMapper extraMapper;
    private final OtherMapper otherMapper;

    private final SelfAppraiseMapper selfAppraiseMapper;
    private final PromiseMapper promiseMapper;

    @Autowired // @Autowired 注解可以省略，Spring 4.3+ 会自动注入构造函数参数
    public WordUtil(AppointmentTableMapper baseMapper,
                    PersonInfoMapper personInfoMapper,
//                    PersonInfoService personInfoService,
                    AchievementInfoMapper achievementInfoMapper,
                    AwardMapper awardMapper,
                    TeachInfoMapper teachInfoMapper,
                    CurriculumMapper curriculumMapper,
                    ExtraMapper extraMapper,
                    OtherMapper otherMapper,
                    SelfAppraiseMapper selfAppraiseMapper,
                    PromiseMapper promiseMapper) {
        // 初始化FreeMarker配置
        this.configuration = new Configuration(Configuration.VERSION_2_3_28);
        this.configuration.setClassForTemplateLoading(getClass(), "/templates");
        this.configuration.setDefaultEncoding("UTF-8");

        // 注入所有Mapper和Service
        this.baseMapper = baseMapper;
        this.personInfoMapper = personInfoMapper;
//        this.personInfoService = personInfoService;
        this.achievementInfoMapper = achievementInfoMapper;
        this.awardMapper = awardMapper;
        this.teachInfoMapper = teachInfoMapper;
        this.curriculumMapper = curriculumMapper;
        this.extraMapper = extraMapper;
        this.otherMapper = otherMapper;
        this.selfAppraiseMapper = selfAppraiseMapper;
        this.promiseMapper = promiseMapper;
    }

    /**
     * 导出Word文档
     *
     * @param id       对象ID
     * @param response HTTP响应
     */
    public void export(Integer id, HttpServletResponse response) {
        ExportObj exportObj = getById(id);
        Map<String, Object> model = new HashMap<>();
        model.put("obj", exportObj);

        String templateName = "xxx.ftl";
        String fileName = "商品出库单_" + System.currentTimeMillis() + ".docx";

        try {
            // 设置响应头
            response.reset();
            response.setCharacterEncoding("UTF-8");
            response.setContentType("application/vnd.openxmlformats-officedocument.wordprocessingml.document");
            response.setHeader("Content-Disposition",
                "attachment; filename=" + URLEncoder.encode(fileName, StandardCharsets.UTF_8));

            // 直接输出到响应流，避免临时文件
            try (Writer out = new OutputStreamWriter(response.getOutputStream(), StandardCharsets.UTF_8)) {
                Template template = configuration.getTemplate(templateName);
                template.process(model, out);
            }
        } catch (TemplateException | IOException e) {
            throw new RuntimeException("导出Word文档失败", e);
        }
    }

    public ExportObj getById(Integer appointmentId) {
        // 创建示例数据
        ExportObj exportObj = new ExportObj();

        Map<String,Object> map = new HashMap<>(16);
        AppointmentTable appointmentTable = baseMapper.selectById(96);
        Integer standby1 = appointmentTable.getStandby1();
        Integer achievementId = appointmentTable.getAchievementId();
        Integer teachingWorkloadId = appointmentTable.getTeachingWorkloadId();
        Integer selfEvaluationId = appointmentTable.getSelfEvaluationId();
        Integer promiseId = appointmentTable.getApplicantCommitmentId();

        if (standby1!=null) {
            PersonInfo personInfo = personInfoMapper.selectById(standby1);
//            PersonInfoVo personInfoVo = personInfoService.queryById(standby1);
//            personInfoVo.setEduExperienceList(JSONObject.parseArray(personInfo.getEduExperience(), EduExperienceVo.class));
//            personInfoVo.setWorkExperienceList(JSONObject.parseArray(personInfo.getWorkExperience(), WorkExperienceVo.class));
//            personInfoVo.setClinicalExperienceList(JSONObject.parseArray(personInfo.getClinicalExperience(), ClinicalExperienceVo.class));

//            map.put("personInfo",personInfoVo);
            exportObj.setName(personInfo.getName());
            exportObj.setBirth(personInfo.getBirth());
            exportObj.setEmail(personInfo.getEmail());
            exportObj.setSex(personInfo.getGender());
            exportObj.setRegion(personInfo.getNationality());
            exportObj.setIdnubmer(personInfo.getIdNumber());
            exportObj.setMinzu(personInfo.getEthnicity());
            exportObj.setZzmm(personInfo.getPoliticalStatus());
            exportObj.setDegree(personInfo.getHighestDegree());
            exportObj.setPhone(personInfo.getContactPhone());
            exportObj.setWork(personInfo.getOrganization());
            exportObj.setZgxl(personInfo.getHighestDegree());
            exportObj.setZgxw(personInfo.getHighestEducation());
            exportObj.setJg(personInfo.getNativePlace());
//            exportObj.getHhh()
        }
        System.out.println("achievementId:"+achievementId);

        if (achievementId!=null) {

            AchievementInfo achievementInfo = achievementInfoMapper.selectById(achievementId);
            System.out.println("achievementInfo:"+achievementInfo.toString());
            if (achievementInfo!=null) {
                String awardAchievements = achievementInfo.getAwardAchievements();
                System.out.println("awardAchievements:"+awardAchievements);
                if (StringUtils.isNotBlank(awardAchievements)) {
                    JSONArray jsonArray = new JSONArray(awardAchievements);
                    List<AwardPo> awardPoList = awardMapper.selectByIds(jsonArray.toList(String.class));
                    System.out.println("awardPoList:"+awardPoList.toString());
                    map.put("awardPoList",awardPoList);
                    exportObj.setAwardPoList(awardPoList);
                }
            }
        }

        if (teachingWorkloadId!=null) {
            TeachInfo teachInfo = teachInfoMapper.selectById(teachingWorkloadId);
            if (teachInfo!=null) {
                String info1 = teachInfo.getInfo1();
                if (StringUtils.isNotBlank(info1)) {
                    JSONArray jsonArray = new JSONArray(info1);
                    List<Curriculum> curricula = curriculumMapper.selectByIds(jsonArray.toList(String.class));
                    map.put("curricula",curricula);
                    exportObj.setCurricula(curricula);
                }

                String info2 = teachInfo.getInfo2();
                if (StringUtils.isNotBlank(info2)) {
                    JSONArray jsonArray = new JSONArray(info2);
                    List<Extra> extra = extraMapper.selectByIds(jsonArray.toList(String.class));
                    map.put("extra",extra);
                    exportObj.setExtra(extra);
                }

                String info3 = teachInfo.getInfo3();
                if (StringUtils.isNotBlank(info3)) {
                    JSONArray jsonArray = new JSONArray(info3);
                    List<Other> other = otherMapper.selectByIds(jsonArray.toList(String.class));
                    map.put("other", other);
                    exportObj.setOther(other);
                }
            }
        }
        if (selfEvaluationId!=null) {
            SelfAppraise selfAppraise = selfAppraiseMapper.selectById(selfEvaluationId);
            map.put("selfAppraise",selfAppraise);
        }

        if (promiseId!=null) {
            Promise promise = promiseMapper.selectById(promiseId);
            map.put("promise",promise);
        }
        return exportObj;
    }
}
