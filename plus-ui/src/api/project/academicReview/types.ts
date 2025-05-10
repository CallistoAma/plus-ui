import { number } from "echarts";

export interface addAcademicVo {
  userId: number;
  name: string;
  memberName: string;
  organization: string;
  certification: string;
  division: string;
}
export interface pageQuery {
  pageSize: number;
  pageNum: number;
}
export interface applyQuery {
  projectName?: string;       //项目名称
  type?: number;              //申请/报告类别
  auditType?: number;         //审查类型
  isTransferMeeting?: number; //是否提交会议 
  status?: number;            //项目申请状态
  verdict?: number;           //审查结果
}
export interface ApplyList {
  id: number;                       
  projectId: number               //项目id
  projectName: string;            //项目名称
  ossId: number;                  //文件id
  applyDate: string;              //申请日期
  acceptCode: number | undefined; //受理编号
  type: number;                   //申请/报告类别
  auditType: number | undefined;              //审查类型
  status: number;                 //状态
  verdict: number | undefined;    //审核结果
  verdictOssId: number | undefined;//审议文件id
  academicList?: academicListVo[]; //学术委员列表
  isTransferMeeting: number;       //是否提交会议
}
export interface academicListVo {
  name: string;                    //学术委员姓名
  auditType: number;               //审查类型
  status: number;                  //是否提交意见
}
export interface acceptApplyInfo {
  applyId: number;
  auditType: number;
  meetingInfoDto?: meetingInfoDto[];
  academicMemberList: AcademicMemberDto[];
}
export interface meetingInfoDto {
  date: Date;
  startTime: Date;
  endTime: Date;
  place: string;
}
export interface MeetInfoVo {
  name: string;
  telephone: string;
  pptName: string;
  ossId: number;
  date: Date;
  place: string;
}
export interface AcademicMemberDto {
  id: number;
  projectId: number;
  applyId: number;
  academicId: number;
  academicName: string;
  role: number;
}
//附件列表
export interface simpleDocListVo {
  id: number;  //附件id
  projectId: number;  //项目id
  applyId: number;  //申请id
  filename: string; //文件名称
  type: string;  //文件类型
  ossId: number;  //文件id
  version: string;  //版本号
  versionDate: string;  //版本日期
  editRemark: string;  //修改记录
  reviewRemark: string;  //审核备注
  status: number;  //状态
}
//审查信息
export interface applyVo {
  id?: number;
  baseInfoVo: baseInfoVo[];   //基本信息
  academicVerdictList: academicVerdictListVo[]; //主审意见
  webSecretaryVerdict: webSecretaryVerdictVo[];  //秘书意见
}
export interface baseInfoVo {
  projectName: string;  //项目名称
  mainResearcher: string;  //主要研究者
  schemeVersion: string;  //方案版本号
  schemeVersionDate: string;  //方案版本日期
  informedVersion: string;  //知情同意书版本号
  informedDate: string;  //知情同意书版本日期
  auditType: number;  //审查类型
  acceptCode: string;  //受理编号
}
//学术委员意见
export interface academicVerdictListVo {
  id: number;
  academicName: string;  //主审委员
  verdict: string;  //主审意见
  communication: string;  //沟通记录
  status: number;  //状态
}
//秘书意见
export interface webSecretaryVerdictVo {
  agreeCount?: number;  //同意数
  successAfterModifyCount?: number;  //修正后同意数
  reapplyAfterModifyCount?: number;  //修正后重审数
  stopCount?: number;  //终止暂停数
  failCount?: number;  //不同意数
  exitCount?: number;  //利益退出数
  status: number;  //状态
  verdict: string;  //审查意见
  date: string;  //审查意见
  place: string;  //审查意见
  riskLevel?: number;
}
//最终决定
export interface verdictVo {
  projectName: string;
  mainResearcher: string;
  schemeVersion: string;
  schemeVersionDate: string;
  auditType: number;
  type: number;
  dept: string;
  acceptCode: string;
  status: number;  //审查意见
  // status: number;   //审查状态
  meetingInfoVo: MeetingInfoVo;
}
export interface SecretaryVerdictVo {
  baseInfoVo: baseInfoVo;
  ossId: number;    //申请附件压缩包
  academicVerdictList: academicVerdictListVo[];  //	主审意见
  webSecretaryVerdictVo: webSecretaryVerdictVo[];  //会审相关
  lastInfo: SecretaryVerdictVo[];
}
export interface baseInfoVo {
  projectName: string;
  mainResearcher: string;
  schemeVersion: string;
  schemeVersionDate: string;
  auditType: number;
  type: number;
  dept: string;
  acceptCode: string;
  riskLevel: number;
}
export interface MeetingInfoVo {
  date: string;
  place: string;
  agreeCount: number;
  successAfterModifyCount: number;
  reapplyAfterModifyCount: number;
  stopCount: number;
  exitCount: number;
}
export interface AuditDocInfoVo {
  name: string;  //文件名称
  version: string;  //版本号
  versionDate: string;  //版本日期
}
export interface docAuditQuery {
  applyId: number;
  idList: [];
  reviewRemark?: string;
  status: number;
}
export interface ApplyLog {
  role: string;
  operate: string;
  createUser: string;
  createTime: string;
}
export interface DocVo {
  applyId: number;
  ossId: number;
}
export interface EstablishVo {
  id: number;
  data: Record<string, any>;
}
export interface countQuery {
  from: string;
  to: string;
}
export interface countForm {
  statisticsList: statisticsListVo;
  sumFastCount: number;
  sumMeetingCount: number;
  sumFastFee: number;
  sumMeetingFee: number;
}
export interface statisticsListVo {
  academicName: string;
  title: string;
  date: string;
  fastCount: number;
  meetingCount: number;
  meetingAuditCount: number;
  average: number;
  fastFee: number;
  meetingFee: number;
}