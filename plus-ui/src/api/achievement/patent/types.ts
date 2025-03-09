
export interface PatentQuery extends PageQuery{
  publishId?: string;
  title?: string;
  authorFullNames?: string;
  code?: string;
  type?: string;
  office?: string;
  claimState?: string|number;
}

export interface PatentVO {
  id: number;
  publishId: string; //专利的公布号
  title: string; //专利标题
  applicationDate: string; //申请日期
  pubDate: string; //公布日期
  tcurrentProposer: string; //当前申请人
  origProposer: string; //原申请人（组织）
  authorFullNames: string; //发明人全名
  authorFullNamesJson: string; //发明人全名
  firstPubDate: string; //首次公开日期
  applicationId: string; //申请号
  summary: string; //专利摘要
  code: string; //专利码
  type: string; //专利类型
  tutorial: string; //专利说明书或教程
  curFirstProposer: string; //当前第一申请人
  curFirstProposerAddress: string; //当前第一申请人地址
  ipc: string; //国际专利分类（IPC）
  nonPatentReference: string; //非专利引用文献
  nnonPatentReference: number; //非专利引用文献数量
  patentCited: string; //被引用的专利列表
  npatentCited: number; //被引用的专利数量
  patentCite: string; //引用的专利列表
  npatentCite: number; //引用的专利数量
  ncited3year: number; //3年内被引用数量
  ncited5year: number; //5年内被引用数量
  legalStatus: string; //专利的法律状态
  worth: string; //专利价值估算
  torigProposer: string; //原申请人的文本描述
  origProposerNation: string; //原申请人所属国家
  currentProposerNation: string; //当前申请人所属国家
  office: string; //专利申请的受理机构
  patentOwner:string; // 专利权人
  grantCountryOrRegion:string; // 授予国家或地区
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
}
