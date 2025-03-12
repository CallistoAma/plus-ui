export interface OtherVO {
  /**
   * 序号
   */
  id: string | number;

  /**
   * 工作类型
   */
  jobType: string;

  /**
   * 具体内容
   */
  jobContent: string;

  /**
   * 起止时间
   */
  jobTime: string;

  /**
   * 履职情况
   */
  jobContition: string;

  /**
   * 折算学时
   */
  jobHour: number;

  /**
   * 附件
   */
  attachment: string;

  /**
   * 状态
   */
  state?: string;

  /**
   * 文件名
   */
  fileName: string;
}

export interface OtherForm extends BaseEntity {
  /**
   * 序号
   */
  id?: string | number;

  /**
   * 工作类型
   */
  jobType?: string;

  /**
   * 具体内容
   */
  jobContent?: string;

  /**
   * 起止时间
   */
  jobTime?: string;

  /**
   * 履职情况
   */
  jobContition?: string;

  /**
   * 折算学时
   */
  jobHour?: number;

  /**
   * 附件
   */
  attachment?: string;
}

export interface OtherQuery extends PageQuery {
  /**
   * 工作类型
   */
  jobType?: string;

  /**
   * 具体内容
   */
  jobContent?: string;

  /**
   * 附件
   */
  attachment?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
