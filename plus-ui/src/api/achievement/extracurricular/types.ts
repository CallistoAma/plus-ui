export interface ExtracurricularVO {
  /**
   * 序号
   */
  id: string | number;

  /**
   * 工作内容
   */
  jobContent: string;

  /**
   * 工作类型
   */
  jobType: string;

  /**
   * 指导学生专业、姓名及人数
   */
  student: string;

  /**
   * 周数、级别、项目数、场数
   */
  jobMeasure: string;

  /**
   * 折算学时
   */
  jobHour: number;

  /**
   * 附件
   */
  attachment: string;

  /**
   * 附件名
   */
  attachmentName?: string;

  /**
   * 状态
   */
  state: string;
}

export interface ExtracurricularForm extends BaseEntity {
  /**
   * 序号
   */
  id?: string | number;

  /**
   * 工作内容
   */
  jobContent?: string;

  /**
   * 工作类型
   */
  jobType?: string;

  /**
   * 指导学生专业、姓名及人数
   */
  student?: string;

  /**
   * 周数、级别、项目数、场数
   */
  jobMeasure?: string;

  /**
   * 折算学时
   */
  jobHour?: number;

  /**
   * 附件
   */
  attachment?: string;

  /**
   * 附件名
   */
  attachmentName?: string;

  /**
   * 状态
   */
  state?: string;
}

export interface ExtracurricularQuery extends PageQuery {
  /**
   * 工作内容
   */
  jobContent?: string;

  /**
   * 工作类型
   */
  jobType?: string;

  /**
   * 附件
   */
  attachment?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
