// 定义 PromiseVO 接口，继承自 BaseEntity
export interface PromiseVO extends BaseEntity {
  id: number;
  userid: number;
  positionid: number;
  applicant: string;
  appliedTitle: string;
  appliedSubject: string;
  canAcceptLowerTitle: boolean;
  applicantSignature: string;
  applicationDate: string | null;
  status: number;
  extJson: any;
  standby1: string;
  standby2: string;
}

// 定义 PromiseQuery 接口，继承自 PageQuery
export interface PromiseQuery extends PageQuery {
  userid: number;
  positionid: number;
  applicant: string;
  appliedTitle: string;
  appliedSubject: string;
  canAcceptLowerTitle: boolean;
  applicationDate: string;
  status: number;
}

// 定义 PromiseForm 接口
export interface PromiseForm {
  id: number;
  userid: number;
  positionid: number;
  applicant: string;
  appliedTitle: string;
  appliedSubject: string;
  canAcceptLowerTitle: boolean;
  applicantSignature: string;
  applicationDate: string | null;
  status: number;
  extJson: any;
  standby1: string;
  standby2: string;
}
