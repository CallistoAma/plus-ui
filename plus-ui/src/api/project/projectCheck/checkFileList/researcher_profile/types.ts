/**
 * 简历信息
 */
export interface ResumeVo {
  // id?: number;
  // userId: number;                         // 电子签名文件ID，必须
  // ossId: number;                          //电子签名文件id
  researcherName: string;                           // 姓名，必须
  gender: string;                           // 姓名，必须
  birth: string;                         // 出生年月，必须
  position: string;                      // 职务，必须
  title: string[];                      // 职务，必须
  organization: string;                   // 单位，必须
  department: string;                     // 科室，必须
  telephone: string;                     // 电话，必须
  email: string;                          // 邮箱，必须
  address: string;                          // 地址，必须
  postcode: string;                          // 邮编，必须
  isGcp: number;                          // 是否获得GCP证书，必须
  isGcpTrain: number;                          // 是否获GCP知识培训，必须
  gcpTrainType: number;                          // GCP知识培训情况，必须
  educationExperience: EducationExperienceVo;//教育经历
  workExperience: WorkExperienceVo[]; // 工作经历列表，必须
  clinicalExperience: ClinicalExperienceVo[]; // 工作经历列表，必须
}

/**
 * 工作经历
 */
export interface WorkExperienceVo {
  date: string[];                      // 时间，必须
  organization: string;                   // 单位，必须
  department: string;                     // 科室，必须
  position: string;                       // 职务，必须
}

/**
 * 临床研究经验
 */
export interface ClinicalExperienceVo {
  date: string[];                      // 时间，必须
  title: string;                   // 标题，必须
  content: string;                     // 内容，必须
}

/**
 * 教育经历
 */
export interface EducationExperienceVo{
  schoolName: string;                          // 学校名称，必须
  academicDegee: string;                          // 学位，必须
  time: string;                          // 获取时间，必须
}


