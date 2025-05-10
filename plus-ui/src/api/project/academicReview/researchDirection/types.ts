import { number } from "echarts";

/**
 * 研究者发起的临床研究专家委员会审查工作表
 * (委员会审查工作表)
 */
export interface ResearchDirectionVo {
  academicAuditRelationId: number;
  projectName: string;//项目名称
  source: string;//项目来源
  auditType: string;//审查类别
  projectUnit: string;//研究科室
  type: string;//审查类型
  riskLevel: number; //风险分级
  planVersion: string;//方案版本号
  planVersionData: string;//方案版本日期
  acceptCode: string;//受理编号
  academicName: string;//主审委员
  designType: number[];//设计类型
  researchFundamentals: string;//研究基础
  researchMeaning: string;//研究意义
  researchObjective: string;//研究目的
  researchDesign: string;//研究设计
  clearResearchMethod: string;//研究方法是否明确
  feasibleResearchMethod: string;//研究方法是否可行
  sampleSize: string;//样本量
  dataManagement: string;//数据管理
  riskControlMeasures: string;//风险控制措施
  deliberationConclusion: string;//审议结论
  otherSuggestions: string;//其他建议
}
export interface directionVo {
  id: number;
  projectId: number;
  applyId: number;
  academicId: number;
  academicName: string;
  role: number;
  direction: directionVo[];
  ossIdDirection: number;
  verdict: number;
  status: number;
  isDirection: string;
}
export interface directionVo {
  projectName: string;
  projectResearchType: number[];
  projectUnit: string;
  riskLevel: number;
  source: string;
  auditType: string;
  type: string;
  planVersion: string;
  planVersionData: string;
  acceptCode: string;
  academicName: string;
  designType: string[];
  researchFundamentals: string;
  researchMeaning: string;
  researchObjective: string;
  researchDesign: string;
  clearResearchMethod: string;
  feasibleResearchMethod: string;
  sampleSize: string;
  dataManagement: string;
  riskControlMeasures: string;
  deliberationConclusion: string;
  otherSuggestions: string;
}