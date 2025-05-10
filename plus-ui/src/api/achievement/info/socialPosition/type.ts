export interface SocialPositionQuery extends PageQuery{
  unit?: string; // 单位
  type?: string; // 类型（学会任职/期刊任职）
  nameCn?: string; // 姓名（中文）
  nameEn?: string; // 姓名（英文）
  primarySociety?: string; // 一级学会
  secondarySociety?: string; // 二级学会
  department?: string; // 所在系部/科室
}

export interface SocialPositionVO {
  id?: number;
  unit: string;
  type: string;
  nameCn?: string;
  nameEn?: string;
  primarySociety?: string;
  secondarySociety?: string;
  department?: string;
  electionTime?: string;
  electionTerm?: string;
  societyPosition?: string;
  journalType?: string;
  journalName?: string;
  issn?: string;
  eissn?: string;
  positionEn?: string;
  researchDirection?: string;
  officialLink?: string;
  termTime?: string[];
  termStartTime: null,
  termEndTime: null,
  claimState?: number;
  remarks?: string;
}
