
// 定义 AchievementInfoVO 接口，继承自 BaseEntity
export interface AchievementInfoVO extends BaseEntity {
  id: number;
  userid: number;
  positionid: number;
  award_achievements: any;
  project_topics: any;
  papers_works: any;
  platform_construction: any;
  intellectual_property: any;
  society_positions: any;
  important_scientific_achievements: any;
  other_info: any;
  status: number;
  extJson: any;
  standby1: string;
  standby2: string;
}

// 定义 AchievementInfoQuery 接口，继承自 PageQuery
export interface AchievementInfoQuery extends PageQuery {
  userid: number;
  positionid: number;
  status: number;
}

// 定义 AchievementInfoForm 接口
export interface AchievementInfoForm {
  id: number;
  userid: number;
  positionid: number;
  award_achievements: any;
  project_topics: any;
  papers_works: any;
  platform_construction: any;
  intellectual_property: any;
  society_positions: any;
  important_scientific_achievements: any;
  other_info: any;
  status: number;
  extJson: any;
  standby1: string;
  standby2: string;
}
