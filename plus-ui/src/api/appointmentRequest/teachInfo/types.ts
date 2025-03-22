
// 表示从数据库查询出的完整教学信息对象
export interface TeachInfoVO extends BaseEntity {
  id: number;
  userid: number;
  positionid: number;
  info1: any;
  info2: any;
  info3: any;
  status: number;
  extJson: any;
  standby1: string;
  standby2: string;
}

// 封装教学信息查询条件
export interface TeachInfoQuery extends PageQuery {
  userid: number;
  positionid: number;
  status: number;
}

// 封装创建或更新教学信息的表单数据
export interface TeachInfoForm {
  id: number;
  userid: number;
  positionid: number;
  info1: any;
  info2: any;
  info3: any;
  status: number;
  extJson: any;
  standby1: string;
  standby2: string;
}
