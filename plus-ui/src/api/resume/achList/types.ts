import { ResumeVO } from '@/api/resume/resumeList/types';

export interface pageQuery {
  pageSize: number;
  pageNum: number;
}

export interface UserVO extends ResumeVO {
  title?: string;
  deptId: string | number; // 科室
  orderByColumn?: string;
  orderByType?: string;
  actTypeList?: any[];
  countMap?: Map<string, number>;
  address: string;
  postcode: string;
  signatureOssId: string;
  awardList?: Array<any>;
  gcpList?: Array<any>;
  academicPositionList?: Array<any>;
  eduExperienceList?: Array<any>;
  workExperienceList?: Array<any>;
}

export interface UserQueryDto {
  name: string;
  researchDirection: string;
  position: string;
  title: string;
  deptId?: string | number;
  ageBeg?: number;
  ageEnd?: number;
  isGcp: string | number;
  isGcpTrain: string | number;
  degree: string | number;
  orderByColumn?: string;
  orderByType?: string;
}
