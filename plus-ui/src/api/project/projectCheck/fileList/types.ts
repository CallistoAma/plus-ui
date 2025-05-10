import {ProjectMemberList} from "@/api/project/projectCheck/checkFileList/project_member/types";
import {ClinicalApplyVo} from "@/api/project/projectCheck/checkFileList/clinical_application/types";
import {ResumeVo} from "@/api/project/projectCheck/checkFileList/researcher_profile/types";

/**
 * 请求参数
 */
export interface docQuery{
  projectId:number;
  applyId:number;
  type:string;
}

/**
 * 项目基本信息
 */
export interface ProjectInfoVo {
  name: string; //"项目名称"
  researchType: number[];//研究类型
  dept: string; //"科室"
  multiCenter?: MulticenterVo[]; // 多中心
  organization: string; //"单位"
  researcher: string; //"主要研究者"
  contact: string; //"联系人"
  contactPhone: number; //"联系人电话"
}
export interface MulticenterVo {
  multiCenter: number; // 多中心
  isInitiateSelf: number;
  center0: number;//预计中心数
  center1: number;//预计中心数
  group0: number;//预计入组数
  group1: number;//预计入组数
  group2: number;//预计入组数
}


/**
 * 项目附件全部信息
 */
export interface ProjectData {
  id: string;
  projectId: string;
  applyId: string;
  type: string;
  ossId: string;
  fileName: string;
  version: string;
  versionDate: string | null;
  editRemark: string;
  reviewRemark: string;
  status: string;
  projectDocInfo: ClinicalApplyVo|ResumeVo|ProjectMemberList;
}

/**
 * 项目附件，审核结果
 */
export interface AuditVo{
  projectId:number;
  applyId:number;
  type:string;
  reviewRemark:string;
  status:string;
}


export interface UploadFileDto{
  applyId: string | number;
  projectId: string | number;
  type: string;
  ossId: string | number;
  version: string;
  versionDate: string | null;
  editRemark: string | null;
}
