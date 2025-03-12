export interface RecruitTypeVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 聘任类别
   */
  recruitType: string;

  /**
   * 未处理数量
   */
  pendingCount: number;

  /**
   * 更新时间
   */
  updateTime: string;

}

export interface RecruitTypeForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 聘任类别
   */
  recruitType?: string;

  /**
   * 未处理数量
   */
  pendingCount?: number;

}

export interface RecruitTypeQuery extends PageQuery {

  /**
   * 日期范围参数
   */
  params?: any;
}



