export interface ResumeVO {
  id?: number;
  userId: number; // ID，必须
  signatureOssId: number | string; //电子签名文件id
  gcpOssId: number; //GCP文件id
  name: string; // 姓名，必须
  gender: string; //性别，必须
  organization: string; // 单位，必须
  department: string; // 科室，必须
  position?: string; // 职务，非必须
  telephone?: string; // 电话，非必须
  email: string; // 邮箱，必须
  birth?: string; // 出生年月，非必须
  researchDirection?: string; // 研究方向，非必须
  isGcp: number | string; //是否有GCP证书，必须
  isGcpTrain?: string; //参加GCP知识培训
  gcpTrainType?: string; //GCP培训情况
  eduExperienceList: EduExperienceVo[]; // 教育经历列表，必须
  workExperienceList: WorkExperienceVo[]; // 工作经历列表，必须
  clinicalExperienceList?: ClinicalExperienceVo[]; //临床研究经历，非必须
  gcpList?: GcpVo[]; // gcp证书列表，非必填
  awardList?: AwardVo[]; // 获奖列表，非必须
  academicPositionList?: AcademicPositionVo[]; // 学术任职列表，非必须
}

export interface EduExperienceVo {
  beginDate: string; // 开始时间，必须
  endDate: string; // 结束时间，必须
  school: string; // 学校，必须
  degree: string; // 学位，必须
  mentor?: string; // 导师，非必须
  uid?: string;
  state?: string;
  ossId?: string;
}

export interface WorkExperienceVo {
  beginDate: string; // 开始时间，必须
  endDate: string; // 结束时间，必须
  organization: string; // 单位，必须
  department: string; // 科室，必须
  position: string; // 职务，必须
  ossId?: string;
  uid?: string;
  state?: string;
}

export interface AwardVo {
  beginDate: string; // 开始时间，必须
  name: string; // 奖项名称，必须
  ossId?: string;
  uid?: string;
  state?: string;
}

export interface GcpVo {
  beginDate: string;
  level: string;
  expirationDate: string;
  isExpiration: string;
  uid?: string;
  state?: string;
  ossId?: string;
}
export interface ClinicalExperienceVo {
  beginDate: string;
  endDate: string;
  organization: string;
  projectName: string;
  uid?: string;
  state?: string;
  ossId?: string;
}
export interface AcademicPositionVo {
  beginDate: string; // 开始时间，必须
  endDate: string; // 结束时间，必须
  organization: string; // 单位，必须
  position: string; // 职务，必须
  uid?: string;
  state?: string;
  ossId?: string;
}

export interface pageQuery {
  pageSize: number;
  pageNum: number;
}

export interface ResumeQuery {
  name: string; // 姓名
  department: string; // 科室
  position?: string; // 职务
  researchDirection?: string; // 研究方向

  eduExperience?: string; // 教育经历
  workExperience?: string; // 工作经历
  award?: string; // 获奖列表
  academicPosition?: string; // 学术任职
}
