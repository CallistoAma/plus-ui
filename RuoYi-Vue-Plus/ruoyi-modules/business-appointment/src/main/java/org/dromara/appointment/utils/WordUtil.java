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
import org.dromara.achievement.domain.po.*;
import org.dromara.achievement.mapper.*;
import org.dromara.appointment.domain.*;
import org.dromara.appointment.domain.vo.ClinicalExperienceVo;
import org.dromara.appointment.domain.vo.EduExperienceVo;
import org.dromara.appointment.domain.vo.PersonInfoVo;
import org.dromara.appointment.domain.vo.WorkExperienceVo;
import org.dromara.appointment.mapper.*;
import org.dromara.appointment.service.impl.PersonInfoServiceImpl;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.workflow.domain.vo.FlowHisTaskVo;
import org.dromara.workflow.service.IFlwInstanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.dromara.appointment.service.*;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.*;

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
    private final PaperOriginDataMapper paperMapper;
    private final StandardMapper standardMapper;
    private final PatentMapper patentMapper;
    private final GuidelineMapper guidelineMapper;
    private final BookInfoMapper  bookInfoMapper;

    private final TeachInfoMapper teachInfoMapper;

    private final CurriculumMapper curriculumMapper;
    private final ExtraMapper extraMapper;
    private final OtherMapper otherMapper;

    private final SelfAppraiseMapper selfAppraiseMapper;
    private final PromiseMapper promiseMapper;
    private final IFlwInstanceService flwInstanceService;

    @Autowired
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
                    PromiseMapper promiseMapper,
                    PaperOriginDataMapper paperMapper,
                    StandardMapper standardMapper,
                    PatentMapper patentMapper,
                    GuidelineMapper guidelineMapper,
                    BookInfoMapper  bookInfoMapper,
                    IFlwInstanceService flwInstanceService
                    ) {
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
        this.paperMapper = paperMapper;
        this.standardMapper = standardMapper;
        this.patentMapper = patentMapper;
        this.guidelineMapper = guidelineMapper;
        this.bookInfoMapper =  bookInfoMapper;
        this.flwInstanceService = flwInstanceService;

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
        AppointmentTable appointmentTable = baseMapper.selectById(100);
        Integer standby1 = appointmentTable.getStandby1();
        Integer achievementId = appointmentTable.getAchievementId();
        Integer teachingWorkloadId = appointmentTable.getTeachingWorkloadId();
        Integer selfEvaluationId = appointmentTable.getSelfEvaluationId();
        Integer promiseId = appointmentTable.getApplicantCommitmentId();
        String businessId = appointmentTable.getStandby2();

        if (standby1!=null) {
            PersonInfo personInfo = personInfoMapper.selectById(standby1);
//            PersonInfoVo personInfoVo = personInfoService.queryById(standby1);
//            personInfoVo.setEduExperienceList(JSONObject.parseArray(personInfo.getEduExperience(), EduExperienceVo.class));
//            personInfoVo.setWorkExperienceList(JSONObject.parseArray(personInfo.getWorkExperience(), WorkExperienceVo.class));
//            personInfoVo.setClinicalExperienceList(JSONObject.parseArray(personInfo.getClinicalExperience(), ClinicalExperienceVo.class));

//            map.put("personInfo",personInfoVo);

            exportObj.setPersonInfo(personInfo);

            exportObj.setEduExperienceList(JSONObject.parseArray(personInfo.getEduExperience(), EduExperienceVo.class));
            exportObj.setWorkExperienceList(JSONObject.parseArray(personInfo.getWorkExperience(), WorkExperienceVo.class));
            exportObj.setClinicalExperienceList(JSONObject.parseArray(personInfo.getClinicalExperience(), ClinicalExperienceVo.class));

        }
        System.out.println("achievementId:"+achievementId);
        List<AchievementObj> ach = new ArrayList<AchievementObj>();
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
                    for(AwardPo award: awardPoList){
                        AchievementObj tempAch = new AchievementObj();
                        tempAch.setAchievementType("获奖成果");
                        tempAch.setDescription(award.getProjectName());
                        tempAch.setAchievementContent(award.getProjectName());
                        tempAch.setRecognitionLevel(award.getLevel());
                        tempAch.setObtainTime(award.getAwardDate());
                        ach.add(tempAch);
                    }
                }


                // 论文数据
                String papersWorks = achievementInfo.getPapersWorks();
                System.out.println("papersWorks:"+papersWorks);
                if (StringUtils.isNotBlank(papersWorks)) {
                    JSONArray jsonArray = new JSONArray(papersWorks);
                    List<PaperOriginDataPo> awardPoList = paperMapper.selectByIds(jsonArray.toList(String.class));
                    System.out.println("paperPoList:"+awardPoList.toString());
                    map.put("paperPoList",awardPoList);

                    for(PaperOriginDataPo award: awardPoList){
                        AchievementObj tempAch = new AchievementObj();
                        tempAch.setAchievementType("论文");
                        tempAch.setDescription(award.getPaperTitle());
                        tempAch.setAchievementContent(award.getPaperTitle());
                        tempAch.setRecognitionLevel(award.getPublicationType());
                        tempAch.setObtainTime(award.getPublicationDate());
                        ach.add(tempAch);
                    }
                }

                //指南数据
                String projectTopics = achievementInfo.getProjectTopics();
                System.out.println("projectTopics :"+projectTopics );
                if (StringUtils.isNotBlank(projectTopics)) {
                    JSONArray jsonArray = new JSONArray(projectTopics);
                    List<GuidelinePo> guidelinePoList = guidelineMapper.selectByIds(jsonArray.toList(String.class));
                    System.out.println("GuidelinePo:"+guidelinePoList.toString());
                    map.put("guidelinePoList",guidelinePoList);

                    for(GuidelinePo award: guidelinePoList){
                        AchievementObj tempAch = new AchievementObj();
                        tempAch.setAchievementType("指南数据");
                        tempAch.setDescription(award.getName());
                        tempAch.setAchievementContent(award.getName());
                        tempAch.setRecognitionLevel(award.getSecondarySociety());
                        tempAch.setObtainTime(award.getReplacedYear());
                        ach.add(tempAch);
                    }
                }

                // 著作
                String platformConstruction = achievementInfo.getPlatformConstruction();
                System.out.println("platformConstruction  :"+platformConstruction  );
                if (StringUtils.isNotBlank(platformConstruction )) {
                    JSONArray jsonArray = new JSONArray(platformConstruction );
                    List<BookInfoPo> bookInfoPList = bookInfoMapper.selectByIds(jsonArray.toList(String.class));
                    System.out.println("bookInfoPList:"+bookInfoPList.toString());
                    map.put("bookInfoPoList",bookInfoPList);

                    for(BookInfoPo award: bookInfoPList){
                        AchievementObj tempAch = new AchievementObj();
                        tempAch.setAchievementType("著作成果");
                        tempAch.setDescription(award.getBookName());
                        tempAch.setAchievementContent(award.getBookName());
                        tempAch.setRecognitionLevel(award.getPublisher());
                        tempAch.setObtainTime(award.getPublishDate());
                        ach.add(tempAch);
                    }
                }

                // 专利
                String intellectualProperty = achievementInfo.getIntellectualProperty();
                System.out.println("intellectualProperty :"+ intellectualProperty);
                if (StringUtils.isNotBlank(intellectualProperty )) {
                    JSONArray jsonArray = new JSONArray(intellectualProperty);
                    List<PatentPo> patentList = patentMapper.selectByIds(jsonArray.toList(String.class));
                    System.out.println("patentList:"+ patentList.toString());
                    map.put("patentList", patentList);

                    for(PatentPo award: patentList){
                        AchievementObj tempAch = new AchievementObj();
                        tempAch.setAchievementType("专利成果");
                        tempAch.setDescription(award.getProjectName());
                        tempAch.setAchievementContent(award.getProjectName());
                        tempAch.setRecognitionLevel(award.getType());
                        tempAch.setObtainTime(award.getApplicationDate());
                        ach.add(tempAch);
                    }
                }

                // 标准成果
                String societyPositions = achievementInfo.getSocietyPositions();
                System.out.println("societyPositions :"+ societyPositions );
                if (StringUtils.isNotBlank(societyPositions )) {
                    JSONArray jsonArray = new JSONArray(societyPositions);
                    List<StandardPo> standardPoList = standardMapper.selectByIds(jsonArray.toList(String.class));
                    System.out.println("standardPoList:"+ standardPoList.toString());
                    map.put("standardPoList",standardPoList);

                    for(StandardPo award: standardPoList){
                        AchievementObj tempAch = new AchievementObj();
                        tempAch.setAchievementType("标准成果");
                        tempAch.setDescription(award.getName());
                        tempAch.setAchievementContent(award.getName());
                        tempAch.setRecognitionLevel(award.getType());
                        tempAch.setObtainTime(award.getPublishDate());
                        ach.add(tempAch);
                    }
                }

                exportObj.setAch(ach);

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
            exportObj.setSelf(selfAppraise);
        }

        if (promiseId!=null) {
            Promise promise = promiseMapper.selectById(promiseId);
            map.put("promise",promise);
            exportObj.setPromise(promise);
        }

        if(businessId!=null) {
            List<FlowHisTaskVo> flw = flwInstanceService.flowImage2(businessId);
            for(FlowHisTaskVo item: flw){
                if(Objects.equals(item.getNodeCode(), "c1c67adb-2713-4016-8903-2459cdf1af8c")){ // 医院
                    exportObj.setHospitalMessage(item.getMessage());
                    // 创建 SimpleDateFormat 对象，并指定日期格式
                    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    // 使用 format 方法将 Date 对象转换为 String
                    String dateString = formatter.format(item.getCreateTime());
                    exportObj.setHospitalDate(dateString);
                    String s = item.getApproveName();
                    if (s != null && s.contains(",")) {
                        s = s.split(",")[0];
                    }
                    exportObj.setHospitalApprove(s);
                } else if (Objects.equals(item.getNodeCode(), "c897d7ea-2b36-4daf-bbcc-9c6fdfd759e4")){
                    // 学院
                    exportObj.setAcaMessage(item.getMessage());
                    // 创建 SimpleDateFormat 对象，并指定日期格式
                    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    // 使用 format 方法将 Date 对象转换为 String
                    String dateString = formatter.format(item.getCreateTime());
                    exportObj.setAcaDate(dateString);
                    String s = item.getApproveName();
                    if (s != null && s.contains(",")) {
                        s = s.split(",")[0];
                    }
                    exportObj.setAcaApprove(s);
                } else if (Objects.equals(item.getNodeCode(), "暂无学校")){
                    //学校
                    exportObj.setSchoolMessage(item.getMessage());
                    // 创建 SimpleDateFormat 对象，并指定日期格式
                    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    // 使用 format 方法将 Date 对象转换为 String
                    String dateString = formatter.format(item.getCreateTime());
                    exportObj.setSchoolDate(dateString);
                    String s = item.getApproveName();
                    if (s != null && s.contains(",")) {
                        s = s.split(",")[0];
                    }
                    exportObj.setSchoolApprove(s);
                }
            }
        }

        return exportObj;
    }
}
