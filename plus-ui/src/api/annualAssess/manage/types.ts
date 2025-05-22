export interface AssessVO {
  /**
   * 序号
   */
  id: string | number;

  /**
   * 填写详情序号
   */
  detailId: string | number;

  /**
   * 考核名称
   */
  assessName: string;

  /**
   * 考核描述
   */
  assessDescription: string;

  /**
   * 开始日期
   */
  startDate: string;

  /**
   * 截止日期
   */
  endDate: string;

  /**
   * 考核状态
   */
  assessState: number;

  /**
   * 填写状态
   */
  detailStatus: number;
}

export interface AssessForm extends BaseEntity {
  /**
   * 序号
   */
  id?: string | number;

  /**
   * 考核名称
   */
  assessName: string;

  /**
   * 考核描述
   */
  assessDescription: string;

  /**
   * 考核状态
   */
  assessState?: number;

  /**
   * 开始日期
   */
  assessYear?: number;

  /**
   * 开始日期
   */
  startDate?: string;

  /**
   * 截止日期
   */
  endDate?: string;
}

export interface AssessQuery extends PageQuery {
  /**
   * 考核名称
   */
  assessName?: string;

  /**
   * 考核状态
   */
  assessState?: number;

  /**
   * 开始日期
   */
  startDate?: string;

  /**
   * 截止日期
   */
  endDate?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}

export interface assessDetailVO {
  organization: string;
  staffId: string | number;
  name: string;
  gender: string | number;
  jobTitle: string;
  assessState: string | number;
}
export interface TreeAssess {
  id: string | number;
  label: string | number;
  parentId: string | number;
  assessId: string | number;
  children: TreeAssess[];
}
