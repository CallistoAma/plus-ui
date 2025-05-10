export interface overviewVo {
  id?: number; //主键
  name: string; //项目名称
  reviewDate: string; //跟踪审查日期
  approvalDate: string; //批件有效期
  applyDate: string; //申请日期
  acceptCode: string; //受理编号
  type: number; //申请/报告类别
  statue: number; //状态
  approveCode: string; //审批件号
}
export interface projectApplyVO {
  projectId: number; //主键
  type: number; //申请类型
}

