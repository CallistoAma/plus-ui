export interface applyDataVo {
  id?: number; //主键
  originalId?: number; //原始申请id
  ossId?: number; //文件id
  approvalDate: string; //批件有效期
  applyDate: string; //申请日期
  acceptCode?: string; //受理编号
  type?: number; //审查类型
  auditType: number; //申请/报告类别
  status: number; //状态
  verdict?: number; //审核结果
  reapplyList?: applyDataVo[];
}
export interface reapplyDataVo {
  id?: number; //主键
  originalId?: number; //原始申请id
  ossId?: number; //文件id
  approvalDate: string; //批件有效期
  applyDate: string; //申请日期
  acceptCode: string; //受理编号
  type: number; //审查类型
  auditType: number; //申请/报告类别
  statue: number; //状态
  reapplyList?: reapplyDataVo[];
}
export interface applyDataQuery {
  id: number;
}
export interface defenseVo {
  name: string; //答辩人
  telephone: string;  //答辩人联系方式
  pptName: string;  //答辩ppt名称
  ossId: number;  //答辩PPT
}
