export interface StandardVO {
  id?: number;
  type: string;//类型
  code: string;//标准号
  name: string;//标准名
  publishDate: string;//发布日期
  implementationDate: string;//实施日期
  organization: string;//起草单位
  draftsman: string;//起草人
  draftsmanJson: string;//起草人
  url?: string;//参考链接
  claimState?: string|number;//状态
  file:string|number;
}

export interface StandardQuery extends PageQuery {
  type?: string;//类型
  name?: string;//标准名
  organization?: string;//起草单位
  draftsman?: string;//起草人
  claimState?:number;//认领状态
}

export interface StandardForm {
  id?: number;
  type: string;//类型
  code: string;//标准号
  name: string;//标准名
  publishDate: string;//发布日期
  implementationDate: string;//实施日期
  organization: string;//起草单位
  draftsman: string;//起草人
  draftsmanJson: string;//起草人
  url?: string;//参考链接
  claimState?: string|number;//状态
  file:string|number;
}
