export interface PaperOriginDataVO { //论文原始数据
  id: number;
  unit: string; //单位
  departmentCenter: string; //系部中心
  paperTitle: string; //论文名称
  publicationType: string; // 出版类型（期刊、会议论文）
  authors: string; // 作者（可能有多个）
  authorFullNames: string; // 作者全名（可能有多个）
  sourceTitle: string; // 论文发表的期刊或刊物的名称
  documentType: string; // 文档类型(如Article）
  addresses: string; // 地址
  affiliations: string; // 附属机构
  reprintAddresses: string; // 重印地址，包含通讯作者
  orcids: string; // 作者唯一标识符
  fundingOrgs: string; // 资助机构
  fundingNamePreferred: string; // 首选资助名称
  fundingText: string; // 基金会、资助机构、用途描述
  citedReferenceCount: string; // 被引参考文献数
  timesCitedWosCore: string; // WOS核心引用次数
  timesCitedAllDatabases: string; // 所有数据库引用次数
  dayUsageCount: string; // 180日内使用次数
  sinceUsageCount: string; // 自2013年来使用次数
  publisher: string; // 出版社
  issn: string; // 国际标准刊号
  journalAbbreviation: string; // 期刊缩写
  journalIsoAbbreviation: string; // 期刊ISO缩写
  publicationDate: string; // 出版日期
  publicationYear: string; // 出版年份

  volume: string; // 卷
  keywords:string; // 关键词
  issue: string; // 期
  startPage: string; // 起始页
  endPage: string; // 结束页
  articleNumber: string; // 文章编号
  doi: string; // 论文唯一标识
  earlyAccessDate: string; // 最早访问日期？
  numberOfPages: string; // 页数
  dateOfExport: string; // 导出日期
  uniqueWosId: string; // 唯一WOS ID (WOS:web of science的缩写)
  remarks: string;
  file: string|number;
  authorsJson: string, // 作者列表

  isEnterpriseCooperation:boolean;//是否企业合作
}

export interface PaperHandleDataVO { //处理的论文数据
  id: number;
  unit: string;
  departmentCenter: string;
  paperTitle: string;
  journalName: string;
  journalType: string; // 出版类型（期刊、会议论文）
  isTopJournal: boolean;
  jcrCategory: string;
  impactFactor: string;
  documentType: string;
  file: string|number;
  isGraduatePublished: boolean;
  isFirstUnitXmu: boolean;
  isFirstUnitXmuMedical: boolean;
  firstUnitInternalCorrespondingCount: number;
  isXmuOnlyCorrespondingUnit: boolean;
  isInternationalCollaboration: boolean;
  firstAuthors: string;
  firstAuthorsUnits: string;
  correspondingAuthors: string;
  correspondingAuthorsUnits: string;
  allAuthors: string;
  publicationYear: string;
  publicationMonth: string;
  volume: string;
  issue: string;
  startPage: string;
  endPage: string;
  doi: string;
  wos: string;
  issn: string;
  claimState: number;
  remarks: string;
  authorsJson: string;
  authorList:[];
  isEnterpriseCooperation:boolean;//是否企业合作

}


export interface PaperDataQuery extends PageQuery {
  paperTitle?: string;
  authors?: string
  publicationType?: string
  publicationDate?: string
  sourceTitle?: string
  doi?: string,
  unit?:string,
  departmentCenter?:string,
  claimState?: number|string,
}

export interface PaperHandleQuery extends PageQuery {
  unit?: string;
  departmentCenter?: string;
  paperTitle?: string;
  journalName?: string;
  journalType?: string; // 出版类型（期刊、会议论文）
  jcrCategory?: string;
  isTopJournal?: boolean;
  isFirstUnitXmuMedical?: boolean;
  isFirstUnitXmu?: boolean;
  isXmuOnlyCorrespondingUnit?: boolean;
  isInternationalCollaboration?: boolean;
  authorCategory?: string;
  authorName?: string;
  impactFactorMin?:number,
  impactFactorMax?:number
}
