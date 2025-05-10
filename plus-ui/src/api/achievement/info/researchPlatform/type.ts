// 类型声明
export interface ResearchPlatformQuery extends PageQuery{
  name?: string; // 机构名称
  leader?: string; // 负责人
  department?: string; // 所在院系所
  affiliatedUnit?: string; // 依托单位
}

export interface ResearchPlatformVO {
  id: number;
  name: string; // 机构名称
  affiliatedUnit: string; // 依托单位
  department: string; // 所在院系所
  approvalDepartment: string; // 批准部门
  leader: string; // 负责人
  approvalDate: string; // 批准时间
  assessment: string; // 考核
  remarks: string; // 备注
  claimState:number;
}

export interface ResearchPlatformDTO {
  id?: number;
  name: string; // 机构名称
  affiliatedUnit: string; // 依托单位
  department: string; // 所在院系所
  approvalDepartment: string; // 批准部门
  leader: string; // 负责人
  approvalDate: string; // 批准时间
  remarks: string; // 备注
}
