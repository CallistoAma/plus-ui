
export interface PatentQuery extends PageQuery{
  publishId?: string;
  title?: string;
  authorFullNames?: string;
  type?: string;
  claimState?: string|number;
}

export interface PatentVO {
  id?: number;
  publishId: string; //专利的公布号
  title: string; //专利标题
  applicationDate: string; //申请日期
  type: string; //专利类型
  patentOwner:string; // 专利权人
  authorFullNames: string; //发明人全名
  authorFullNamesJson: string; //发明人全名
  staUnit: string; // 统计单位
  applyUnit: string; // 申请单位
  applyDate: string; // 专利授权日期
  claimState?: string|number; //状态

  // 新增字段
  isTransformed: number; // 是否转化（0：否，1：是）
  unit: string; // 单位
  projectName: string; // 项目名称
  projectLeader: string; // 项目负责人
  signingDate: string; // 签订时间（日期格式 YYYY-MM-DD）
  transformationMethod: string; // 转化方式
  contractAmount: number; // 合同金额（万元）
  cooperatingUnit: string; // 合作单位/转化单位
  paymentStatus: string; // 到账情况
  collegeDistribution: number; // 学院分配（万元）
  groupDistribution: number; // 课题组分配（万元）
  remarks: string; // 备注
  file: string|number; // 附件

  /** ---------- 专利扩展字段 ---------- */
  country: string;               // 国别
  authorizationDate: string;    // 授权日期
  publicationNumber: string;    // 公开号
  applicationNumber: string;    // 申请号

  /** ---------- 软件著作权字段 ---------- */
  copyrightName: string;
  preCopyrightName: string;
  softwareAbbreviation: string;
  copyrightStatus: string;       // 状态（预申请/已登记）
  preApplyDate: string;
  copyrightOwner: string;
  hasProxy: number;              // 0/1
  proxyAgency: string;
  proxyContact: string;
  proxyPhone: string;
  versionNumber: string;
  registerCode: string;
  registerDate: string;
  disciplineCategory: string;
  firstLevelSubject: string;
  softwareUnit: string;
  certificateNumber: string;
  isFirstUnit: string;           // 第一单位/非第一单位
  developmentForm: string;
  courseLeader: string;
  contactName: string;
  contactPhone: string;

}

export interface PatentForm {
  id?: number;
  publishId: string; //专利的公布号
  title: string; //专利标题
  applicationDate: string; //申请日期
  type: string; //专利类型
  patentOwner:string; // 专利权人
  authorFullNames: string; //发明人全名
  authorFullNamesJson: string; //发明人全名
  staUnit: string; // 统计单位
  applyUnit: string; // 申请单位
  applyDate: string; // 专利授权日期
  claimState?: string|number; //状态

  // 新增字段
  isTransformed: number; // 是否转化（0：否，1：是）
  unit: string; // 单位
  projectName: string; // 项目名称
  projectLeader: string; // 项目负责人
  signingDate: string; // 签订时间（日期格式 YYYY-MM-DD）
  transformationMethod: string; // 转化方式
  contractAmount: number; // 合同金额（万元）
  cooperatingUnit: string; // 合作单位/转化单位
  paymentStatus: string; // 到账情况
  collegeDistribution: number; // 学院分配（万元）
  groupDistribution: number; // 课题组分配（万元）
  remarks: string; // 备注
  file: string|number; // 附件

  /** ---------- 专利扩展字段 ---------- */
  country: string;               // 国别
  authorizationDate: string;    // 授权日期
  publicationNumber: string;    // 公开号
  applicationNumber: string;    // 申请号

  /** ---------- 软件著作权字段 ---------- */
  copyrightName: string;
  preCopyrightName: string;
  softwareAbbreviation: string;
  copyrightStatus: string;       // 状态（预申请/已登记）
  preApplyDate: string;
  copyrightOwner: string;
  hasProxy: number;              // 0/1
  proxyAgency: string;
  proxyContact: string;
  proxyPhone: string;
  versionNumber: string;
  registerCode: string;
  registerDate: string;
  disciplineCategory: string;
  firstLevelSubject: string;
  softwareUnit: string;
  certificateNumber: string;
  isFirstUnit: string;           // 第一单位/非第一单位
  developmentForm: string;
  courseLeader: string;
  contactName: string;
  contactPhone: string;

}
