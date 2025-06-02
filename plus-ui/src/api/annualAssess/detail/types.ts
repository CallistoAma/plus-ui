import { CurriculumVO } from '@/api/achievement/curriculum/types';

export interface AssessUserVO {
  id: string | number;
  userId: string | number;
  detailId: string | number;
  staffId: string | number;
  gender: number;
  name: string;
  organization: string;
  assessStatus: number;
  teachingPosition: string;
}

export interface AssessUserPageQuery extends PageQuery {
  teachingPosition: string;
  params?: any;
}

export interface Workload {
  selfWorkload: number;
  deptReview: number;
  collegeReview: number;
}

//课堂教学
export interface Classroom extends CurriculumVO, Workload {
  R1: number;
  R2: number;
  R3: number;
  R4: number;
}

export interface AccidentData1 {
  hasAccident: string; // 是否有教学事故，默认否
  levelOneAccident: string | number; // 一级事故次数
  levelTwoAccident: string | number; // 二级事故次数
  levelThreeAccident: string | number; // 三级事故次数
  submitCount: string | number;
}

export interface AccidentData2 {
  academicMisconductSituation: string; // 指导研究生因学术不端受到处分情况，默认否
  student1: string;
  deductWorkload1: string | number;
  problematicThesisCheckResult: string; // 学位论文在省级及以上抽检中被认定为存在问题的情况，默认否
  student2: string;
  deductWorkload2: string | number;
}
//教学工作量
//临床实习带教
export interface Clinical1 extends Workload {
  content: string;
  studentCount: number;
  studentNames: string;
  teachingDurationWeeks: number;
  teachingLocation: string;
}

//临床工作
export interface Clinical2 extends Workload {
  content: string;
  workDurationHalfdays: number;
  workLocationDept: string;
}

//本科生导师及毕业论文指导
export interface Supervision extends Workload {
  undergraduateThesisGuide: string;
  studentCount: number;
  studentNames: string;
}

//听课工作
export interface CourseAudit extends Workload {
  courseNameAttended: string;
  semesterWeeks: number;
  classHours: number;
  verifier: string;
}

//其他教学相关工作
export interface OtherTeaching extends Workload {
  teachingPreparation: string;
  activityTime: string;
  participants: string;
}

//教学成果工作量
//1
//教学改革、教学改革研究、课程思政类项目
export interface TeachingProject extends Workload {
  projectName: string;
  projectSourceLevel: string;
  leader: string;
  personalRanking: string;
  applicationDate: string;
  applicationWorkload: string | number;
  approvalDate: string;
  approvalWorkload: string | number;
  participantsAndWorkload: string;
}

//一流课程
export interface EliteCourse extends Workload {
  courseName: string;
  courseType: string;
  leader: string;
  personalRanking: string;
  applicationDate: string;
  applicationWorkload: string | number;
  approvalDate: string;
  approvalWorkload: string | number;
  participants: string;
}

//校级以上教学项目经费
export interface TeachingGrant extends Workload {
  projectName: string;
  source: string;
  approvalDate: string;
  leader: string;
  approvedFund: string | number;
  fundReceived: string | number;
  personalFund: string | number;
  annualAllocatedFund: string | number;
}

//教学论文
export interface TeachingPaper extends Workload {
  paperTitle: string;
  journal: string;
  publicationDate: string;
  journalType: string;
  personalRanking: string | number;
  isCorrespondingAuthor: string | number;
}

//教学成果
export interface TeachingAchievement extends Workload {
  achievementTitle: string;
  applicationLevel: string;
  applicationDate: string;
  applicationWorkload: string | number;
  awardedLevel: string;
  awardDate: string;
  awardWorkload: string | number;
}

//参加教学比赛
export interface TeachingCompetition extends Workload {
  competitionName: string;
  participationDate: string;
  participationWorkload: string | number;
  isAwarded: string | number;
  awardLevel: string;
  awardWorkload: string | number;
}

//2
//组织学业竞赛
export interface AcademicContest extends Workload {
  competitionName: string;
  competitionLevel: string;
  leader: string;
  approvalDate: string;
  approvalWorkload: string | number;
  organizers: string;
}

//指导“大学生创新创业训练计划”项目
export interface InnovationTraining extends Workload {
  projectName: string;
  studentName: string;
  projectLevel: string;
  approvalDate: string;
  approvalWorkload: string | number;
  completionDate: string;
  completionWorkload: string | number;
}

//指导学生参加挑战杯、互联网+或其他学业竞赛
export interface CompetitionGuidance extends Workload {
  competitionName: string;
  studentName: string;
  advisors: string;
  competitionLevel: string;
  competitionDate: string;
  advisingWorkload: string | number;
  isAwarded: string | number;
  awardLevel: string;
  awardWorkload: string | number;
}

//指导研究生获得优秀论文及其他情况
export interface GraduateAward extends Workload {
  thesisTitle: string;
  studentName: string;
  awardTitle: string;
  awardDate: string;
}

//获得荣誉称号及评优类补贴工作量
export interface Honors extends Workload {
  honorTitle: string;
  honorLevel: string;
  selectionDate: string;
}

//编著出版教材类补贴工作量
export interface TextbookWriting extends Workload {
  textbookTitle: string;
  publisher: string;
  textbookCategory: string;
  publicationDate: string;
  authorRank: string;
  rankingRule: string;
}

//科研成果工作量
//新增科研项目及在研研究经费补贴工作量
//1
export interface ResearchProject extends Workload {
  projectTitle: string;
  projectSource: string;
  startDate: string;
  projectLevelWorkload: string | number;
  projectLeader: string;
  totalFunding: string | number;
  fundingToSchool: string | number;
  individualFunding: string | number;
  fundingThisYear: string | number;
  yearlyResearchWorkload: string | number;
}

//2
//研究论文
export interface ResearchPaper extends Workload {
  paperTitle: string;
  journalName: string;
  publicationDate: string;
  authorRanking: string;
  isOrNotLastCorrespondent: string | number;
  journalCategory: string;
}

//知识产权
export interface IntellectualProperty extends Workload {
  patentTitle: string;
  patentType: string;
  patentNumber: string;
  authorizationDate: string;
  inventor: string;
  inventorRanking: string;
}

//科研成果转化
export interface AchievementTransfer extends Workload {
  researchOutcomeTitle: string;
  convertedAmountToSchool: string | number;
  conversionDate: string;
  conversionWorkload: string | number;
  conversionWorkloadSharing: string;
}

//著作
export interface Publication extends Workload {
  bookTitle: string;
  publisher: string;
  bookCategory: string;
  publicationDate: string;
  authorRole: string;
  wordCount: string;
}

//科研获奖
export interface ResearchAward extends Workload {
  awardTitle: string;
  awardSource: string;
  awardLevel: string;
  awardDate: string;
  projectLeader: string;
  individualRanking: string;
  awardRecipientList: string;
}

//学术活动
export interface AcademicActivity extends Workload {
  conferenceTitle: string;
  conferenceLevel: string;
  participationType: string;
  organizer: string;
  date: string;
  location: string;
  reportType: string;
}

//平台基地工作量
//平台、基地类
export interface ResearchPlatform extends Workload {
  platformName: string;
  category: string;
  level: string;
  applicationDate: string;
  leader: string;
  personalRanking: string;
  participantListAndWorkload: string;
}

//在职教师入选人才计划
export interface TalentProgram extends Workload {
  talentProgramName: string;
  level: string;
  selectionDate: string;
}

//公共服务工作量
//兼任行政管理服务
export interface AdministrativeDuty extends Workload {
  additionalPosition: string;
  dutyDescription: string;
  dutyDuration: string;
  dutyTime: [];
}

//参加学校、学部及学院相关公共服务工作
export interface PublicService extends Workload {
  publicServiceContent: string;
  responsibleDept: string;
}

//参加系部中心内部公共服务工作
export interface InternalService extends Workload {
  internalServiceSummary: string;
}

//无故缺席、推脱学院指定公共服务情况（由归口部门填写）
export interface ServiceAbsence extends Workload {
  refusedServiceContent: string;
  responsibleDept: string;
}

export interface TeachingVO {
  id: string | number;
  assessId: string | number;
  userId: string | number;
  teaching: {
    part1: Classroom[];
    part2: AccidentData1;
  };
  clinical: {
    clinical1: Clinical1[];
    clinical2: Clinical2[];
  };
  mentorship: Supervision[];
  lectureAudit: CourseAudit[];
  otherTeaching: OtherTeaching[];
}

export interface TeachingAchVO {
  id: string | number;
  assessId: string | number;
  userId: string | number;
  teachProject: {
    project: TeachingProject[];
    eliteCourse: EliteCourse[];
    teachingGrant: TeachingGrant[];
    teachingPaper: TeachingPaper[];
    teachingAchievement: TeachingAchievement[];
    teachingCompetition: TeachingCompetition[];
  };
  contestGuide: {
    academicContest: AcademicContest[];
    innovationTraining: InnovationTraining[];
    competitionGuidance: CompetitionGuidance[];
    graduateAward: {
      part1: GraduateAward[];
      part2: AccidentData2;
    };
  };
  honorAward: Honors[];
  textbook: TextbookWriting[];
}

export interface ResearchVO {
  id: string | number;
  assessId: string | number;
  userId: string | number;
  researchFund: ResearchProject[];
  researchOutput: {
    researchPaper: ResearchPaper[];
    intellectualProperty: IntellectualProperty[];
    achievementTransfer: AchievementTransfer[];
    publication: Publication[];
    researchAward: ResearchAward[];
    academicActivity: AcademicActivity[];
  };
}

export interface PlatformVO {
  id: string | number;
  assessId: string | number;
  userId: string | number;
  platformBase: ResearchPlatform[];
  talentEntry: TalentProgram[];
}

export interface ServiceVO {
  id: string | number;
  assessId: string | number;
  userId: string | number;
  adminDuty: AdministrativeDuty[];
  schoolService: PublicService[];
  deptService: InternalService[];
  serviceMiss: ServiceAbsence[];
}

export interface AnnualAssessmentVO {
  id: string | number;
  assessId: string | number;
  userId: string | number;
  teaching: TeachingVO;
  teachingAch: TeachingAchVO;
  research: ResearchVO;
  platform: PlatformVO;
  service: ServiceVO;
}
