
// 定义 SelfAppraiseVO 接口，继承自 BaseEntity
export interface SelfAppraiseVO extends BaseEntity {
  id: number;
  userid: number;
  positionid: number;
  politicalAndEducation: string;
  academicExpertise: string;
  researchPlan: string;
  expectedGoals: string;
  status: number;
  extJson: any;
  standby1: string;
}

// 定义 SelfAppraiseQuery 接口，继承自 PageQuery
export interface SelfAppraiseQuery extends PageQuery {
  userid: number;
  positionid: number;
  politicalAndEducation: string;
  academicExpertise: string;
  researchPlan: string;
  expectedGoals: string;
  status: number;
}

// 定义 SelfAppraiseForm 接口
export interface SelfAppraiseForm {
  id: number;
  userid: number;
  positionid: number;
  politicalAndEducation: string;
  academicExpertise: string;
  researchPlan: string;
  expectedGoals: string;
  status: number;
  extJson: any;
  standby1: string;
}
