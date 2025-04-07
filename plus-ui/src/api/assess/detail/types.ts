export interface AssessUserVO {
  /**
   * 序号
   */
  id: string | number;

  /**
   * 用户id
   */
  userId: string | number;

  /**
   * 填写详情id
   */
  detailId: string | number;

  /**
   * 教工号
   */
  staffId: string | number;

  /**
   * 性别
   */
  gender: number;

  /**
   * 姓名
   */
  name: string;

  /**
   * 单位
   */
  organization: string;

  /**
   * 考核状态
   */
  assessStatus: number;

  /**
   *  受聘临床教师职务
   */
  teachingPosition: string;
}

export interface AssessUserPageQuery extends PageQuery {
  /**
   *  受聘临床教师职务
   */
  teachingPosition: string;
  /**
   * 日期范围参数
   */
  params?: any;
}
