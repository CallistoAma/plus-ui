export interface AwardVO {
  id?: number;   //id
  awardDate: string;   //年份
  level: string;   //奖项等级
  type: string;   //奖项类型
  projectCode?: string;   //项目编号
  projectName?: string;   //项目名称
  primaryContributors: string;   //主要完成人
  primaryContributorsJson: string;   //主要完成人
  recommendOrganization?: string;   //推荐单位
  claimState?: string|number; //状态
  file: string|number;   //附件
  organization?: string;   //组织单位
  completionUnit?: string;   //完成单位
  category?: string;   //奖项类别
  applyYear: string, // 申请年度
}

export interface AwardQuery extends PageQuery {
  awardDate?: string;   //年份
  level?: string;   //奖项等级
  type?: string;   //奖项类型
  projectName?: string;   //项目名称
  primaryContributors?: string;   //主要完成人
  recommendOrganization?: string;   //推荐单位
  claimState?: string|number;   //认领状态
}

export interface AwardForm {
  id?: number; //id
  awardDate: string; //年份
  level: string;   //奖项等级
  type: string;   //奖项类型
  projectCode?: string;   //项目编号
  projectName?: string;   //项目名称
  primaryContributors: string;   //主要完成人
  primaryContributorsJson: string;   //主要完成人
  recommendOrganization?: string;   //推荐单位
  claimState?: string|number; //状态
  file: string|number;   //附件
  organization?: string;   //组织单位
  completionUnit?: string;   //完成单位
  category?: string;   //奖项类别
}
