import ResumeInfo from '@/views/resume/resumeList/resumeInfo.vue';
import { PaperOriginDataVO } from '@/api/achievement/paper/type';
import { BookVO } from '@/api/achievement/book/type';
import { AwardVO } from '@/api/achievement/award/types';
import { PatentVO } from '@/api/achievement/patent/types';
import { CurriculumVO } from '@/api/achievement/curriculum/types';
import { ExtracurricularVO } from '@/api/achievement/extracurricular/types';
import { OtherVO } from '@/api/achievement/other/types';

export interface AssessUserVO {
  /**
   * 序号
   */
  id: string | number;

  /**
   * 用户id
   */
  userId: string | number;

  /**
   * 填写详情id
   */
  detailId: string | number;

  /**
   * 教工号
   */
  staffId: string | number;

  /**
   * 性别
   */
  gender: number;

  /**
   * 姓名
   */
  name: string;

  /**
   * 单位
   */
  organization: string;

  /**
   * 考核状态
   */
  assessStatus: number;

  /**
   *  受聘临床教师职务
   */
  teachingPosition: string;
}

export interface AssessUserPageQuery extends PageQuery {
  /**
   *  受聘临床教师职务
   */
  teachingPosition: string;
  /**
   * 日期范围参数
   */
  params?: any;
}

export interface TenureAssessmentVO {
  id: string | number;
  assessId: string | number;
  userId: string | number;
  personInfoBo: ResumeInfoVO;
  achievementBo: AchievementVO;
  teachBo: TeachingVO;
  assessSelfAppraiseBo: SelfEvaluationVO;
}

export interface TenureAssessment {
  id: string | number;
  assessId: string | number;
  userId: string | number;
  personInfo: ResumeInfoVO;
  achievement: AchievementVO;
  teach: TeachingVO;
  assessSelfAppraise: SelfEvaluationVO;
}

export interface ResumeInfoVO {
  name: string;
  gender: string;
  staffId: string | number;
  birth: string;
  organization: string;
  department: string;
  teachingPosition: string;
  medicalTitle: string;
  administrativePosition: string;
  contractTerm: string;
  ifDisciplinaryAction: string;
  overseasOrExternalSecondment: string;
  auditList: number[];
}

export interface AchievementVO {
  paper?: PaperOriginDataVO[];
  book?: BookVO[];
  award?: AwardVO[];
  patent?: PatentVO[];
}

export interface TeachingVO {
  curriculum?: CurriculumVO[];
  extra?: ExtracurricularVO[];
  other?: OtherVO[];
}

export interface SelfEvaluationVO {
  politicalAndEducation: string;
  researchAndVolutary: string;
  newPlan: string;
}
