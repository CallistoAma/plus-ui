import { MulticenterVo } from '@/api/project/projectCheck/checkFileList/clinical_application/types'
import { SrvRecord } from 'dns';
/**
 * 项目附件_项目组成员
 */
export interface ProjectMemberList {
  projectMemberList: MemberVo[],//项目成员列表
  multiCenter?: MulticenterVo[]; // 多中心
  researcher: string;
  leaderOrganization: string;
  name: string;
  researchType: number[];
  dept: string;
  researcherPhone: string;
}

/**
 * 项目附件_项目组成员
 */
export interface MemberVo {
  userId: number,//用户Id
  name: string,//姓名
  dept: string,//科室
  isGcp: string,//是否获得GCP证书
  assignment: string//项目分工
}
