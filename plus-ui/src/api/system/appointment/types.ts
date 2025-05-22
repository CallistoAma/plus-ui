export interface AppointmentVO extends BaseEntity {
  positionId: number;
  unitName: string;
  jobCategory: string;
  jobName: string;
  talentProgram: string;
  discipline: string;
  contactPerson: string;
  contactInfo: string;
  creationTime: string;
  deadline: string;
  jobRequirements: string;

  // 新增字段（驼峰命名，与 Java 实体类对应）
  educationalRequirements: string; // 学历要求
  degreeRequirements: string; // 学位要求
  applyWay: string; // 应聘方式
  other: string; // 备注
}

export interface AppointmentQuery extends PageQuery {
  positionId: string | number;
  unitName: string;
  // positionType: string;
  jobCategory: string;
  jobName: string;
  discipline: string;
  talentProgram: string;
  positionName: number;

  // 新增查询字段（如果需要在查询条件中使用）
  educationalRequirements?: string; // 可选查询条件
  degreeRequirements?: string;
  applyWay?: string;
  other?: string;
}

export interface AppointmentForm {
  positionId: number | string | undefined;
  unitName: string;
  jobCategory: string;
  jobName: string;
  deptId: number;
  positionName: number;
  // positionNameStr: string;
  talentProgram: string;
  discipline: string;
  contactPerson: string;
  contactInfo: string;
  creationTime: string;
  deadline: string;
  jobRequirements: string;

  // 新增表单字段（如果需要在前端表单中展示/提交）
  educationalRequirements: string;
  degreeRequirements: string;
  applyWay: string;
  other: string;
}
