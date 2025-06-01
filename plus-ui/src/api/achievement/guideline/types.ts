export interface GuidelineVO {
  id?: number;   //id
  name: string;     //指南论文名称
  periodical: string;     //期刊
  year: string;     //发表年份
  namedAuthor: string;     //署名作者
  primarySocietyr?: string;     //一级学会
  secondarySociety?: string;     //二级学会
  researchGroup?: string;     //学组
  author: string;     //作者
  authorJson: string;     //作者类型
  organization: string;     //机构
  url?: string;     //网址
  replacedName?: string;     //被替代指南名称
  replacedYear?: string;     //被替代年份
  claimState?: string|number; //状态
  file:string|number;
  type:string;
}

export interface GuidelineQuery extends PageQuery {
  name?: string;   //指南论文名称
  periodical?: string;   //期刊
  year?: string;   //发表年份
  namedAuthor?: string;   //署名作者
  author?: string;   //作者
  organization?: string;   //机构
  claimState?: string|number; //状态
  type:string;
}

export interface GuidelineForm {
  id?: number;   //id
  name: string;     //指南论文名称
  periodical: string;     //期刊
  year: string;     //发表年份
  namedAuthor: string;     //署名作者
  primarySocietyr?: string;     //一级学会
  secondarySociety?: string;     //二级学会
  researchGroup?: string;     //学组
  author: string;     //作者
  authorJson: string;     //作者类型
  organization: string;     //机构
  url?: string;     //网址
  replacedName?: string;     //被替代指南名称
  replacedYear?: string;     //被替代年份
  claimState?: string|number; //状态
  file:string|number;
  type:string;
}
